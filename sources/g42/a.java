package g42;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import dz0.d2;
import dz0.pa;

/* loaded from: classes2.dex */
public final class a extends h42.a {

    /* renamed from: d */
    public final int f236004d;

    /* renamed from: e */
    public final long f236005e;

    /* renamed from: f */
    public final FinderItem f236006f;

    /* renamed from: g */
    public c f236007g;

    public a(int i16, long j16) {
        this.f236004d = i16;
        this.f236005e = j16;
        this.f236006f = ((d2) ((pa) n0.c(pa.class))).ya(j16);
    }

    public final c b() {
        return this.f236007g;
    }

    public final long c() {
        return this.f236005e;
    }

    public final int d() {
        return this.f236004d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f236004d == aVar.f236004d && this.f236005e == aVar.f236005e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f236004d) * 31) + Long.hashCode(this.f236005e);
    }

    public String toString() {
        return "ActionEvent(type=" + this.f236004d + ", feedId=" + this.f236005e + ')';
    }
}
