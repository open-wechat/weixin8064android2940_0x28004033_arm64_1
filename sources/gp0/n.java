package gp0;

import com.tencent.maas.base.MJID;
import kotlin.jvm.internal.o;
import oq0.p;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f255126a;

    /* renamed from: b, reason: collision with root package name */
    public final p f255127b;

    /* renamed from: c, reason: collision with root package name */
    public final int f255128c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f255129d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f255130e;

    public n(MJID segmentID, p pVar, int i16, boolean z16, boolean z17) {
        o.g(segmentID, "segmentID");
        this.f255126a = segmentID;
        this.f255127b = pVar;
        this.f255128c = i16;
        this.f255129d = z16;
        this.f255130e = z17;
    }

    public static n a(n nVar, MJID segmentID, p pVar, int i16, boolean z16, boolean z17, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            segmentID = nVar.f255126a;
        }
        if ((i17 & 2) != 0) {
            pVar = nVar.f255127b;
        }
        p pVar2 = pVar;
        if ((i17 & 4) != 0) {
            i16 = nVar.f255128c;
        }
        int i18 = i16;
        if ((i17 & 8) != 0) {
            z16 = nVar.f255129d;
        }
        boolean z18 = z16;
        if ((i17 & 16) != 0) {
            z17 = nVar.f255130e;
        }
        nVar.getClass();
        o.g(segmentID, "segmentID");
        return new n(segmentID, pVar2, i18, z18, z17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return o.b(this.f255126a, nVar.f255126a) && o.b(this.f255127b, nVar.f255127b) && this.f255128c == nVar.f255128c && this.f255129d == nVar.f255129d && this.f255130e == nVar.f255130e;
    }

    public int hashCode() {
        int iHashCode = this.f255126a.hashCode() * 31;
        p pVar = this.f255127b;
        return ((((((iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31) + Integer.hashCode(this.f255128c)) * 31) + Boolean.hashCode(this.f255129d)) * 31) + Boolean.hashCode(this.f255130e);
    }

    public String toString() {
        return "SegmentData(segmentID=" + this.f255126a + ", img=" + this.f255127b + ", order=" + this.f255128c + ", selected=" + this.f255129d + ", hasContentDesc=" + this.f255130e + ')';
    }

    public /* synthetic */ n(MJID mjid, p pVar, int i16, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        this(mjid, pVar, (i17 & 4) != 0 ? 0 : i16, (i17 & 8) != 0 ? false : z16, (i17 & 16) != 0 ? false : z17);
    }
}
