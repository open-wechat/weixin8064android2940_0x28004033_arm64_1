package xp4;

/* loaded from: classes7.dex */
public class k implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f426018a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f426019b;

    public k(o oVar, com.tencent.mm.storage.d3 d3Var) {
        this.f426019b = oVar;
        this.f426018a = d3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        o oVar = this.f426019b;
        if (z16) {
            oVar.c(this.f426018a);
        } else {
            oVar.b(0);
        }
        oVar.f426073q.dismiss();
    }
}
