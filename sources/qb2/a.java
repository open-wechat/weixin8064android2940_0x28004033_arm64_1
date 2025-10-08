package qb2;

import java.util.Arrays;
import wq4.mr1;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f334140a;

    /* renamed from: b, reason: collision with root package name */
    public final int f334141b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f334142c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f334143d;

    /* renamed from: e, reason: collision with root package name */
    public final mr1 f334144e;

    public a(int i16, int i17, boolean z16, byte[] bArr, mr1 mr1Var) {
        this.f334140a = i16;
        this.f334141b = i17;
        this.f334142c = z16;
        this.f334143d = bArr;
        this.f334144e = mr1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f334140a == aVar.f334140a && this.f334141b == aVar.f334141b && this.f334142c == aVar.f334142c && kotlin.jvm.internal.o.b(this.f334143d, aVar.f334143d) && kotlin.jvm.internal.o.b(this.f334144e, aVar.f334144e);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f334140a) * 31) + Integer.hashCode(this.f334141b)) * 31) + Boolean.hashCode(this.f334142c)) * 31;
        byte[] bArr = this.f334143d;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        mr1 mr1Var = this.f334144e;
        return iHashCode2 + (mr1Var != null ? mr1Var.hashCode() : 0);
    }

    public String toString() {
        return "ApplyLinkRequestParams(micType=" + this.f334140a + ", seatPos=" + this.f334141b + ", canAutoLink=" + this.f334142c + ", buffer=" + Arrays.toString(this.f334143d) + ", lbsLocation=" + this.f334144e + ')';
    }
}
