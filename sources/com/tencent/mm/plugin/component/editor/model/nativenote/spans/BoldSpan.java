package com.tencent.mm.plugin.component.editor.model.nativenote.spans;

import android.text.style.StyleSpan;
import xp1.h;

/* loaded from: classes13.dex */
public class BoldSpan extends StyleSpan implements h {
    public BoldSpan() {
        super(1);
    }

    @Override // xp1.h
    public Object getValue() {
        return Boolean.TRUE;
    }
}
