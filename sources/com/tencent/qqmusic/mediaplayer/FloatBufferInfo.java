package com.tencent.qqmusic.mediaplayer;

/* loaded from: classes13.dex */
public class FloatBufferInfo {
    public int bufferSize;
    public float[] floatBuffer;
    public float[] tempFloatBuffer;

    public void appendFloat(float[] fArr, int i16, int i17) {
        if (fArr == null || i16 < 0 || i17 <= 0 || i16 + i17 > fArr.length) {
            return;
        }
        setFloatBufferCapacity(this.bufferSize + i17);
        System.arraycopy(fArr, i16, this.floatBuffer, this.bufferSize, i17);
    }

    public FloatBufferInfo copy(FloatBufferInfo floatBufferInfo) {
        floatBufferInfo.bufferSize = this.bufferSize;
        floatBufferInfo.floatBuffer = this.floatBuffer;
        floatBufferInfo.tempFloatBuffer = this.tempFloatBuffer;
        return floatBufferInfo;
    }

    public void fillFloat(float[] fArr, int i16) {
        if (fArr == null || i16 <= 0 || i16 > fArr.length) {
            return;
        }
        this.floatBuffer = fArr;
        this.bufferSize = i16;
    }

    public void setFloatBufferCapacity(int i16) {
        float[] fArr = this.floatBuffer;
        if (fArr == null || fArr.length < i16) {
            this.floatBuffer = new float[i16];
        }
    }

    public void setTempFloatBufferCapacity(int i16) {
        float[] fArr = this.tempFloatBuffer;
        if (fArr == null || fArr.length < i16) {
            this.tempFloatBuffer = new float[i16];
        }
    }
}
