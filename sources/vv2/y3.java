package vv2;

/* loaded from: classes2.dex */
public class y3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386921d;

    /* renamed from: e, reason: collision with root package name */
    public String f386922e;

    /* renamed from: f, reason: collision with root package name */
    public String f386923f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f386924g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) fVar;
        return oy0.f.a(Integer.valueOf(this.f386921d), Integer.valueOf(y3Var.f386921d)) && oy0.f.a(this.f386922e, y3Var.f386922e) && oy0.f.a(this.f386923f, y3Var.f386923f) && oy0.f.a(Boolean.valueOf(this.f386924g), Boolean.valueOf(y3Var.f386924g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386921d);
            String str = this.f386922e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386923f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f386924g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386921d) + 0;
            String str3 = this.f386922e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f386923f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.a(4, this.f386924g);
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
        y3 y3Var = (y3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y3Var.f386921d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            y3Var.f386922e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y3Var.f386923f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        y3Var.f386924g = aVar3.c(iIntValue);
        return 0;
    }
}
