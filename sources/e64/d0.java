package e64;

/* loaded from: classes9.dex */
public class d0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219058d;

    /* renamed from: e, reason: collision with root package name */
    public String f219059e;

    /* renamed from: f, reason: collision with root package name */
    public String f219060f;

    /* renamed from: g, reason: collision with root package name */
    public String f219061g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(this.f219058d, d0Var.f219058d) && oy0.f.a(this.f219059e, d0Var.f219059e) && oy0.f.a(this.f219060f, d0Var.f219060f) && oy0.f.a(this.f219061g, d0Var.f219061g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219058d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219059e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219060f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f219061g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f219058d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f219059e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f219060f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f219061g;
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
        d0 d0Var = (d0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d0Var.f219058d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d0Var.f219059e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            d0Var.f219060f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        d0Var.f219061g = aVar3.k(iIntValue);
        return 0;
    }
}
