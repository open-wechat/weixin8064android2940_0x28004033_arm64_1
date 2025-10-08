package com.tencent.mm.plugin.appbrand.launching;

import android.util.Pair;

/* loaded from: classes8.dex */
public final class o8 implements p8 {

    /* renamed from: d, reason: collision with root package name */
    public final String f79983d;

    /* renamed from: e, reason: collision with root package name */
    public final String f79984e;

    /* renamed from: f, reason: collision with root package name */
    public final String f79985f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f79986g;

    /* renamed from: h, reason: collision with root package name */
    public long f79987h;

    /* renamed from: i, reason: collision with root package name */
    public long f79988i;

    /* renamed from: m, reason: collision with root package name */
    public long f79989m;

    public o8(String str, String str2, String str3, boolean z16) {
        this.f79983d = str;
        this.f79984e = str2;
        this.f79985f = str3;
        this.f79986g = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public long a() {
        return this.f79987h;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public long b() {
        return this.f79988i;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public long c() {
        return this.f79989m;
    }

    public Pair d() {
        h21.b5 b5VarG1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f79987h = System.currentTimeMillis();
        String str = this.f79984e;
        if (str == null || str.length() == 0) {
            h21.g3 g3Var = (h21.g3) com.tencent.mm.plugin.appbrand.app.h9.Ma(h21.g3.class);
            String str2 = this.f79983d;
            kotlin.jvm.internal.o.d(str2);
            b5VarG1 = g3Var.G1(str2, new String[0]);
        } else {
            b5VarG1 = ((h21.g3) com.tencent.mm.plugin.appbrand.app.h9.Ma(h21.g3.class)).v1(str, new String[0]);
        }
        if (b5VarG1 != null && !this.f79986g) {
            String field_appId = b5VarG1.field_appId;
            kotlin.jvm.internal.o.f(field_appId, "field_appId");
            boolean zB = com.tencent.mm.plugin.appbrand.launching.precondition.z.b(field_appId, b5VarG1.F0(), this.f79985f, null, 8, null);
            com.tencent.mm.sdk.platformtools.m2.j("LaunchPreconditionTaskGetBackupWxaAttrs", "callSync for username:" + b5VarG1.field_username + ", appId:" + b5VarG1.field_appId + ", path:" + this.f79985f + ", pathAccessible:" + zB, null);
            if (!zB) {
                Pair pairCreate = Pair.create(null, Boolean.FALSE);
                kotlin.jvm.internal.o.f(pairCreate, "create(...)");
                return pairCreate;
            }
        }
        Pair pairCreate2 = Pair.create(b5VarG1, Boolean.FALSE);
        kotlin.jvm.internal.o.f(pairCreate2, "create(...)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f79988i = jCurrentTimeMillis;
        this.f79989m = jCurrentTimeMillis - this.f79987h;
        return pairCreate2;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public String name() {
        return "LaunchPreconditionTaskGetBackupWxaAttrs";
    }
}
