package d35;

/* loaded from: classes.dex */
public final class p0 implements com.tencent.mm.pluginsdk.ui.g2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f207941d;

    public p0(d1 d1Var) {
        this.f207941d = d1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactSearchMvvmListUIC", "onSelectChange " + i16 + ' ' + str, null);
        if (i16 != 1 || str == null) {
            return;
        }
        d1 d1Var = this.f207941d;
        ft4.f fVarD3 = d1Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.v0(str));
        }
        ft4.f fVarD32 = d1Var.D3();
        if (fVarD32 != null) {
            fVarD32.v(new x25.w0(str));
        }
    }
}
