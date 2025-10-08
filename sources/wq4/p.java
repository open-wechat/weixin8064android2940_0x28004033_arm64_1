package wq4;

/* loaded from: classes8.dex */
public class p extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406922d;

    /* renamed from: e */
    public String f406923e;

    /* renamed from: f */
    public long f406924f;

    /* renamed from: g */
    public String f406925g;

    /* renamed from: h */
    public int f406926h;

    /* renamed from: i */
    public int f406927i;

    /* renamed from: m */
    public String f406928m;

    /* renamed from: n */
    public String f406929n;

    /* renamed from: o */
    public String f406930o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.f406922d, pVar.f406922d) && oy0.f.a(this.f406923e, pVar.f406923e) && oy0.f.a(Long.valueOf(this.f406924f), Long.valueOf(pVar.f406924f)) && oy0.f.a(this.f406925g, pVar.f406925g) && oy0.f.a(Integer.valueOf(this.f406926h), Integer.valueOf(pVar.f406926h)) && oy0.f.a(Integer.valueOf(this.f406927i), Integer.valueOf(pVar.f406927i)) && oy0.f.a(this.f406928m, pVar.f406928m) && oy0.f.a(this.f406929n, pVar.f406929n) && oy0.f.a(this.f406930o, pVar.f406930o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406922d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406923e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f406924f);
            String str3 = this.f406925g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(10, this.f406926h);
            aVar.e(11, this.f406927i);
            String str4 = this.f406928m;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f406929n;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f406930o;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f406922d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f406923e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iH = iJ + gl5.a.h(3, this.f406924f);
            String str9 = this.f406925g;
            if (str9 != null) {
                iH += gl5.a.j(5, str9);
            }
            int iE = iH + gl5.a.e(10, this.f406926h) + gl5.a.e(11, this.f406927i);
            String str10 = this.f406928m;
            if (str10 != null) {
                iE += gl5.a.j(12, str10);
            }
            String str11 = this.f406929n;
            if (str11 != null) {
                iE += gl5.a.j(13, str11);
            }
            String str12 = this.f406930o;
            return str12 != null ? iE + gl5.a.j(14, str12) : iE;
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
        p pVar = (p) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pVar.f406922d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pVar.f406923e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pVar.f406924f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            pVar.f406925g = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 10:
                pVar.f406926h = aVar3.g(iIntValue);
                return 0;
            case 11:
                pVar.f406927i = aVar3.g(iIntValue);
                return 0;
            case 12:
                pVar.f406928m = aVar3.k(iIntValue);
                return 0;
            case 13:
                pVar.f406929n = aVar3.k(iIntValue);
                return 0;
            case 14:
                pVar.f406930o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
