package hg3;

import java.util.Arrays;
import java.util.List;
import wq4.ts0;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final List f261476a;

    /* renamed from: b, reason: collision with root package name */
    public final int f261477b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f261478c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f261479d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f261480e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f261481f;

    /* renamed from: g, reason: collision with root package name */
    public final ts0 f261482g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f261483h;

    public i(List list, int i16, Boolean bool, Integer num, com.tencent.mm.protobuf.g gVar, byte[] bArr, ts0 ts0Var, boolean z16) {
        this.f261476a = list;
        this.f261477b = i16;
        this.f261478c = bool;
        this.f261479d = num;
        this.f261480e = gVar;
        this.f261481f = bArr;
        this.f261482g = ts0Var;
        this.f261483h = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f261476a, iVar.f261476a) && this.f261477b == iVar.f261477b && kotlin.jvm.internal.o.b(this.f261478c, iVar.f261478c) && kotlin.jvm.internal.o.b(this.f261479d, iVar.f261479d) && kotlin.jvm.internal.o.b(this.f261480e, iVar.f261480e) && kotlin.jvm.internal.o.b(this.f261481f, iVar.f261481f) && kotlin.jvm.internal.o.b(this.f261482g, iVar.f261482g) && this.f261483h == iVar.f261483h;
    }

    public int hashCode() {
        List list = this.f261476a;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.f261477b)) * 31;
        Boolean bool = this.f261478c;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.f261479d;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        com.tencent.mm.protobuf.g gVar = this.f261480e;
        int iHashCode4 = (iHashCode3 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        byte[] bArr = this.f261481f;
        int iHashCode5 = (iHashCode4 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        ts0 ts0Var = this.f261482g;
        return ((iHashCode5 + (ts0Var != null ? ts0Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.f261483h);
    }

    public String toString() {
        return "TingData(audioList=" + this.f261476a + ", audioTotalCount=" + this.f261477b + ", hasMore=" + this.f261478c + ", categoryType=" + this.f261479d + ", audioOffset=" + this.f261480e + ", audioCategoryByteArray=" + Arrays.toString(this.f261481f) + ", albumListInfo=" + this.f261482g + ", isFirstPageData=" + this.f261483h + ')';
    }
}
