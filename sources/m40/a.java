package m40;

/* loaded from: classes4.dex */
public class a implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ double[] f302204d;

    /* renamed from: e */
    public final /* synthetic */ double[] f302205e;

    public a(b bVar, double[] dArr, double[] dArr2) {
        this.f302204d = dArr;
        this.f302205e = dArr2;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        this.f302204d[0] = f17;
        this.f302205e[0] = f16;
        return false;
    }
}
