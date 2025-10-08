package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f201727e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(m0 m0Var, String str) {
        super(0);
        this.f201726d = m0Var;
        this.f201727e = str;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201726d;
        sb6.append(m0Var.f201615a);
        sb6.append(". refreshTiles:");
        sb6.append(this.f201727e);
        sb6.append(". interrupted, stopped. '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
