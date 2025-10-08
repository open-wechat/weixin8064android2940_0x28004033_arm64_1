package qb2;

/* loaded from: classes.dex */
public final class g2 implements af4.o {

    /* renamed from: a */
    public final /* synthetic */ e4 f334380a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f334381b;

    /* renamed from: c */
    public final /* synthetic */ di5.p f334382c;

    public g2(e4 e4Var, di5.l lVar, di5.p pVar) {
        this.f334380a = e4Var;
        this.f334381b = lVar;
        this.f334382c = pVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f334380a.f334293d, "[WeCoin] initEngine onFailed", null);
        di5.p pVar = this.f334382c;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j(this.f334380a.f334293d, "[WeCoin] initEngine onSuccess", null);
        di5.l lVar = this.f334381b;
        if (lVar != null) {
            lVar.invoke(bool);
        }
    }
}
