package wq4;

/* loaded from: classes4.dex */
public class fx3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f399471d;

    /* renamed from: e */
    public String f399472e;

    /* renamed from: f */
    public String f399473f;

    /* renamed from: g */
    public String f399474g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fx3)) {
            return false;
        }
        fx3 fx3Var = (fx3) fVar;
        return oy0.f.a(this.f399471d, fx3Var.f399471d) && oy0.f.a(this.f399472e, fx3Var.f399472e) && oy0.f.a(this.f399473f, fx3Var.f399473f) && oy0.f.a(this.f399474g, fx3Var.f399474g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399471d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399472e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399473f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f399474g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f399471d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f399472e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f399473f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f399474g;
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
        fx3 fx3Var = (fx3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fx3Var.f399471d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fx3Var.f399472e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fx3Var.f399473f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        fx3Var.f399474g = aVar3.k(iIntValue);
        return 0;
    }
}
