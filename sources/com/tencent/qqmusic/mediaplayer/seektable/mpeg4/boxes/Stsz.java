package com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;

/* loaded from: classes15.dex */
public class Stsz extends FullBox {
    int[] entrySize;
    int sampleCount;
    int sampleSize;

    public int[] getEntrySize() {
        return this.entrySize;
    }

    public int getSampleCount() {
        return this.sampleCount;
    }

    public int getSampleSize() {
        return this.sampleSize;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.FullBox, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Box, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public void parse(Parsable parsable, Box box) throws InvalidBoxException {
        super.parse(parsable, box);
        this.sampleSize = parsable.readInt();
        int i16 = parsable.readInt();
        this.sampleCount = i16;
        if (this.sampleSize == 0) {
            this.entrySize = parsable.readIntArray(i16);
        }
        if (this.sampleSize == 0 && this.sampleCount == 0) {
            throw new InvalidBoxException("invalide stsz: both [sample_count] and [sample_size] is 0!");
        }
    }
}
