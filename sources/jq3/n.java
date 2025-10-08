package jq3;

/* loaded from: classes9.dex */
public class n implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ r f282273d;

    public n(r rVar) {
        this.f282273d = rVar;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (!z16) {
            return true;
        }
        r rVar = this.f282273d;
        rVar.f282280h = f17;
        rVar.f282281i = f16;
        rVar.f282282m = (int) d17;
        return false;
    }
}
