package ef4;

/* loaded from: classes10.dex */
public final class k implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f221017a;

    public k(s sVar) {
        this.f221017a = sVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        af4.o oVar;
        s sVar = this.f221017a;
        if (sVar.f221089l) {
            return;
        }
        sVar.f221082e.B3(2);
        af4.n nVar = sVar.f221082e.f210972d;
        if (nVar == null || (oVar = nVar.f2919d) == null) {
            return;
        }
        oVar.a(3, -3, "");
    }
}
