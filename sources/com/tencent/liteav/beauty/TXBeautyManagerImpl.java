package com.tencent.liteav.beauty;

import android.graphics.Bitmap;
import com.tencent.liteav.base.annotations.JNINamespace;

@JNINamespace("liteav::manager")
/* loaded from: classes14.dex */
public class TXBeautyManagerImpl implements TXBeautyManager {
    private long mNativeBeautyManager;

    public TXBeautyManagerImpl(long j16) {
        this.mNativeBeautyManager = j16;
    }

    private static native void nativeDestroy(long j16);

    private static native void nativeEnableSharpnessEnhancement(long j16, boolean z16);

    private static native void nativeSetBeautyLevel(long j16, float f16);

    private static native void nativeSetBeautyStyle(long j16, int i16);

    private static native int nativeSetChinLevel(long j16, float f16);

    private static native int nativeSetEyeAngleLevel(long j16, float f16);

    private static native int nativeSetEyeDistanceLevel(long j16, float f16);

    private static native int nativeSetEyeLightenLevel(long j16, float f16);

    private static native int nativeSetEyeScaleLevel(long j16, float f16);

    private static native int nativeSetFaceBeautyLevel(long j16, float f16);

    private static native int nativeSetFaceNarrowLevel(long j16, float f16);

    private static native int nativeSetFaceShortLevel(long j16, float f16);

    private static native int nativeSetFaceSlimLevel(long j16, float f16);

    private static native int nativeSetFaceVLevel(long j16, float f16);

    private static native void nativeSetFilter(long j16, Bitmap bitmap);

    private static native void nativeSetFilterStrength(long j16, float f16);

    private static native int nativeSetForeheadLevel(long j16, float f16);

    private static native int nativeSetGreenScreenFile(long j16, String str);

    private static native int nativeSetLipsThicknessLevel(long j16, float f16);

    private static native void nativeSetMotionMute(long j16, boolean z16);

    private static native void nativeSetMotionTmpl(long j16, String str);

    private static native int nativeSetMouthShapeLevel(long j16, float f16);

    private static native int nativeSetNosePositionLevel(long j16, float f16);

    private static native int nativeSetNoseSlimLevel(long j16, float f16);

    private static native int nativeSetNoseWingLevel(long j16, float f16);

    private static native int nativeSetPounchRemoveLevel(long j16, float f16);

    private static native void nativeSetRuddyLevel(long j16, float f16);

    private static native int nativeSetSmileLinesRemoveLevel(long j16, float f16);

    private static native int nativeSetToothWhitenLevel(long j16, float f16);

    private static native void nativeSetWhitenessLevel(long j16, float f16);

    private static native int nativeSetWrinkleRemoveLevel(long j16, float f16);

    public void clear() {
        this.mNativeBeautyManager = 0L;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void enableSharpnessEnhancement(boolean z16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeEnableSharpnessEnhancement(j16, z16);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeDestroy(j16);
            this.mNativeBeautyManager = 0L;
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setBeautyLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetBeautyLevel(j16, f16);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setBeautyStyle(int i16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetBeautyStyle(j16, i16);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setChinLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetChinLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setEyeAngleLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetEyeAngleLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setEyeDistanceLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetEyeDistanceLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setEyeLightenLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetEyeLightenLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setEyeScaleLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetEyeScaleLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setFaceBeautyLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetFaceBeautyLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setFaceNarrowLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetFaceNarrowLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setFaceShortLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetFaceShortLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setFaceSlimLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetFaceSlimLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setFaceVLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetFaceVLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setFilter(Bitmap bitmap) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetFilter(j16, bitmap);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setFilterStrength(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetFilterStrength(j16, f16);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setForeheadLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetForeheadLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setGreenScreenFile(String str) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetGreenScreenFile(j16, str);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setLipsThicknessLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetLipsThicknessLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setMotionMute(boolean z16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetMotionMute(j16, z16);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setMotionTmpl(String str) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetMotionTmpl(j16, str);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setMouthShapeLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetMouthShapeLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setNosePositionLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetNosePositionLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setNoseSlimLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetNoseSlimLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setNoseWingLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetNoseWingLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setPounchRemoveLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetPounchRemoveLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setRuddyLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetRuddyLevel(j16, f16);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setSmileLinesRemoveLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetSmileLinesRemoveLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setToothWhitenLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetToothWhitenLevel(j16, f16);
        return 0;
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public void setWhitenessLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 != 0) {
            nativeSetWhitenessLevel(j16, f16);
        }
    }

    @Override // com.tencent.liteav.beauty.TXBeautyManager
    public int setWrinkleRemoveLevel(float f16) {
        long j16 = this.mNativeBeautyManager;
        if (j16 == 0) {
            return 0;
        }
        nativeSetWrinkleRemoveLevel(j16, f16);
        return 0;
    }
}
