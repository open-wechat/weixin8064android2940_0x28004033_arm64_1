package com.tencent.mm.plugin.wenote.model.nativenote.spans;

import android.text.style.StyleSpan;
import vl4.h;

/* loaded from: classes13.dex */
public class BoldSpan extends StyleSpan implements h {
    public BoldSpan() {
        super(1);
    }

    @Override // vl4.h
    public Object getValue() {
        return Boolean.TRUE;
    }
}
