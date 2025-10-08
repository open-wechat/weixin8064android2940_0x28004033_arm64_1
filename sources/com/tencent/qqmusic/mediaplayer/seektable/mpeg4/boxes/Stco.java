package com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;

/* loaded from: classes15.dex */
public class Stco extends FullBox {
    int[] chunkOffset;
    int entryCount;

    public int[] getChunkOffset() {
        return this.chunkOffset;
    }

    public int getEntryCount() {
        return this.entryCount;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.FullBox, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Box, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public void parse(Parsable parsable, Box box) throws InvalidBoxException {
        super.parse(parsable, box);
        int i16 = parsable.readInt();
        this.entryCount = i16;
        this.chunkOffset = parsable.readIntArray(i16);
    }
}
