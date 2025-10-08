package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(FinderCollapsibleTextView finderCollapsibleTextView) {
        super(0);
        this.f124659d = finderCollapsibleTextView;
    }

    @Override // di5.a
    public Object invoke() {
        return (FadeNeatTextView) this.f124659d.findViewById(R.id.c1_);
    }
}
