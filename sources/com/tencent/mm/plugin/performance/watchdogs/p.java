package com.tencent.mm.plugin.performance.watchdogs;

import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f144303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f144304e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(long j16, long j17) {
        super(1);
        this.f144303d = j16;
        this.f144304e = j17;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        yh.i0 i0Var = yh.k0.f436737a;
        long j16 = this.f144303d;
        long j17 = this.f144304e;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hprof", (String) it);
        } catch (Throwable th6) {
            vi.j.d("Matrix.Safe", th6, "", new Object[0]);
        }
        i0Var.a(new yh.j0(200, null, 0, 0, j16, j17, 0L, 0, null, 0, null, 0, null, 0L, 0L, 0L, null, null, 0, 1, 0, 0, 0, 0L, null, null, yh.l0.b(jSONObject), 0, 0, null, null, 0, 0, -67633202, 1, null));
        return oh5.f0.f319900a;
    }
}
