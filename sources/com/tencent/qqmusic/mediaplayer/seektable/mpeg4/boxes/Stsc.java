package com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;

/* loaded from: classes15.dex */
public class Stsc extends FullBox {
    int entryCount;
    int[] firstChunk;
    int[] sampleDescIndex;
    int[] samplesPerChunk;

    public int getEntryCount() {
        return this.entryCount;
    }

    public int[] getFirstChunk() {
        return this.firstChunk;
    }

    public int[] getSampleDescIndex() {
        return this.sampleDescIndex;
    }

    public int[] getSamplesPerChunk() {
        return this.samplesPerChunk;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.FullBox, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Box, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public void parse(Parsable parsable, Box box) throws InvalidBoxException {
        super.parse(parsable, box);
        int i16 = parsable.readInt();
        this.entryCount = i16;
        int[] iArr = new int[i16];
        this.firstChunk = iArr;
        int[] iArr2 = new int[i16];
        this.samplesPerChunk = iArr2;
        int[] iArr3 = new int[i16];
        this.sampleDescIndex = iArr3;
        parsable.readIntArrayInterleaved(i16, iArr, iArr2, iArr3);
    }
}
