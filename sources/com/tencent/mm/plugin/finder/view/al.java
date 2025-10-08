package com.tencent.mm.plugin.finder.view;

import android.os.Bundle;
import wq4.eu0;

/* loaded from: classes9.dex */
public final class al implements pp2.g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f123816a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f123817b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ eu0 f123818c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f123819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f123820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f123821f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f123822g;

    public al(String str, Bundle bundle, eu0 eu0Var, w0 w0Var, w2 w2Var, boolean z16, di5.l lVar) {
        this.f123816a = str;
        this.f123817b = bundle;
        this.f123818c = eu0Var;
        this.f123819d = w0Var;
        this.f123820e = w2Var;
        this.f123821f = z16;
        this.f123822g = lVar;
    }

    @Override // pp2.g5
    public final void a(pp2.ua uaVar) {
        b32.s1 s1Var = (b32.s1) uaVar;
        String strO0 = s1Var.O0();
        String str = this.f123816a;
        if (!kotlin.jvm.internal.o.b(str, strO0)) {
            ah0.v.V(new zk(this.f123819d, this.f123820e, this.f123817b, this.f123821f, this.f123822g));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderWxProfileHelper", "get contact success %s", str);
            ah0.v.V(new yk(s1Var, this.f123817b, this.f123818c, this.f123819d, this.f123820e, this.f123821f, this.f123822g));
        }
    }
}
