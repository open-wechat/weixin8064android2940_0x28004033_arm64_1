package com.tencent.mm.plugin.component.editor.model.nativenote.spans;

import android.text.style.LeadingMarginSpan;
import xp1.g;
import xp1.h;

/* loaded from: classes13.dex */
public class IndentationSpan extends LeadingMarginSpan.Standard implements h, g {

    /* renamed from: d, reason: collision with root package name */
    public final int f91188d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f91189e;

    public IndentationSpan(int i16, boolean z16) {
        super(i16);
        this.f91188d = i16;
        this.f91189e = z16;
    }

    @Override // xp1.g
    public g a() {
        return new IndentationSpan(this.f91188d, this.f91189e);
    }

    @Override // android.text.style.LeadingMarginSpan.Standard, android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z16) {
        if (this.f91189e) {
            return 0;
        }
        return this.f91188d;
    }

    @Override // xp1.h
    public Object getValue() {
        return Integer.valueOf(this.f91188d);
    }
}
