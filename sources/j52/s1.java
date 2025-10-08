package j52;

/* loaded from: classes.dex */
public final class s1 implements com.tencent.mm.ui.widget.picker.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f277214a;

    public s1(v1 v1Var) {
        this.f277214a = v1Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.x
    public final void a(int i16) {
        v1 v1Var = this.f277214a;
        com.tencent.mm.sdk.platformtools.m2.j(v1Var.f277249d, "[OnFirstOptionChange] " + ((Number) v1Var.C.get(i16)).intValue(), null);
        v1Var.K3((Integer) v1Var.C.get(i16));
    }
}
