package df4;

/* loaded from: classes10.dex */
public final class e implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f210956a;

    public e(h hVar) {
        this.f210956a = hVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        h hVar = this.f210956a;
        hVar.f210975g.postValue(Boolean.FALSE);
        af4.o oVar = hVar.f210972d.f2919d;
        if (oVar != null) {
            if (str == null) {
                str = "";
            }
            oVar.a(i16, i17, str);
        }
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        Void r46 = (Void) obj;
        h hVar = this.f210956a;
        hVar.f210975g.postValue(Boolean.FALSE);
        af4.o oVar = hVar.f210972d.f2919d;
        if (oVar != null) {
            oVar.onSuccess(r46);
        }
    }
}
