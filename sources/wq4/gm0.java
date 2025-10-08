package wq4;

/* loaded from: classes3.dex */
public class gm0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400044d;

    /* renamed from: e */
    public String f400045e;

    /* renamed from: f */
    public int f400046f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gm0)) {
            return false;
        }
        gm0 gm0Var = (gm0) fVar;
        return oy0.f.a(this.f400044d, gm0Var.f400044d) && oy0.f.a(this.f400045e, gm0Var.f400045e) && oy0.f.a(Integer.valueOf(this.f400046f), Integer.valueOf(gm0Var.f400046f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400044d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400045e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f400046f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f400044d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f400045e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f400046f);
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
        gm0 gm0Var = (gm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gm0Var.f400044d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gm0Var.f400045e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        gm0Var.f400046f = aVar3.g(iIntValue);
        return 0;
    }
}
