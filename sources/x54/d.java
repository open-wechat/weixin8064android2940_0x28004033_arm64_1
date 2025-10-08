package x54;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d extends pb3.a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final b64.f f420878d;

    public d(b64.f info) {
        o.g(info, "info");
        this.f420878d = info;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        d other = (d) obj;
        o.g(other, "other");
        return o.b(this.f420878d.field_StatusID, other.f420878d.field_StatusID);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d other = (d) obj;
        o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return 0;
    }

    @Override // pb3.d
    public String v() {
        String field_StatusID = this.f420878d.field_StatusID;
        o.f(field_StatusID, "field_StatusID");
        return field_StatusID;
    }
}
