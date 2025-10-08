package gy;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f256998a;

    /* renamed from: b, reason: collision with root package name */
    public final String f256999b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f257000c;

    /* renamed from: d, reason: collision with root package name */
    public final int f257001d;

    public c(int i16, String str, boolean z16, int i17) {
        this.f256998a = i16;
        this.f256999b = str;
        this.f257000c = z16;
        this.f257001d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f256998a == cVar.f256998a && o.b(this.f256999b, cVar.f256999b) && this.f257000c == cVar.f257000c && this.f257001d == cVar.f257001d;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f256998a) * 31;
        String str = this.f256999b;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f257000c)) * 31) + Integer.hashCode(this.f257001d);
    }

    public String toString() {
        return "EcsOrderAndCardEntranceInfo(showType=" + this.f256998a + ", iconUrl=" + this.f256999b + ", needPreload=" + this.f257000c + ", titleType=" + this.f257001d + ')';
    }
}
