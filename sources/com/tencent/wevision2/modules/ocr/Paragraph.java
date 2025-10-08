package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;

/* loaded from: classes4.dex */
public class Paragraph {
    public PointF[] box;
    public Text[] lines;

    public Paragraph(Text[] textArr, PointF[] pointFArr) {
        this.lines = textArr;
        this.box = pointFArr;
    }
}
