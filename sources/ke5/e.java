package ke5;

/* loaded from: classes15.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final e f288965a;

    public e(e eVar) {
        this.f288965a = eVar;
    }

    public void a(int i16, int i17, Object obj, int i18, int i19) {
        e eVar = this.f288965a;
        if (eVar != null) {
            eVar.a(i16, i17, obj, i18, i19);
        }
    }

    public abstract void b(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36, int i37);

    public abstract void c(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36);

    public abstract void d(int i16, int i17, int i18, int i19, int i26, int[] iArr);

    public abstract void e(int i16, int i17, int i18, int i19, int i26, int i27, int i28);

    public abstract void f(int i16, int i17, int i18, int i19, int i26, long j16, int i27);

    public void g(int i16, int i17, int i18, int[] iArr) {
        e eVar = this.f288965a;
        if (eVar != null) {
            eVar.g(i16, i17, i18, iArr);
        }
    }

    public abstract void h(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28);

    public void i(int i16, int i17, int[] iArr, int[] iArr2) {
        e eVar = this.f288965a;
        if (eVar != null) {
            eVar.i(i16, i17, iArr, iArr2);
        }
    }

    public abstract void j(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29);

    public abstract void k(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28);

    public abstract void l(int i16, int i17, int i18, int i19, int i26, long j16);
}
