package fe2;

/* loaded from: classes.dex */
public final class h5 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l5 f228107a;

    public h5(l5 l5Var) {
        this.f228107a = l5Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        l5 l5Var = this.f228107a;
        td2.c cVar = l5Var.f389183c;
        if (cVar != null) {
            aj0.c.e(cVar, aj0.b.f3792p, null, 2, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "showAlertDialog click bOk:" + z16, null);
    }
}
