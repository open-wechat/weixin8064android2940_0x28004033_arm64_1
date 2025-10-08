package com.tencent.tav.coremedia;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class TextureInfo {
    public static boolean enableDebugInfo;
    private static final ArrayList<TextureInfo> textureList = new ArrayList<>();
    private int format;
    private int frameBuffer;
    public final int height;
    private boolean mixAlpha;
    private boolean needRelease;
    public final int preferRotation;
    private boolean released;
    public int surfaceTextureRotation;
    public float[] surfaceTextureTransform;
    public final int textureID;
    private Matrix textureMatrix;
    private Rect textureRect;
    public final int textureType;
    public final int width;

    public TextureInfo(int i16, int i17, int i18, int i19, int i26) {
        this(i16, i17, i18, i19, null, i26);
    }

    private void addTextureInfo(TextureInfo textureInfo) {
        if (enableDebugInfo) {
            ArrayList<TextureInfo> arrayList = textureList;
            synchronized (arrayList) {
                if (!arrayList.contains(textureInfo)) {
                    arrayList.add(textureInfo);
                }
            }
        }
    }

    public static String printTextureInfo() {
        StringBuilder sb6 = new StringBuilder();
        Iterator<TextureInfo> it = textureList.iterator();
        float f16 = 0.0f;
        while (it.hasNext()) {
            TextureInfo next = it.next();
            sb6.append("id:" + next.textureID);
            sb6.append(",size:" + next.width + "x" + next.height);
            sb6.append("\n");
            f16 += ((((float) (next.width * next.height)) * 3.0f) / 1024.0f) / 1024.0f;
        }
        return String.format("size:%d memory:%d info:%s", Integer.valueOf(textureList.size()), Integer.valueOf((int) f16), sb6.toString());
    }

    public boolean equals(Object obj) {
        return obj instanceof TextureInfo ? ((TextureInfo) obj).textureID == this.textureID : super.equals(obj);
    }

    public int getFormat() {
        return this.format;
    }

    public int getFrameBuffer() {
        return this.frameBuffer;
    }

    public int getSurfaceTextureRotation() {
        return this.surfaceTextureRotation;
    }

    public float[] getSurfaceTextureTransform() {
        return this.surfaceTextureTransform;
    }

    public Matrix getTextureMatrix() {
        return this.textureMatrix;
    }

    public Rect getTextureRect() {
        return this.textureRect;
    }

    public boolean isMixAlpha() {
        return this.mixAlpha;
    }

    public boolean isNeedRelease() {
        return this.needRelease;
    }

    public boolean isReleased() {
        return this.released;
    }

    public void release() {
        this.released = true;
        int i16 = this.frameBuffer;
        if (i16 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i16}, 0);
            this.frameBuffer = -1;
        }
        GLES20.glDeleteTextures(1, new int[]{this.textureID}, 0);
        if (enableDebugInfo) {
            ArrayList<TextureInfo> arrayList = textureList;
            synchronized (arrayList) {
                arrayList.remove(this);
            }
        }
    }

    public void setFormat(int i16) {
        this.format = i16;
    }

    public void setFrameBuffer(int i16) {
        this.frameBuffer = i16;
    }

    public void setMixAlpha(boolean z16) {
        this.mixAlpha = z16;
    }

    public void setSurfaceTextureRotation(int i16) {
        this.surfaceTextureRotation = i16;
    }

    public void setSurfaceTextureTransform(float[] fArr) {
        this.surfaceTextureTransform = fArr;
    }

    public void setTextureMatrix(Matrix matrix) {
        this.textureMatrix = matrix;
    }

    public void setTextureRect(Rect rect) {
        this.textureRect = rect;
    }

    public String toString() {
        return "TextureInfo{textureID=" + this.textureID + ", textureType=" + this.textureType + ", width=" + this.width + ", height=" + this.height + ", preferRotation=" + this.preferRotation + ", textureMatrix=" + this.textureMatrix + ", frameBuffer=" + this.frameBuffer + ", needRelease=" + this.needRelease + ", mixAlpha=" + this.mixAlpha + ", format=" + this.format + '}';
    }

    public TextureInfo(int i16, int i17, int i18, int i19, Matrix matrix, int i26) {
        this(i16, i17, i18, i19, matrix, i26, null);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextureInfo m293clone() {
        TextureInfo textureInfo = new TextureInfo(this.textureID, this.textureType, this.width, this.height, this.textureMatrix, this.preferRotation, this.surfaceTextureTransform);
        textureInfo.needRelease = true;
        textureInfo.textureRect = this.textureRect;
        textureInfo.surfaceTextureRotation = this.surfaceTextureRotation;
        return textureInfo;
    }

    public TextureInfo(int i16, int i17, int i18, int i19, Matrix matrix, int i26, float[] fArr) {
        this.frameBuffer = -1;
        this.needRelease = false;
        this.textureRect = null;
        this.mixAlpha = true;
        this.format = NativeBitmapStruct.GLFormat.GL_RGB;
        this.textureMatrix = matrix;
        this.textureID = i16;
        this.textureType = i17;
        this.width = i18;
        this.height = i19;
        this.preferRotation = i26;
        this.surfaceTextureTransform = fArr;
        addTextureInfo(this);
    }
}
