package th1;

/* loaded from: classes.dex */
public final class b implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public ft4.e f364416a;

    public b(ft4.e eVar, int i16, kotlin.jvm.internal.i iVar) {
        this.f364416a = (i16 & 1) != 0 ? null : eVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
        this.f364416a = eVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && kotlin.jvm.internal.o.b(this.f364416a, ((b) obj).f364416a);
    }

    public int hashCode() {
        ft4.e eVar = this.f364416a;
        if (eVar == null) {
            return 0;
        }
        return eVar.hashCode();
    }

    public String toString() {
        return "HideCommonErrorAction(result=" + this.f364416a + ')';
    }
}
