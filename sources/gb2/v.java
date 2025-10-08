package gb2;

/* loaded from: classes3.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f237121d;

    /* renamed from: e */
    public final /* synthetic */ float f237122e;

    public v(w wVar, float f16) {
        this.f237121d = wVar;
        this.f237122e = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f237121d;
        float fB = is4.a.b(wVar.getContext(), 24);
        float f16 = this.f237122e;
        wVar.w((int) (fB * f16), 14 * f16);
    }
}
