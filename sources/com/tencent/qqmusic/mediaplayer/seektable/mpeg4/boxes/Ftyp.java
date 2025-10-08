package com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;

/* loaded from: classes15.dex */
public class Ftyp extends Box {
    int[] compatibleBrands;
    int majorBrand;
    int minorVersion;

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.Box, com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public void parse(Parsable parsable, Box box) throws InvalidBoxException {
        super.parse(parsable, box);
        this.majorBrand = parsable.readInt();
        this.minorVersion = parsable.readInt();
        int iAvailable = ((int) parsable.available()) / 4;
        if (iAvailable > 0) {
            this.compatibleBrands = parsable.readIntArray(iAvailable);
        }
    }
}
