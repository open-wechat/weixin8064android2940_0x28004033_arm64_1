package com.tencent.wevision2.modules.privacy;

import android.graphics.RectF;
import lf5.a;

/* loaded from: classes4.dex */
public class PrivacyArea {
    public int label;
    public RectF rect;
    public float score;

    static {
        int i16 = a.f298062a;
    }

    public PrivacyArea(int i16, float f16, RectF rectF) {
        this.label = i16;
        this.score = f16;
        this.rect = rectF;
    }
}
