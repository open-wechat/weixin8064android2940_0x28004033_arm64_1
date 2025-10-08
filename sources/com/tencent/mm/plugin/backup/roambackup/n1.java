package com.tencent.mm.plugin.backup.roambackup;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f87240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f87241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f87242f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(o1 o1Var, boolean z16, long j16) {
        super(0);
        this.f87240d = o1Var;
        this.f87241e = z16;
        this.f87242f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", 2);
        jSONObject.put("packageId", this.f87242f);
        String str = this.f87241e ? "roamLiteStartBackupResult" : "roamLiteStartRestoreResult";
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f87240d.ga(str, string);
        return oh5.f0.f319900a;
    }
}
