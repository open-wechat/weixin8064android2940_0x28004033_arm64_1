package th1;

/* loaded from: classes7.dex */
public final class d2 implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f364439a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f364440b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f364441c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f364442d;

    public d2(CharSequence title, CharSequence charSequence, CharSequence charSequence2, di5.a aVar) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f364439a = title;
        this.f364440b = charSequence;
        this.f364441c = charSequence2;
        this.f364442d = aVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return kotlin.jvm.internal.o.b(this.f364439a, d2Var.f364439a) && kotlin.jvm.internal.o.b(this.f364440b, d2Var.f364440b) && kotlin.jvm.internal.o.b(this.f364441c, d2Var.f364441c) && kotlin.jvm.internal.o.b(this.f364442d, d2Var.f364442d);
    }

    public int hashCode() {
        int iHashCode = this.f364439a.hashCode() * 31;
        CharSequence charSequence = this.f364440b;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.f364441c;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        di5.a aVar = this.f364442d;
        return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ShowCommonErrorAction(title=" + ((Object) this.f364439a) + ", hint=" + ((Object) this.f364440b) + ", btnText=" + ((Object) this.f364441c) + ", btnCallBack=" + this.f364442d + ')';
    }

    public /* synthetic */ d2(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        this(charSequence, (i16 & 2) != 0 ? null : charSequence2, (i16 & 4) != 0 ? null : charSequence3, (i16 & 8) != 0 ? null : aVar);
    }
}
