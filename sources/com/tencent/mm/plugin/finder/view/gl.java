package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes9.dex */
public final class gl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f124259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f124260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f124261f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f124262g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(w2 w2Var, Bundle bundle, boolean z16, di5.l lVar) {
        super(0);
        this.f124259d = w2Var;
        this.f124260e = bundle;
        this.f124261f = z16;
        this.f124262g = lVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        xl xlVar = xl.f125343a;
        View rootView = this.f124259d.f125216f;
        kotlin.jvm.internal.o.f(rootView, "rootView");
        xl.a(xlVar, rootView, this.f124260e, this.f124261f, this.f124262g);
        return oh5.f0.f319900a;
    }
}
