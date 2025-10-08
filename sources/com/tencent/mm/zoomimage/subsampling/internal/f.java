package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201567d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f201568e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m0 m0Var, String str) {
        super(0);
        this.f201567d = m0Var;
        this.f201568e = str;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201567d;
        sb6.append(m0Var.f201615a);
        sb6.append(". cleanTileDecoder:");
        sb6.append(this.f201568e);
        sb6.append(". '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
