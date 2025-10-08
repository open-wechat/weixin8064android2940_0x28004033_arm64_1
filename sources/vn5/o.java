package vn5;

/* loaded from: classes14.dex */
public class o implements tn5.a {

    /* renamed from: d */
    public final /* synthetic */ co5.e f385162d;

    /* renamed from: e */
    public final /* synthetic */ tn5.a f385163e;

    /* renamed from: f */
    public final /* synthetic */ rn5.s f385164f;

    /* renamed from: g */
    public final /* synthetic */ p f385165g;

    public o(p pVar, co5.e eVar, tn5.a aVar, rn5.s sVar) {
        this.f385165g = pVar;
        this.f385162d = eVar;
        this.f385163e = aVar;
        this.f385164f = sVar;
    }

    @Override // tn5.a
    public void call() {
        co5.e eVar = this.f385162d;
        if (eVar.b()) {
            return;
        }
        rn5.s sVarD = this.f385165g.d(this.f385163e);
        eVar.a(sVarD);
        if (sVarD.getClass() == c0.class) {
            ((c0) sVarD).f385110d.a(this.f385164f);
        }
    }
}
