package com.tencent.mm.storage;

/* loaded from: classes12.dex */
public final class a9 {

    /* renamed from: a, reason: collision with root package name */
    public final long f183234a;

    /* renamed from: b, reason: collision with root package name */
    public final int f183235b;

    /* renamed from: c, reason: collision with root package name */
    public final int f183236c;

    /* renamed from: d, reason: collision with root package name */
    public final String f183237d;

    /* renamed from: e, reason: collision with root package name */
    public final String f183238e;

    /* renamed from: f, reason: collision with root package name */
    public final String f183239f;

    public a9(long j16, int i16, int i17, String str, String str2, String str3) {
        this.f183234a = j16;
        this.f183235b = i16;
        this.f183236c = i17;
        this.f183237d = str;
        this.f183238e = str2;
        this.f183239f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9)) {
            return false;
        }
        a9 a9Var = (a9) obj;
        return this.f183234a == a9Var.f183234a && this.f183235b == a9Var.f183235b && this.f183236c == a9Var.f183236c && kotlin.jvm.internal.o.b(this.f183237d, a9Var.f183237d) && kotlin.jvm.internal.o.b(this.f183238e, a9Var.f183238e) && kotlin.jvm.internal.o.b(this.f183239f, a9Var.f183239f);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f183234a) * 31) + Integer.hashCode(this.f183235b)) * 31) + Integer.hashCode(this.f183236c)) * 31;
        String str = this.f183237d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f183238e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f183239f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RecMsgReportInfo(mid=" + this.f183234a + ", idx=" + this.f183235b + ", style=" + this.f183236c + ", recInfo=" + this.f183237d + ", extData=" + this.f183238e + ", bizUsername=" + this.f183239f + ')';
    }
}
