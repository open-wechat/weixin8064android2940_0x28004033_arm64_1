package c64;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public class c extends g {

    /* renamed from: d, reason: collision with root package name */
    public final r44.e f19818d;

    public c(r44.e info) {
        o.g(info, "info");
        this.f19818d = info;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        g other = (g) obj;
        o.g(other, "other");
        if (!(other instanceof c)) {
            return false;
        }
        r44.e eVar = this.f19818d;
        String str = eVar.f341981a;
        r44.e eVar2 = ((c) other).f19818d;
        if (!o.b(str, eVar2.f341981a) || eVar.f341982b.size() != eVar2.f341982b.size()) {
            return false;
        }
        int size = eVar.f341982b.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (!o.b(((b64.f) eVar.f341982b.get(i16)).field_StatusID, ((b64.f) eVar2.f341982b.get(i16)).field_StatusID) || !d.a((b64.f) eVar.f341982b.get(i16), (b64.f) eVar2.f341982b.get(i16))) {
                return false;
            }
        }
        return true;
    }

    @Override // c64.g, pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g other = (g) obj;
        o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return 0;
    }

    @Override // pb3.d
    public String v() {
        return this.f19818d.f341981a;
    }
}
