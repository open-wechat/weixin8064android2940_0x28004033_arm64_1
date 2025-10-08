package com.tencent.mm.plugin.appbrand.service;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class u implements kg.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f83619a;

    public u(v vVar, WeakReference weakReference) {
        this.f83619a = weakReference;
    }

    @Override // kg.a
    public void a(String str, di5.l lVar) {
    }

    @Override // kg.a
    public byte[] readDataFromURLSync(String str) {
        byte[] bArrA = dd.a.f210114a.a(str, (c0) this.f83619a.get());
        return bArrA == null ? new byte[0] : bArrA;
    }
}
