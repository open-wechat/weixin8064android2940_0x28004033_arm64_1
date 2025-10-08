package wq4;

/* loaded from: classes10.dex */
public class xa6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public double f414173d;

    /* renamed from: e, reason: collision with root package name */
    public double f414174e;

    /* renamed from: f, reason: collision with root package name */
    public String f414175f;

    /* renamed from: g, reason: collision with root package name */
    public String f414176g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xa6)) {
            return false;
        }
        xa6 xa6Var = (xa6) fVar;
        return oy0.f.a(Double.valueOf(this.f414173d), Double.valueOf(xa6Var.f414173d)) && oy0.f.a(Double.valueOf(this.f414174e), Double.valueOf(xa6Var.f414174e)) && oy0.f.a(this.f414175f, xa6Var.f414175f) && oy0.f.a(this.f414176g, xa6Var.f414176g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(1, this.f414173d);
            aVar.c(2, this.f414174e);
            String str = this.f414175f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414176g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iC = gl5.a.c(1, this.f414173d) + 0 + gl5.a.c(2, this.f414174e);
            String str3 = this.f414175f;
            if (str3 != null) {
                iC += gl5.a.j(3, str3);
            }
            String str4 = this.f414176g;
            return str4 != null ? iC + gl5.a.j(4, str4) : iC;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        xa6 xa6Var = (xa6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xa6Var.f414173d = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xa6Var.f414174e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xa6Var.f414175f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        xa6Var.f414176g = aVar3.k(iIntValue);
        return 0;
    }
}
