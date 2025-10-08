package ux1;

import java.util.List;

/* loaded from: classes5.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f376703a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f376704b;

    /* renamed from: c, reason: collision with root package name */
    public final int f376705c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f376706d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f376707e;

    public c0(List list, com.tencent.mm.protobuf.g gVar, int i16, boolean z16, boolean z17) {
        this.f376703a = list;
        this.f376704b = gVar;
        this.f376705c = i16;
        this.f376706d = z16;
        this.f376707e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.o.b(this.f376703a, c0Var.f376703a) && kotlin.jvm.internal.o.b(this.f376704b, c0Var.f376704b) && this.f376705c == c0Var.f376705c && this.f376706d == c0Var.f376706d && this.f376707e == c0Var.f376707e;
    }

    public int hashCode() {
        List list = this.f376703a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        com.tencent.mm.protobuf.g gVar = this.f376704b;
        return ((((((iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31) + Integer.hashCode(this.f376705c)) * 31) + Boolean.hashCode(this.f376706d)) * 31) + Boolean.hashCode(this.f376707e);
    }

    public String toString() {
        return "ArgsOnFetchDone(incrementList=" + this.f376703a + ", lastBuffer=" + this.f376704b + ", pullType=" + this.f376705c + ", hasMore=" + this.f376706d + ", isNeedClear=" + this.f376707e + ')';
    }
}
