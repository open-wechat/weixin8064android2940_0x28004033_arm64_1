package th1;

/* loaded from: classes7.dex */
public final class c implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public ft4.e f364429a;

    public c(ft4.e eVar, int i16, kotlin.jvm.internal.i iVar) {
        this.f364429a = (i16 & 1) != 0 ? null : eVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
        this.f364429a = eVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.o.b(this.f364429a, ((c) obj).f364429a);
    }

    public int hashCode() {
        ft4.e eVar = this.f364429a;
        if (eVar == null) {
            return 0;
        }
        return eVar.hashCode();
    }

    public String toString() {
        return "PushDownActivityAction(result=" + this.f364429a + ')';
    }
}
