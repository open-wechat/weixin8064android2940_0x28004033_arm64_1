package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;

/* loaded from: classes4.dex */
public class Watermark {
    public PointF[] box;
    public float score;

    public Watermark(PointF[] pointFArr, float f16) {
        this.box = pointFArr;
        this.score = f16;
    }
}
