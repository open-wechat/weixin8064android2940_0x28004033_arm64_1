package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class yx implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f128428a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f128429b;

    public yx(qy qyVar, String str) {
        this.f128428a = qyVar;
        this.f128429b = str;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("stop fail before play new ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : null);
        com.tencent.mm.sdk.platformtools.m2.e("FinderProjectionScreenUIC", sb6.toString(), null);
        qy.B3(this.f128428a, this.f128429b, "StopFail");
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        qy.B3(this.f128428a, this.f128429b, "StopSuccess");
    }
}
