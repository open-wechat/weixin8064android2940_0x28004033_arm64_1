package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import wq4.mj6;

/* loaded from: classes9.dex */
public final class jl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f124447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f124448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w2 f124449f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl(Bundle bundle, Object obj, w2 w2Var) {
        super(0);
        this.f124447d = bundle;
        this.f124448e = obj;
        this.f124449f = w2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String strA = vc5.e.a(((mj6) this.f124448e).toByteArray());
        Bundle bundle = this.f124447d;
        bundle.putString("UserPreviewInfo", strA);
        xl xlVar = xl.f125343a;
        w2 w2Var = this.f124449f;
        View rootView = w2Var.f125216f;
        kotlin.jvm.internal.o.f(rootView, "rootView");
        xlVar.h(rootView, bundle);
        View rootView2 = w2Var.f125216f;
        kotlin.jvm.internal.o.f(rootView2, "rootView");
        xlVar.j(rootView2, bundle);
        View rootView3 = w2Var.f125216f;
        kotlin.jvm.internal.o.f(rootView3, "rootView");
        xlVar.i(rootView3, bundle);
        return oh5.f0.f319900a;
    }
}
