package com.tencent.mm.plugin.appbrand.launching;

import java.util.HashMap;
import java.util.Set;

/* loaded from: classes8.dex */
public final class p7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f80009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(HashMap map) {
        super(0);
        this.f80009d = map;
    }

    @Override // di5.a
    public Object invoke() {
        Set<x6> setKeySet = this.f80009d.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        for (x6 x6Var : setKeySet) {
            v5 v5Var = v5.f80390a;
            kotlin.jvm.internal.o.d(x6Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "removePreGetDownloadUrlResult " + x6Var, null);
            v5.f80391b.remove(x6Var);
        }
        return oh5.f0.f319900a;
    }
}
