package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class za extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f71698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f71699e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(jb jbVar, String str) {
        super(0);
        this.f71698d = jbVar;
        this.f71699e = str;
    }

    @Override // di5.a
    public Object invoke() {
        jb jbVar = this.f71698d;
        ConcurrentHashMap concurrentHashMap = jbVar.f71228f;
        String str = this.f71699e;
        x3 x3Var = (x3) concurrentHashMap.get(str);
        h8 h8Var = x3Var != null ? x3Var.f71639d : null;
        if (h8Var != null) {
            return h8Var;
        }
        for (Map.Entry entry : jbVar.f71228f.entrySet()) {
            String str2 = (String) entry.getKey();
            x3 x3Var2 = (x3) entry.getValue();
            if (wk5.i0.x(str2, str, false, 2, null)) {
                return x3Var2.f71639d;
            }
        }
        return null;
    }
}
