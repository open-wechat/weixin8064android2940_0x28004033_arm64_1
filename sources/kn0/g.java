package kn0;

/* loaded from: classes13.dex */
public class g implements v63.o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f291632d;

    public g(s sVar) {
        this.f291632d = sVar;
    }

    @Override // v63.o
    public boolean a(byte[] bArr) {
        s sVar = this.f291632d;
        if (!sVar.A() || bArr == null || bArr.length == 0) {
            return false;
        }
        long jLongValue = ((Long) sVar.F().first).longValue();
        e eVar = new e(sVar);
        om0.k kVar = sVar.I;
        kVar.getClass();
        kVar.d(new om0.f(kVar, bArr, jLongValue, eVar));
        return false;
    }
}
