package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;

/* loaded from: classes4.dex */
public class Text {
    public PointF[] box;
    public Char[] chars;
    public String content;
    float score;

    public Text(String str, Char[] charArr, PointF[] pointFArr, float f16) {
        this.content = str;
        this.chars = charArr;
        this.box = pointFArr;
        this.score = f16;
    }
}
