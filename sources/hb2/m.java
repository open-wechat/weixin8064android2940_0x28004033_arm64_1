package hb2;

/* loaded from: classes3.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f260449d;

    /* renamed from: e */
    public final /* synthetic */ float f260450e;

    public m(n nVar, float f16) {
        this.f260449d = nVar;
        this.f260450e = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f260449d;
        float fB = is4.a.b(nVar.getContext(), 24);
        float f16 = this.f260450e;
        nVar.w((int) (fB * f16), 14 * f16);
    }
}
