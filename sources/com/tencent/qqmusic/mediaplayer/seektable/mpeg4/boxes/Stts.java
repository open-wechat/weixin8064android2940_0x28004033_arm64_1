package com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;

/* loaded from: classes15.dex */
public class Stts extends FullBox {
    int entryCount;
    int[] sampleCount;
    int[] sampleDelta;

    public int getEntryCount() {
        return this.entryCount;
    }

    public int[] getSampleCount() {
        return this.sampleCount;
    }

    public int[] getSampleDelta() {
        return this.sampleDelta;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.FullBox, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Box, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public void parse(Parsable parsable, Box box) throws InvalidBoxException {
        super.parse(parsable, box);
        int i16 = parsable.readInt();
        this.entryCount = i16;
        int[] iArr = new int[i16];
        this.sampleCount = iArr;
        int[] iArr2 = new int[i16];
        this.sampleDelta = iArr2;
        parsable.readIntArrayInterleaved(i16, iArr, iArr2);
    }
}
