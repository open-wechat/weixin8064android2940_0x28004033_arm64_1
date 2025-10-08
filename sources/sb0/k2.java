package sb0;

/* loaded from: classes9.dex */
public final class k2 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ mh4.b2 f354335a;

    /* renamed from: b */
    public final /* synthetic */ n2 f354336b;

    public k2(mh4.b2 b2Var, n2 n2Var) {
        this.f354335a = b2Var;
        this.f354336b = n2Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearchLiteAppJsApiFeatureService", "createStore fail", null);
    }

    @Override // i40.f0
    public void success() {
        StringBuilder sb6 = new StringBuilder("create w1w liteapp store appid:");
        mh4.b2 b2Var = this.f354335a;
        sb6.append(b2Var);
        sb6.append(".liteAppId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", sb6.toString(), null);
        this.f354336b.aa(b2Var);
    }
}
