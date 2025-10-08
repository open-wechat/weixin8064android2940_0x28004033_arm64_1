package xp4;

/* loaded from: classes7.dex */
public class f implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f425955a;

    public f(a aVar) {
        this.f425955a = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        a aVar = this.f425955a;
        aVar.K = false;
        rg0.j1.n().f345592b.s(30, aVar);
        rg0.j1.n().f345592b.s(i31.a.CTRL_INDEX, aVar);
    }
}
