package cc2;

/* loaded from: classes.dex */
public final class k2 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p8 f22381a;

    public k2(p8 p8Var) {
        this.f22381a = p8Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f22381a.f22515a, "jumpLiteApp fail", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f22381a.f22515a, "jumpLiteApp success", null);
    }
}
