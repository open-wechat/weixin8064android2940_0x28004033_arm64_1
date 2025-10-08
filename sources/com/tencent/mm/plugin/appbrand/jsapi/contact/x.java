package com.tencent.mm.plugin.appbrand.jsapi.contact;

import wq4.ze3;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze3 f75897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f75898e;

    public x(y yVar, ze3 ze3Var) {
        this.f75898e = yVar;
        this.f75897d = ze3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f75898e;
        yVar.f75902d.C(yVar.f75900b, yVar.f75901c, this.f75897d.f415958d, yVar.f75899a);
    }
}
