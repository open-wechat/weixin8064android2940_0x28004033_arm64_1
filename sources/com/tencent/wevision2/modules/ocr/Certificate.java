package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;
import lf5.a;

/* loaded from: classes13.dex */
public class Certificate {
    public static final int DEFECT_BLUR = 8;
    public static final int DEFECT_IMCOMPLETED = 1;
    public static final int DEFECT_OCCLUDED = 2;
    public static final int DEFECT_REFLECTION = 4;
    public static final int FACE_BACK = 2;
    public static final int FACE_FRONT = 1;
    public static final int FACE_UNKNOWN = 0;
    public static final int PITCH_STATE_BACK = 4;
    public static final int PITCH_STATE_BAD = 0;
    public static final int PITCH_STATE_FRONT = 3;
    public static final int PITCH_STATE_HORIZONTAL = 2;
    public static final int PITCH_STATE_NOT_HORIZONTAL = 1;
    public static final int TYPE_IDCARD = 0;
    public static final int TYPE_PASSPORT = 1;
    public PointF[] box;
    public PointF[] contours;
    public int defects;
    public int face;
    public int occludedPixels;
    public int reflectionPixels;

    static {
        int i16 = a.f298062a;
    }

    public Certificate(int i16, int i17, int i18, int i19, PointF[] pointFArr, PointF[] pointFArr2) {
        this.defects = i16;
        this.occludedPixels = i17;
        this.reflectionPixels = i18;
        this.face = i19;
        this.box = pointFArr;
        this.contours = pointFArr2;
    }

    public native int getPitchState(double d16, double d17, double d18);
}
