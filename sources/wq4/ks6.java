package wq4;

/* loaded from: classes2.dex */
public class ks6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403423d;

    /* renamed from: e, reason: collision with root package name */
    public String f403424e;

    /* renamed from: f, reason: collision with root package name */
    public String f403425f;

    /* renamed from: g, reason: collision with root package name */
    public String f403426g;

    /* renamed from: h, reason: collision with root package name */
    public String f403427h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ks6)) {
            return false;
        }
        ks6 ks6Var = (ks6) fVar;
        return oy0.f.a(this.f403423d, ks6Var.f403423d) && oy0.f.a(this.f403424e, ks6Var.f403424e) && oy0.f.a(this.f403425f, ks6Var.f403425f) && oy0.f.a(this.f403426g, ks6Var.f403426g) && oy0.f.a(this.f403427h, ks6Var.f403427h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403423d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403424e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403425f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403426g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f403427h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f403423d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f403424e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f403425f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f403426g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f403427h;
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
        ks6 ks6Var = (ks6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ks6Var.f403423d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ks6Var.f403424e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ks6Var.f403425f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ks6Var.f403426g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ks6Var.f403427h = aVar3.k(iIntValue);
        return 0;
    }
}
