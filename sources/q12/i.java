package q12;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f332223a;

    /* renamed from: b, reason: collision with root package name */
    public String f332224b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f332225c;

    public i(int i16, String str, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        str = (i17 & 2) != 0 ? null : str;
        z16 = (i17 & 4) != 0 ? false : z16;
        this.f332223a = i16;
        this.f332224b = str;
        this.f332225c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f332223a == iVar.f332223a && o.b(this.f332224b, iVar.f332224b) && this.f332225c == iVar.f332225c;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f332223a) * 31;
        String str = this.f332224b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f332225c);
    }

    public String toString() {
        return "FinderUserLogOutInfo(logOutFlag=" + this.f332223a + ", logOutUrl=" + this.f332224b + ", hasLogOut=" + this.f332225c + ')';
    }
}
