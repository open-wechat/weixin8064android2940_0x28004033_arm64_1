package qe0;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w0 extends a {

    /* renamed from: b, reason: collision with root package name */
    public final l f335974b;

    /* renamed from: c, reason: collision with root package name */
    public final z0 f335975c;

    /* renamed from: d, reason: collision with root package name */
    public final gf0.k f335976d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f335977e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(l type, z0 mosaicType, gf0.k kVar, ArrayList arrayList, int i16, kotlin.jvm.internal.i iVar) {
        super(type);
        kVar = (i16 & 4) != 0 ? null : kVar;
        arrayList = (i16 & 8) != 0 ? null : arrayList;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(mosaicType, "mosaicType");
        this.f335974b = type;
        this.f335975c = mosaicType;
        this.f335976d = kVar;
        this.f335977e = arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f335974b == w0Var.f335974b && this.f335975c == w0Var.f335975c && kotlin.jvm.internal.o.b(this.f335976d, w0Var.f335976d) && kotlin.jvm.internal.o.b(this.f335977e, w0Var.f335977e);
    }

    public int hashCode() {
        int iHashCode = ((this.f335974b.hashCode() * 31) + this.f335975c.hashCode()) * 31;
        gf0.k kVar = this.f335976d;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        ArrayList arrayList = this.f335977e;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "MosaicEditData(type=" + this.f335974b + ", mosaicType=" + this.f335975c + ", item=" + this.f335976d + ", itemList=" + this.f335977e + ')';
    }
}
