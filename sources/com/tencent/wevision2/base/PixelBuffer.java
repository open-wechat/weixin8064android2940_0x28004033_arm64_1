package com.tencent.wevision2.base;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class PixelBuffer {
    private ByteBuffer data;
    private int format;
    private int height;
    private int width;

    public PixelBuffer(int i16, int i17, int i18, ByteBuffer byteBuffer) {
        this.width = i16;
        this.height = i17;
        this.format = i18;
        this.data = byteBuffer;
    }

    public ByteBuffer getData() {
        return this.data;
    }

    public int getFormat() {
        return this.format;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
