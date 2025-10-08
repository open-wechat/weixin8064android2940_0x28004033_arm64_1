package fj;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f229612a;

    /* renamed from: b, reason: collision with root package name */
    public int f229613b;

    public a(com.tencent.mm.protobuf.g reportLink, int i16, int i17, kotlin.jvm.internal.i iVar) {
        reportLink = (i17 & 1) != 0 ? com.tencent.mm.protobuf.g.c("") : reportLink;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        o.g(reportLink, "reportLink");
        this.f229612a = reportLink;
        this.f229613b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f229612a, aVar.f229612a) && this.f229613b == aVar.f229613b;
    }

    public int hashCode() {
        return (this.f229612a.hashCode() * 31) + Integer.hashCode(this.f229613b);
    }

    public String toString() {
        return "ReportProcessData(reportLink=" + this.f229612a + ", notDisplayAdReason=" + this.f229613b + ')';
    }
}
