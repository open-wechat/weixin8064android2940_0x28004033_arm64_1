package kd2;

import wq4.cv0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f288475a;

    /* renamed from: b, reason: collision with root package name */
    public final String f288476b;

    /* renamed from: c, reason: collision with root package name */
    public final cv0 f288477c;

    public h(int i16, String str, cv0 cv0Var) {
        this.f288475a = i16;
        this.f288476b = str;
        this.f288477c = cv0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f288475a == hVar.f288475a && kotlin.jvm.internal.o.b(this.f288476b, hVar.f288476b) && kotlin.jvm.internal.o.b(this.f288477c, hVar.f288477c);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f288475a) * 31;
        String str = this.f288476b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        cv0 cv0Var = this.f288477c;
        return iHashCode2 + (cv0Var != null ? cv0Var.hashCode() : 0);
    }

    public String toString() {
        return "LivePrepareInfo(errCode=" + this.f288475a + ", errMsg=" + this.f288476b + ", resp=" + this.f288477c + ')';
    }
}
