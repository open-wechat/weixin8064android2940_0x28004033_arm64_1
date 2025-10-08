package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;

/* loaded from: classes3.dex */
public class Char {
    public PointF[] box;
    public String content;

    public Char(String str, PointF[] pointFArr) {
        this.content = str;
        this.box = pointFArr;
    }
}
