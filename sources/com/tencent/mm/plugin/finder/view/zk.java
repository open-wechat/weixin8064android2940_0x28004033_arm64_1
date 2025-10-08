package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes9.dex */
public final class zk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f125433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f125434e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f125435f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f125436g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f125437h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(w0 w0Var, w2 w2Var, Bundle bundle, boolean z16, di5.l lVar) {
        super(0);
        this.f125433d = w0Var;
        this.f125434e = w2Var;
        this.f125435f = bundle;
        this.f125436g = z16;
        this.f125437h = lVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        this.f125433d.a();
        xl xlVar = xl.f125343a;
        View rootView = this.f125434e.f125216f;
        kotlin.jvm.internal.o.f(rootView, "rootView");
        xl.a(xlVar, rootView, this.f125435f, this.f125436g, this.f125437h);
        return oh5.f0.f319900a;
    }
}
