package com.tencent.wevision2.modules.ocr;

/* loaded from: classes4.dex */
public class PaymentCode {
    public static final int COLOR_GREEN = 0;
    public static final int COLOR_OTHER = 2;
    public static final int COLOR_YELLOW = 1;
    public static final int MEDIUM_PAPER = 0;
    public static final int MEDIUM_SCREEN = 1;
    public int color;
    public float colorScore;
    public int medium;
    public float mediumScore;

    public PaymentCode(int i16, float f16, int i17, float f17) {
        this.color = i16;
        this.colorScore = f16;
        this.medium = i17;
        this.mediumScore = f17;
    }
}
