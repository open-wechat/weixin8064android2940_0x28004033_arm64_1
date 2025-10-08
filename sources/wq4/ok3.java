package wq4;

/* loaded from: classes4.dex */
public class ok3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406613d;

    /* renamed from: e */
    public String f406614e;

    /* renamed from: f */
    public String f406615f;

    /* renamed from: g */
    public String f406616g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ok3)) {
            return false;
        }
        ok3 ok3Var = (ok3) fVar;
        return oy0.f.a(this.f406613d, ok3Var.f406613d) && oy0.f.a(this.f406614e, ok3Var.f406614e) && oy0.f.a(this.f406615f, ok3Var.f406615f) && oy0.f.a(this.f406616g, ok3Var.f406616g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406613d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406614e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f406615f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f406616g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f406613d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f406614e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f406615f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f406616g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        ok3 ok3Var = (ok3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ok3Var.f406613d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ok3Var.f406614e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ok3Var.f406615f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ok3Var.f406616g = aVar3.k(iIntValue);
        return 0;
    }
}
