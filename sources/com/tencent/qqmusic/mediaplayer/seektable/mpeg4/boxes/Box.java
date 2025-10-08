package com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes15.dex */
public abstract class Box implements IMpeg4Box {
    private long largeSize;
    private int size;
    private byte[] type;
    private byte[] userType;

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public final long getSize() {
        long j16 = this.largeSize;
        return j16 != 0 ? j16 : this.size;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public final String getType() {
        return new String(this.type, Charset.defaultCharset());
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.mpeg4.boxes.IMpeg4Box
    public void parse(Parsable parsable, Box box) throws InvalidBoxException {
        if (box != null) {
            this.size = box.size;
            this.type = box.type;
            this.largeSize = box.largeSize;
            this.userType = box.userType;
            return;
        }
        this.size = parsable.readInt();
        byte[] bArr = new byte[4];
        this.type = bArr;
        parsable.readBytes(bArr, 0, bArr.length);
        int i16 = this.size;
        if (i16 == 1) {
            long j16 = parsable.readLong();
            this.largeSize = j16;
            if (j16 == 0) {
                throw new InvalidBoxException("invalid [" + getType() + "]: largeSize is 0!");
            }
        } else if (i16 == 0) {
            this.largeSize = parsable.available();
        } else if (i16 < 8) {
            throw new InvalidBoxException("invalid [" + getType() + "]: size is less than 8!");
        }
        if (Arrays.equals(this.type, "uuid".getBytes())) {
            byte[] bArr2 = new byte[16];
            this.userType = bArr2;
            parsable.readBytes(bArr2, 0, bArr2.length);
        }
    }
}
