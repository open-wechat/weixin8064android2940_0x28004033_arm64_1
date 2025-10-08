package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class c40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f106187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c40(v40 v40Var) {
        super(0);
        this.f106187d = v40Var;
    }

    @Override // di5.a
    public Object invoke() {
        v40 v40Var = this.f106187d;
        ViewGroup viewGroup = v40Var.f108634w;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("promoteBubbleContainer");
            throw null;
        }
        viewGroup.removeAllViews();
        y62.ct ctVar = (y62.ct) v40Var.T0(y62.ct.class);
        if (ctVar != null) {
            ctVar.P3(v40Var);
        }
        i.a1(v40Var, null, v40Var.f108630s, false, 4, null);
        return oh5.f0.f319900a;
    }
}
