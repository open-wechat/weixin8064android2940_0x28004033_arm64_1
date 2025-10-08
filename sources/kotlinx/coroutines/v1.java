package kotlinx.coroutines;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public abstract class v1 extends o0 {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f293333h = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f293334e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f293335f;

    /* renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.internal.a f293336g;

    public final void A(m1 m1Var) {
        kotlinx.coroutines.internal.a aVar = this.f293336g;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a();
            this.f293336g = aVar;
        }
        Object[] objArr = aVar.f293129a;
        int i16 = aVar.f293131c;
        objArr[i16] = m1Var;
        int length = (objArr.length - 1) & (i16 + 1);
        aVar.f293131c = length;
        int i17 = aVar.f293130b;
        if (length == i17) {
            int length2 = objArr.length;
            Object[] objArr2 = new Object[length2 << 1];
            ph5.v.o(objArr, objArr2, 0, i17, 0, 10, null);
            Object[] objArr3 = aVar.f293129a;
            int length3 = objArr3.length;
            int i18 = aVar.f293130b;
            ph5.v.o(objArr3, objArr2, length3 - i18, 0, i18, 4, null);
            aVar.f293129a = objArr2;
            aVar.f293130b = 0;
            aVar.f293131c = length2;
        }
    }

    public final void B(boolean z16) {
        this.f293334e += z16 ? 4294967296L : 1L;
        if (z16) {
            return;
        }
        this.f293335f = true;
    }

    public final boolean C() {
        return this.f293334e >= 4294967296L;
    }

    public abstract long D();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    public final boolean E() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlinx.coroutines.internal.a aVar = this.f293336g;
        if (aVar == null) {
            return false;
        }
        int i16 = aVar.f293130b;
        m1 m1Var = null;
        if (i16 != aVar.f293131c) {
            ?? r36 = aVar.f293129a;
            ?? r66 = r36[i16];
            r36[i16] = 0;
            aVar.f293130b = (i16 + 1) & (r36.length - 1);
            if (r66 == 0) {
                throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
            }
            m1Var = r66;
        }
        m1 m1Var2 = m1Var;
        if (m1Var2 == null) {
            return false;
        }
        m1Var2.run();
        return true;
    }

    public abstract void shutdown();

    @Override // kotlinx.coroutines.o0
    public final o0 y(int i16) {
        kotlinx.coroutines.internal.l.a(i16);
        return this;
    }

    public final void z(boolean z16) {
        long j16 = this.f293334e - (z16 ? 4294967296L : 1L);
        this.f293334e = j16;
        if (j16 <= 0 && this.f293335f) {
            shutdown();
        }
    }
}
