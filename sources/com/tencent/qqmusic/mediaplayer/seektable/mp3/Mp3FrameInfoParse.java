package com.tencent.qqmusic.mediaplayer.seektable.mp3;

import a51.e;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.r;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import com.tencent.wcdb.FileUtils;
import com.tencent.wxmm.v2encoder;
import com.tencent.wxmm.v2helper;

/* loaded from: classes15.dex */
class Mp3FrameInfoParse {
    private static final int DECODE_ERROR_IO_READ = -3;
    private static final int DECODE_ERROR_MEMORY_ALLOC = -2;
    private static final int DECODE_ERROR_SUCCESS = 0;
    private static final int DECODE_FAIL = -1;
    private static final String TAG = "Mp3FrameInfoParse";
    public static final int VBR_TYPE_CBR = 0;
    public static final int VBR_TYPE_VBRI = 1;
    public static final int VBR_TYPE_XING = 2;
    private static final int[][][] BitrateTable = {new int[][]{new int[]{0, 32, 64, 96, 128, 160, 192, 224, 256, 288, km.f31538e, r.CTRL_INDEX, 384, v2helper.EMethodEhanceHeadsetEC, FileUtils.S_IRWXU}, new int[]{0, 32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, km.f31538e, 384}, new int[]{0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, km.f31538e}}, new int[][]{new int[]{0, 32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256}, new int[]{0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160}, new int[]{0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160}}};
    private static final int[][] SAMPLE_RATE_TABLE = {new int[]{11025, 12000, 8000}, new int[]{0, 0, 0}, new int[]{22050, 24000, 16000}, new int[]{44100, 48000, 32000}};
    private static final int[][] SAMPLE_PER_FRAME = {new int[]{384, e.CTRL_INDEX, e.CTRL_INDEX}, new int[]{384, e.CTRL_INDEX, 576}, new int[]{384, e.CTRL_INDEX, 576}};

    public static class Mp3Info {
        int channels = 0;
        int bit_rate = 0;
        long sample_rate = 0;
        long duration = 0;
        int isVbr = 0;
        int idv2Size = 0;
        long firstFramePosition = 0;
        long firstFrameSize = 0;
        int mpeg_version = 0;
        int layer = 0;
        long lengthInFrames = 0;
        long fileLengthInBytes = 0;
        long[] toc_table = null;
        int flag_value = 0;
        int VBRType = 0;
        int entry_count = 0;
        int entry_size = 0;
        int scale_factor = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean IsMp3Header(com.tencent.qqmusic.mediaplayer.seektable.mp3.TrackPositionDataSource r21, byte[] r22, int r23, int r24, com.tencent.qqmusic.mediaplayer.seektable.mp3.Mp3FrameInfoParse.Mp3Info r25) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.seektable.mp3.Mp3FrameInfoParse.IsMp3Header(com.tencent.qqmusic.mediaplayer.seektable.mp3.TrackPositionDataSource, byte[], int, int, com.tencent.qqmusic.mediaplayer.seektable.mp3.Mp3FrameInfoParse$Mp3Info):boolean");
    }

    public static int parseFrameInfo(TrackPositionDataSource trackPositionDataSource, Mp3Info mp3Info) {
        int i16;
        int i17 = -1;
        if (trackPositionDataSource == null) {
            return -1;
        }
        byte[] bArr = new byte[1024];
        if (trackPositionDataSource.read(bArr, 1024) < 1024) {
            return -2;
        }
        long j16 = 0;
        if (Mp3DecodeBase.hasId3v2(bArr, 4)) {
            Logger.i(TAG, "hasId3v2");
            skipId3v2(trackPositionDataSource, bArr, mp3Info);
        } else {
            trackPositionDataSource.seek(0L);
        }
        long size = trackPositionDataSource.getSize();
        long j17 = mp3Info.idv2Size;
        if (j17 > 0 && size > j17) {
            size -= j17;
        }
        int i18 = 0;
        while (true) {
            long curPosition = trackPositionDataSource.getCurPosition();
            if (j17 > 0) {
                curPosition -= j17;
            }
            if (curPosition >= size / 10) {
                return -3;
            }
            if (i18 >= 3) {
                i16 = i18;
                if (trackPositionDataSource.seek(trackPositionDataSource.getCurPosition() - 3) < j16) {
                    return -3;
                }
            } else {
                i16 = i18;
            }
            int i19 = trackPositionDataSource.read(bArr, 1024);
            if (i19 == i17) {
                mp3Info.firstFramePosition = -1L;
                return -3;
            }
            i18 = i16 + i19;
            for (int i26 = 0; i26 + 4 <= i19; i26++) {
                if (255 == (bArr[i26] & 255) && 224 == (bArr[i26 + 1] & 224) && IsMp3Header(trackPositionDataSource, bArr, 1024, i26, mp3Info)) {
                    mp3Info.firstFramePosition = ((mp3Info.idv2Size + i18) - i19) + i26;
                    Logger.i(TAG, "FirstFramePos = " + mp3Info.firstFramePosition);
                    if (trackPositionDataSource.seek(mp3Info.firstFramePosition) < 0) {
                        return -1;
                    }
                    return (trackPositionDataSource.seek(0L) < 0 || !parseVBRFrameInfo(trackPositionDataSource, mp3Info)) ? -1 : 0;
                }
                j16 = 0;
            }
            i17 = -1;
        }
    }

    private static boolean parseVBRFrameInfo(TrackPositionDataSource trackPositionDataSource, Mp3Info mp3Info) {
        if (trackPositionDataSource == null || mp3Info == null) {
            return false;
        }
        long j16 = mp3Info.sample_rate;
        int i16 = mp3Info.channels;
        byte[] bArr = new byte[1024];
        long j17 = 21;
        if (mp3Info.mpeg_version == 0) {
            if (i16 != 1) {
                j17 = 36;
            }
        } else if (i16 == 1) {
            j17 = 13;
        }
        if (trackPositionDataSource.seek(trackPositionDataSource.getCurPosition() + j17) < 0 || trackPositionDataSource.read(bArr, 1024) < 1024) {
            return false;
        }
        if (Mp3DecodeBase.isXingVBRheader(bArr, 4)) {
            Logger.i(TAG, "is Xing VBR");
            mp3Info.VBRType = 2;
            mp3Info.isVbr = 1;
            parseXingInfo(bArr, j16, mp3Info);
            return true;
        }
        if (trackPositionDataSource.seek(trackPositionDataSource.getCurPosition() - (j17 + 1024)) < 0 || trackPositionDataSource.seek(trackPositionDataSource.getCurPosition() + 36) < 0 || trackPositionDataSource.read(bArr, 1024) < 1024) {
            return false;
        }
        if (Mp3DecodeBase.isVBRIVBRHeader(bArr, 4)) {
            Logger.i(TAG, "is VBRI VBR");
            mp3Info.VBRType = 1;
            mp3Info.isVbr = 1;
            parseVBRIInfo(mp3Info, bArr, j16);
        } else {
            Logger.i(TAG, "is CBR");
            mp3Info.VBRType = 0;
            long size = trackPositionDataSource.getSize();
            if (mp3Info.fileLengthInBytes <= 0) {
                mp3Info.fileLengthInBytes = size;
            }
            mp3Info.duration = (long) (((mp3Info.fileLengthInBytes - mp3Info.idv2Size) * 8.0f) / mp3Info.bit_rate);
        }
        return true;
    }

    private static void parseVBRIInfo(Mp3Info mp3Info, byte[] bArr, long j16) {
        int i16;
        long[] jArr;
        int unsignedInt24;
        if (bArr == null || mp3Info == null) {
            return;
        }
        long j17 = Mp3DecodeBase.readLong(bArr, 10, 4);
        mp3Info.fileLengthInBytes = j17;
        long j18 = Mp3DecodeBase.readLong(bArr, 14, 4);
        if (j18 > 0 && j16 > 0) {
            int i17 = mp3Info.mpeg_version;
            int i18 = mp3Info.layer - 1;
            mp3Info.lengthInFrames = j18;
            mp3Info.duration = (long) ((((j18 * SAMPLE_PER_FRAME[i17][i18]) * 1.0d) / j16) * 1000.0d);
        }
        int i19 = Mp3DecodeBase.readShort(bArr, 18, 2);
        int i26 = Mp3DecodeBase.readShort(bArr, 20, 2);
        int i27 = Mp3DecodeBase.readShort(bArr, 22, 2);
        if (i19 <= 0 || i26 <= 0) {
            return;
        }
        int i28 = i19 + 1;
        long[] jArr2 = new long[i28];
        long j19 = mp3Info.firstFramePosition;
        int i29 = j19 > 0 ? (int) (0 + j19) : 0;
        long j26 = mp3Info.firstFrameSize;
        if (j26 > 0) {
            i29 = (int) (i29 + j26);
        }
        int i36 = 24;
        int i37 = 1;
        while (true) {
            if (i37 >= i28) {
                break;
            }
            if (i27 == 1) {
                int i38 = Mp3DecodeBase.readByte(bArr, i36, 1);
                i36++;
                jArr = jArr2;
                i16 = i38;
            } else {
                if (i27 == 2) {
                    unsignedInt24 = Mp3DecodeBase.readShort(bArr, i36, 2);
                    i36 += 2;
                } else if (i27 == 3) {
                    unsignedInt24 = Mp3DecodeBase.readUnsignedInt24(bArr, i36, 3);
                    i36 += 3;
                } else if (i27 == 4) {
                    int i39 = Mp3DecodeBase.readInt(bArr, i36, 4);
                    i36 += 4;
                    jArr = jArr2;
                    i16 = i39;
                } else {
                    i16 = -1;
                    jArr = null;
                }
                jArr = jArr2;
                i16 = unsignedInt24;
            }
            if (i16 < 0) {
                jArr2 = jArr;
                break;
            }
            i29 += i16 * i26;
            if (i29 >= j17) {
                i29 = (int) j17;
            }
            jArr[i37] = i29;
            i37++;
            jArr2 = jArr;
        }
        mp3Info.entry_count = i19;
        mp3Info.entry_size = i27;
        mp3Info.scale_factor = i26;
        mp3Info.toc_table = jArr2;
    }

    private static void parseXingInfo(byte[] bArr, long j16, Mp3Info mp3Info) {
        long[] jArr;
        if (bArr == null || mp3Info == null) {
            return;
        }
        int i16 = Mp3DecodeBase.readInt(bArr, 4, 4);
        int i17 = 8;
        if ((i16 & 1) == 1) {
            long j17 = Mp3DecodeBase.readLong(bArr, 8, 4) - 1;
            if (j17 > 0 && j16 > 0) {
                int i18 = mp3Info.mpeg_version;
                int i19 = mp3Info.layer - 1;
                mp3Info.lengthInFrames = j17;
                mp3Info.duration = (long) ((((j17 * SAMPLE_PER_FRAME[i18][i19]) * 1.0d) / j16) * 1000.0d);
            }
            i17 = 12;
        }
        if ((i16 & 2) == 2) {
            mp3Info.fileLengthInBytes = Mp3DecodeBase.readLong(bArr, i17, 4);
            i17 += 4;
        }
        if ((i16 & 4) == 4) {
            jArr = new long[100];
            for (int i26 = 0; i26 < 100; i26++) {
                jArr[i26] = bArr[i26 + i17] & 255;
            }
        } else {
            jArr = null;
        }
        if (i16 <= 0 || jArr == null) {
            return;
        }
        mp3Info.toc_table = jArr;
        mp3Info.flag_value = i16;
    }

    private static void skipId3v2(TrackPositionDataSource trackPositionDataSource, byte[] bArr, Mp3Info mp3Info) {
        int i16;
        boolean z16;
        if (trackPositionDataSource != null && bArr != null && bArr[0] == 73 && bArr[1] == 68 && bArr[2] == 51) {
            int i17 = ((bArr[6] & 127) << 21) + ((bArr[7] & 127) << 14) + ((bArr[8] & 127) << 7) + (bArr[9] & 127);
            if ((bArr[5] & v2encoder.enumCODEC_vcodec2) != 0) {
                i16 = i17 + 20;
                z16 = true;
            } else {
                i16 = i17 + 10;
                z16 = false;
            }
            if (trackPositionDataSource.seek(i16) < 0) {
                return;
            }
            if (!z16) {
                byte[] bArr2 = new byte[1];
                int i18 = trackPositionDataSource.read(bArr2, 1);
                while (bArr2[0] == 0 && i18 == 1) {
                    i16++;
                    i18 = trackPositionDataSource.read(bArr2, 1);
                }
            }
            mp3Info.idv2Size = i16;
            Logger.i(TAG, "id3V2 Size: " + mp3Info.idv2Size);
            trackPositionDataSource.seek((long) i16);
        }
    }
}
