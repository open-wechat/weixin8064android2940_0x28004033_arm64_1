package com.tencent.mm.plugin.wenote.model.nativenote.spans;

import android.text.style.BackgroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import vl4.h;

/* loaded from: classes10.dex */
public class HighlightSpan extends BackgroundColorSpan implements h {
    public HighlightSpan() {
        super(a3.f181960a.getResources().getColor(R.color.aec));
    }

    @Override // vl4.h
    public Object getValue() {
        return Boolean.TRUE;
    }
}
