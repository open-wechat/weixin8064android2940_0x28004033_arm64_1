package com.tencent.mm.plugin.finder.profile.widget;

import wq4.rv1;

/* loaded from: classes2.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f117945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(rv1 rv1Var) {
        super(0);
        this.f117945d = rv1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f117945d.getString(4);
        return string == null ? "" : string;
    }
}
