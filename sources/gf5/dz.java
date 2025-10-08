package gf5;

/* loaded from: classes4.dex */
public class dz extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f239444d;

    /* renamed from: e */
    public String f239445e;

    /* renamed from: f */
    public String f239446f;

    /* renamed from: g */
    public String f239447g;

    /* renamed from: h */
    public String f239448h;

    /* renamed from: i */
    public final boolean[] f239449i = new boolean[6];

    static {
        new dz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public dz parseFrom(byte[] bArr) {
        return (dz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dz)) {
            return false;
        }
        dz dzVar = (dz) fVar;
        return oy0.f.a(this.f239444d, dzVar.f239444d) && oy0.f.a(this.f239445e, dzVar.f239445e) && oy0.f.a(this.f239446f, dzVar.f239446f) && oy0.f.a(this.f239447g, dzVar.f239447g) && oy0.f.a(this.f239448h, dzVar.f239448h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239449i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239444d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239445e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239446f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239447g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239448h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f239444d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f239445e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f239446f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f239447g;
            if (str9 != null && zArr[4]) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f239448h;
            return (str10 == null || !zArr[5]) ? iJ : iJ + gl5.a.j(5, str10);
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
        if (iIntValue == 1) {
            this.f239444d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239445e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239446f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239447g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239448h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
