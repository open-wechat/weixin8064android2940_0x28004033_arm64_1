package wq4;

/* loaded from: classes13.dex */
public class eq extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f398379d;

    /* renamed from: e */
    public int f398380e;

    /* renamed from: f */
    public String f398381f;

    /* renamed from: g */
    public String f398382g;

    /* renamed from: h */
    public String f398383h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eq)) {
            return false;
        }
        eq eqVar = (eq) fVar;
        return oy0.f.a(this.f398379d, eqVar.f398379d) && oy0.f.a(Integer.valueOf(this.f398380e), Integer.valueOf(eqVar.f398380e)) && oy0.f.a(this.f398381f, eqVar.f398381f) && oy0.f.a(this.f398382g, eqVar.f398382g) && oy0.f.a(this.f398383h, eqVar.f398383h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398379d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398380e);
            String str2 = this.f398381f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f398382g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f398383h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398379d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f398380e);
            String str6 = this.f398381f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f398382g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f398383h;
            return str8 != null ? iJ + gl5.a.j(5, str8) : iJ;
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
        eq eqVar = (eq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eqVar.f398379d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eqVar.f398380e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eqVar.f398381f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eqVar.f398382g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        eqVar.f398383h = aVar3.k(iIntValue);
        return 0;
    }
}
