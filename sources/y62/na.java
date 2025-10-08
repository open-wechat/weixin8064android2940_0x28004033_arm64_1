package y62;

/* loaded from: classes.dex */
public final class na implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ta f431325a;

    public na(ta taVar) {
        this.f431325a = taVar;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e(this.f431325a.f431770m, "startLiteApp failed", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431325a.f431770m, "startLiteApp success", null);
    }
}
