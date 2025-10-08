package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f292802a;

    /* renamed from: b, reason: collision with root package name */
    public final n f292803b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f292804c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f292805d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f292806e;

    public c0(Object obj, n nVar, di5.l lVar, Object obj2, Throwable th6) {
        this.f292802a = obj;
        this.f292803b = nVar;
        this.f292804c = lVar;
        this.f292805d = obj2;
        this.f292806e = th6;
    }

    public static c0 a(c0 c0Var, Object obj, n nVar, di5.l lVar, Object obj2, Throwable th6, int i16, Object obj3) {
        if ((i16 & 1) != 0) {
            obj = c0Var.f292802a;
        }
        if ((i16 & 2) != 0) {
            nVar = c0Var.f292803b;
        }
        n nVar2 = nVar;
        if ((i16 & 4) != 0) {
            lVar = c0Var.f292804c;
        }
        di5.l lVar2 = lVar;
        if ((i16 & 8) != 0) {
            obj2 = c0Var.f292805d;
        }
        Object obj4 = obj2;
        if ((i16 & 16) != 0) {
            th6 = c0Var.f292806e;
        }
        c0Var.getClass();
        return new c0(obj, nVar2, lVar2, obj4, th6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.o.b(this.f292802a, c0Var.f292802a) && kotlin.jvm.internal.o.b(this.f292803b, c0Var.f292803b) && kotlin.jvm.internal.o.b(this.f292804c, c0Var.f292804c) && kotlin.jvm.internal.o.b(this.f292805d, c0Var.f292805d) && kotlin.jvm.internal.o.b(this.f292806e, c0Var.f292806e);
    }

    public int hashCode() {
        Object obj = this.f292802a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        n nVar = this.f292803b;
        int iHashCode2 = (iHashCode + (nVar == null ? 0 : nVar.hashCode())) * 31;
        di5.l lVar = this.f292804c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f292805d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th6 = this.f292806e;
        return iHashCode4 + (th6 != null ? th6.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f292802a + ", cancelHandler=" + this.f292803b + ", onCancellation=" + this.f292804c + ", idempotentResume=" + this.f292805d + ", cancelCause=" + this.f292806e + ')';
    }

    public /* synthetic */ c0(Object obj, n nVar, di5.l lVar, Object obj2, Throwable th6, int i16, kotlin.jvm.internal.i iVar) {
        this(obj, (i16 & 2) != 0 ? null : nVar, (i16 & 4) != 0 ? null : lVar, (i16 & 8) != 0 ? null : obj2, (i16 & 16) != 0 ? null : th6);
    }
}
