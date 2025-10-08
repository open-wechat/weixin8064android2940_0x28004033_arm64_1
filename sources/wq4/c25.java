package wq4;

/* loaded from: classes7.dex */
public class c25 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396101d;

    /* renamed from: e, reason: collision with root package name */
    public String f396102e;

    /* renamed from: f, reason: collision with root package name */
    public String f396103f;

    /* renamed from: g, reason: collision with root package name */
    public int f396104g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c25)) {
            return false;
        }
        c25 c25Var = (c25) fVar;
        return oy0.f.a(this.f396101d, c25Var.f396101d) && oy0.f.a(this.f396102e, c25Var.f396102e) && oy0.f.a(this.f396103f, c25Var.f396103f) && oy0.f.a(Integer.valueOf(this.f396104g), Integer.valueOf(c25Var.f396104g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396101d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396102e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396103f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f396104g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396101d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f396102e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f396103f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f396104g);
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
        c25 c25Var = (c25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c25Var.f396101d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            c25Var.f396102e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c25Var.f396103f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        c25Var.f396104g = aVar3.g(iIntValue);
        return 0;
    }
}
