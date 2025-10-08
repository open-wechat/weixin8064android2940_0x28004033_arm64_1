package com.tencent.mm.plugin.appbrand.appstorage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class f implements p1 {

    /* renamed from: i, reason: collision with root package name */
    public static final e f71766i = new e(null);

    /* renamed from: m, reason: collision with root package name */
    public static final Map f71767m = new LinkedHashMap();

    /* renamed from: n, reason: collision with root package name */
    public static final Map f71768n = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final long f71769d;

    /* renamed from: e, reason: collision with root package name */
    public final String f71770e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f71771f;

    /* renamed from: g, reason: collision with root package name */
    public final f0 f71772g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f71773h;

    public f(long j16, String str, String str2, f0 f0Var) {
        this.f71769d = j16;
        this.f71770e = str2;
        this.f71771f = f0Var;
        f0 f0Var2 = new f0(j16, "AppBrandEncryptMMKVStorage#" + str + '#');
        this.f71772g = f0Var2;
        this.f71773h = Base64.decode(str2, 0);
        f0Var2.f71776d = new d(str, this);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public int A(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        return this.f71772g.A(appId);
    }

    public void a(String str) {
        f0 f0Var = this.f71772g;
        f0Var.f71777e.g();
        f0Var.f71777e.d();
        String[] strArrB = f0Var.f71777e.b();
        int length = strArrB != null ? strArrB.length : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptMMKVStorage", "storage after clearAll keySize = [" + length + ']', null);
        if (length > 0) {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).b(1817L, 13L, 1L);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public void b(int i16, String str) {
        f0 f0Var = this.f71771f;
        if (f0Var != null) {
            f0Var.b(i16, str);
        }
        this.f71772g.b(i16, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 l(int i16, String str, String str2, String str3, String dataType) {
        kotlin.jvm.internal.o.g(dataType, "dataType");
        int iB = z1.b(str2, str3);
        f0 f0Var = this.f71771f;
        if (f0Var != null) {
            f0Var.g(i16, str, str2, str3, dataType, iB);
        }
        return this.f71772g.g(i16, str, str2, str3, dataType, iB);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public Object[] n(int i16, String str, String str2) {
        return this.f71772g.n(i16, str, str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 o(int i16, String str, String str2) {
        f0 f0Var = this.f71771f;
        if (f0Var != null) {
            f0Var.o(i16, str, str2);
        }
        return this.f71772g.o(i16, str, str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public Object[] p(int i16, String str) {
        return this.f71772g.p(i16, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 r(int i16, String str, List kvInfo) {
        kotlin.jvm.internal.o.g(kvInfo, "kvInfo");
        return this.f71772g.r(i16, str, kvInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public List x(int i16, String str, List keys) {
        kotlin.jvm.internal.o.g(keys, "keys");
        ArrayList arrayList = new ArrayList();
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            arrayList.add(n(i16, str, (String) it.next()));
        }
        return arrayList;
    }
}
