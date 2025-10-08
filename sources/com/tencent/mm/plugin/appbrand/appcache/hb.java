package com.tencent.mm.plugin.appbrand.appcache;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class hb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f71188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f71189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(jb jbVar, String str) {
        super(0);
        this.f71188d = jbVar;
        this.f71189e = str;
    }

    @Override // di5.a
    public Object invoke() {
        jb jbVar = this.f71188d;
        ConcurrentHashMap concurrentHashMap = jbVar.f71228f;
        String str = this.f71189e;
        x3 x3Var = (x3) concurrentHashMap.get(str);
        if (x3Var != null) {
            return x3Var;
        }
        String[] strArr = {com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true), com.tencent.mm.plugin.appbrand.appstorage.k1.i(str)};
        x3 x3Var2 = null;
        for (int i16 = 0; i16 < 2; i16++) {
            String str2 = strArr[i16];
            if (!kotlin.jvm.internal.o.b(str2, str) && (x3Var2 = (x3) jbVar.f71228f.get(str2)) != null) {
                break;
            }
        }
        return x3Var2;
    }
}
