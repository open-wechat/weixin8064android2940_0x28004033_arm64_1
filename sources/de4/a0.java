package de4;

/* loaded from: classes13.dex */
public class a0 extends com.tencent.mm.protobuf.f {

    /* renamed from: n */
    public static final a0 f210613n = new a0();

    /* renamed from: d */
    public String f210614d;

    /* renamed from: e */
    public String f210615e;

    /* renamed from: f */
    public String f210616f;

    /* renamed from: g */
    public k f210617g;

    /* renamed from: h */
    public boolean f210618h;

    /* renamed from: i */
    public String f210619i;

    /* renamed from: m */
    public final boolean[] f210620m = new boolean[7];

    public String b() {
        return this.f210620m[1] ? this.f210614d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(this.f210614d, a0Var.f210614d) && oy0.f.a(this.f210615e, a0Var.f210615e) && oy0.f.a(this.f210616f, a0Var.f210616f) && oy0.f.a(this.f210617g, a0Var.f210617g) && oy0.f.a(Boolean.valueOf(this.f210618h), Boolean.valueOf(a0Var.f210618h)) && oy0.f.a(this.f210619i, a0Var.f210619i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f210620m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f210614d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f210615e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f210616f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            k kVar = this.f210617g;
            if (kVar != null && zArr[4]) {
                aVar.e(4, kVar.f210703d);
            }
            if (zArr[5]) {
                aVar.a(5, this.f210618h);
            }
            String str4 = this.f210619i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f210614d;
            if (str5 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f210615e;
            if (str6 != null && zArr[2]) {
                iA += gl5.a.j(2, str6);
            }
            String str7 = this.f210616f;
            if (str7 != null && zArr[3]) {
                iA += gl5.a.j(3, str7);
            }
            k kVar2 = this.f210617g;
            if (kVar2 != null && zArr[4]) {
                iA += gl5.a.e(4, kVar2.f210703d);
            }
            if (zArr[5]) {
                iA += gl5.a.a(5, this.f210618h);
            }
            String str8 = this.f210619i;
            return (str8 == null || !zArr[6]) ? iA : iA + gl5.a.j(6, str8);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f210614d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f210615e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f210616f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                int iG = aVar3.g(iIntValue);
                this.f210617g = iG != 0 ? iG != 1 ? iG != 2 ? null : k.MP_UNKOWN : k.MP_FEMALE : k.MP_MALE;
                zArr[4] = true;
                return 0;
            case 5:
                this.f210618h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f210619i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a0) super.parseFrom(bArr);
    }
}
