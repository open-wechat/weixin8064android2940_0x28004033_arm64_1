package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.plugin.sight.base.ABAPrams;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f165466a;

    /* renamed from: b, reason: collision with root package name */
    public final int f165467b;

    /* renamed from: c, reason: collision with root package name */
    public final int f165468c;

    /* renamed from: d, reason: collision with root package name */
    public final int f165469d;

    /* renamed from: e, reason: collision with root package name */
    public final ABAPrams f165470e;

    public a(int i16, int i17, int i18, int i19, ABAPrams aBAPrams) {
        this.f165466a = i16;
        this.f165467b = i17;
        this.f165468c = i18;
        this.f165469d = i19;
        this.f165470e = aBAPrams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f165466a == aVar.f165466a && this.f165467b == aVar.f165467b && this.f165468c == aVar.f165468c && this.f165469d == aVar.f165469d && kotlin.jvm.internal.o.b(this.f165470e, aVar.f165470e);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f165466a) * 31) + Integer.hashCode(this.f165467b)) * 31) + Integer.hashCode(this.f165468c)) * 31) + Integer.hashCode(this.f165469d)) * 31;
        ABAPrams aBAPrams = this.f165470e;
        return iHashCode + (aBAPrams == null ? 0 : aBAPrams.hashCode());
    }

    public String toString() {
        return "ABAResult(errCode=" + this.f165466a + ", width=" + this.f165467b + ", height=" + this.f165468c + ", bitrate=" + this.f165469d + ", abaParams=" + this.f165470e + ')';
    }
}
