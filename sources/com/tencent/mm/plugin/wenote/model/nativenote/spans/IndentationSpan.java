package com.tencent.mm.plugin.wenote.model.nativenote.spans;

import android.text.style.LeadingMarginSpan;
import vl4.g;
import vl4.h;

/* loaded from: classes13.dex */
public class IndentationSpan extends LeadingMarginSpan.Standard implements h, g {

    /* renamed from: d, reason: collision with root package name */
    public final int f177930d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f177931e;

    public IndentationSpan(int i16, boolean z16) {
        super(i16);
        this.f177930d = i16;
        this.f177931e = z16;
    }

    @Override // vl4.g
    public g a() {
        return new IndentationSpan(this.f177930d, this.f177931e);
    }

    @Override // android.text.style.LeadingMarginSpan.Standard, android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z16) {
        if (this.f177931e) {
            return 0;
        }
        return this.f177930d;
    }

    @Override // vl4.h
    public Object getValue() {
        return Integer.valueOf(this.f177930d);
    }
}
