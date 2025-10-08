package com.tencent.qqmusic.mediaplayer.seektable.mpeg4;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;
import com.tencent.qqmusic.mediaplayer.seektable.ParsableInputStreamWrapper;
import com.tencent.qqmusic.mediaplayer.seektable.SeekTable;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Co64;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.GhostBox;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Mdhd;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Stco;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Stsc;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Stsz;
import com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Stts;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.StringTokenizer;

/* loaded from: classes15.dex */
public class Mp4SeekTable implements SeekTable {
    private final Map<String, IMpeg4Box> essentialStblChunkMap;
    private final Mdhd mdhd;

    public interface Function1<T, R> {
        R call(T t16);
    }

    public Mp4SeekTable() {
        HashMap map = new HashMap();
        this.essentialStblChunkMap = map;
        map.put("stco", new Stco());
        map.put("co64", new Co64());
        map.put("stts", new Stts());
        map.put("stsc", new Stsc());
        map.put("stsz", new Stsz());
        this.mdhd = new Mdhd();
    }

    private static void chunkOfSample(Stsc stsc, int i16, int[] iArr) {
        boolean z16;
        int entryCount = stsc.getEntryCount();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i26 = 1;
        while (true) {
            int i27 = stsc.getFirstChunk()[i17];
            int i28 = ((i27 - i26) * i18) + i19;
            if (i16 < i28) {
                z16 = true;
                break;
            }
            i18 = stsc.getSamplesPerChunk()[i17];
            if (i17 < entryCount) {
                i17++;
                i19 = i28;
            }
            if (i17 >= entryCount) {
                z16 = false;
                i26 = i27;
                break;
            }
            i26 = i27;
        }
        int i29 = i18 != 0 ? z16 ? ((i16 - i19) / i18) + i26 : i26 : 1;
        iArr[0] = i29;
        iArr[1] = i19 + ((i29 - i26) * i18);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean needMoreChunks(HashSet<String> hashSet) {
        if (hashSet.size() > 2) {
            return true;
        }
        return hashSet.contains("stco") && hashSet.contains("co64");
    }

    private static long offset64OfChunk(Co64 co64, int i16) {
        if (i16 > co64.getEntryCount()) {
            return co64.getChunkOffset()[co64.getEntryCount() - 1];
        }
        if (co64.getEntryCount() > 0) {
            return co64.getChunkOffset()[i16 - 1];
        }
        return 8L;
    }

    private static int offsetOfChunk(Stco stco, int i16) {
        if (i16 > stco.getEntryCount()) {
            return stco.getChunkOffset()[stco.getEntryCount() - 1];
        }
        if (stco.getEntryCount() > 0) {
            return stco.getChunkOffset()[i16 - 1];
        }
        return 8;
    }

    private static int offsetOfSampleInChunk(Stsz stsz, int i16, int i17) {
        if (stsz.getSampleSize() != 0) {
            return (i16 - i17) * stsz.getSampleSize();
        }
        int iMin = Math.min(i16, stsz.getSampleCount());
        int i18 = 0;
        while (i17 < iMin) {
            i18 += stsz.getEntrySize()[i17];
            i17++;
        }
        return i18;
    }

    private static void parseChunks(Parsable parsable, Map<String, IMpeg4Box> map, Function1<HashSet<String>, Boolean> function1) throws InvalidBoxException {
        GhostBox ghostBox = new GhostBox();
        HashSet<String> hashSet = new HashSet<>(map.keySet());
        while (true) {
            if ((function1 != null && !function1.call(hashSet).booleanValue()) || hashSet.size() == 0 || parsable.available() <= 0) {
                break;
            }
            ghostBox.parse(parsable, null);
            String type = ghostBox.getType();
            IMpeg4Box iMpeg4Box = map.get(type);
            if (iMpeg4Box == null) {
                parsable.skip(ghostBox.getSize() - 8);
            } else {
                iMpeg4Box.parse(parsable, ghostBox);
                hashSet.remove(type);
            }
        }
        if (function1 != null && function1.call(hashSet).booleanValue()) {
            throw new InvalidBoxException("invalid box: critical box not found!");
        }
    }

    private static int sampleOfTime(Stts stts, int i16) {
        int entryCount = stts.getEntryCount();
        boolean z16 = false;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            if (i17 >= entryCount) {
                break;
            }
            i19 = stts.getSampleDelta()[i17];
            int i26 = stts.getSampleCount()[i17];
            int i27 = i26 * i19;
            if (i16 < i27) {
                z16 = true;
                break;
            }
            i16 -= i27;
            i18 += i26;
            i17++;
        }
        return z16 ? i18 + (i16 / i19) : i18;
    }

    private long seekInternal(int i16) {
        long jOffset64OfChunk;
        int[] iArr = new int[2];
        chunkOfSample((Stsc) this.essentialStblChunkMap.get("stsc"), sampleOfTime((Stts) this.essentialStblChunkMap.get("stts"), i16), iArr);
        int i17 = iArr[0];
        int i18 = iArr[1];
        if (this.essentialStblChunkMap.get("stco").getSize() != 0) {
            jOffset64OfChunk = offsetOfChunk((Stco) this.essentialStblChunkMap.get("stco"), i17);
        } else {
            if (this.essentialStblChunkMap.get("co64").getSize() == 0) {
                throw new RuntimeException("invalid stbl: both [stco] nor [co64] was found!");
            }
            jOffset64OfChunk = offset64OfChunk((Co64) this.essentialStblChunkMap.get("co64"), i17);
        }
        return jOffset64OfChunk + offsetOfSampleInChunk((Stsz) this.essentialStblChunkMap.get("stsz"), r9, i18);
    }

    private static IMpeg4Box seekTo(Parsable parsable, String str) throws InvalidBoxException {
        GhostBox ghostBox = new GhostBox();
        StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
        GhostBox ghostBox2 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            boolean z16 = false;
            while (true) {
                if (z16 || parsable.available() <= 0) {
                    break;
                }
                ghostBox.parse(parsable, null);
                if (!strNextToken.equalsIgnoreCase(ghostBox.getType())) {
                    parsable.skip(ghostBox.getSize() - 8);
                } else {
                    if (!stringTokenizer.hasMoreTokens()) {
                        ghostBox2 = ghostBox;
                        break;
                    }
                    z16 = true;
                }
            }
        }
        return ghostBox2;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.SeekTable
    public void parse(IDataSource iDataSource) throws InvalidBoxException {
        ParsableInputStreamWrapper parsableInputStreamWrapper = new ParsableInputStreamWrapper(iDataSource);
        if (seekTo(parsableInputStreamWrapper, "moov.trak.mdia") == null) {
            throw new InvalidBoxException("invalid mp4: no [mdia] was found!");
        }
        HashMap map = new HashMap(2);
        map.put("mdhd", this.mdhd);
        map.put("minf", new GhostBox());
        parseChunks(parsableInputStreamWrapper, map, null);
        if (seekTo(parsableInputStreamWrapper, "stbl") == null) {
            throw new InvalidBoxException("invalid mp4: no [stbl] was found!");
        }
        parseChunks(parsableInputStreamWrapper, this.essentialStblChunkMap, new Function1<HashSet<String>, Boolean>() { // from class: com.tencent.qqmusic.mediaplayer.seektable.mpeg4.Mp4SeekTable.1
            @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.Mp4SeekTable.Function1
            public Boolean call(HashSet<String> hashSet) {
                return Boolean.valueOf(Mp4SeekTable.needMoreChunks(hashSet));
            }
        });
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.SeekTable
    public long seek(long j16) {
        return seekInternal((int) Math.round((this.mdhd.getTimeScale() * j16) / 1000.0d));
    }
}
