package e64;

/* loaded from: classes9.dex */
public class e0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f219070d;

    /* renamed from: e */
    public String f219071e;

    /* renamed from: f */
    public String f219072f;

    /* renamed from: g */
    public String f219073g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) fVar;
        return oy0.f.a(this.f219070d, e0Var.f219070d) && oy0.f.a(this.f219071e, e0Var.f219071e) && oy0.f.a(this.f219072f, e0Var.f219072f) && oy0.f.a(this.f219073g, e0Var.f219073g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219070d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219071e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219072f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f219073g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f219070d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f219071e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f219072f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f219073g;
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
        e0 e0Var = (e0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e0Var.f219070d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e0Var.f219071e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            e0Var.f219072f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        e0Var.f219073g = aVar3.k(iIntValue);
        return 0;
    }
}
