package wq4;

/* loaded from: classes10.dex */
public class kl4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403225d;

    /* renamed from: e, reason: collision with root package name */
    public String f403226e;

    /* renamed from: f, reason: collision with root package name */
    public String f403227f;

    /* renamed from: g, reason: collision with root package name */
    public String f403228g;

    /* renamed from: h, reason: collision with root package name */
    public String f403229h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kl4)) {
            return false;
        }
        kl4 kl4Var = (kl4) fVar;
        return oy0.f.a(this.f403225d, kl4Var.f403225d) && oy0.f.a(this.f403226e, kl4Var.f403226e) && oy0.f.a(this.f403227f, kl4Var.f403227f) && oy0.f.a(this.f403228g, kl4Var.f403228g) && oy0.f.a(this.f403229h, kl4Var.f403229h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403225d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403226e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403227f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403228g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f403229h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f403225d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f403226e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f403227f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f403228g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f403229h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        kl4 kl4Var = (kl4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kl4Var.f403225d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kl4Var.f403226e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kl4Var.f403227f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            kl4Var.f403228g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        kl4Var.f403229h = aVar3.k(iIntValue);
        return 0;
    }
}
