package wq4;

/* loaded from: classes3.dex */
public class ps extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f407592d;

    /* renamed from: e */
    public String f407593e;

    /* renamed from: f */
    public int f407594f;

    /* renamed from: g */
    public String f407595g;

    /* renamed from: h */
    public int f407596h;

    /* renamed from: i */
    public int f407597i;

    /* renamed from: m */
    public int f407598m;

    /* renamed from: n */
    public String f407599n;

    /* renamed from: o */
    public int f407600o;

    /* renamed from: p */
    public String f407601p;

    /* renamed from: q */
    public int f407602q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ps)) {
            return false;
        }
        ps psVar = (ps) fVar;
        return oy0.f.a(Integer.valueOf(this.f407592d), Integer.valueOf(psVar.f407592d)) && oy0.f.a(this.f407593e, psVar.f407593e) && oy0.f.a(Integer.valueOf(this.f407594f), Integer.valueOf(psVar.f407594f)) && oy0.f.a(this.f407595g, psVar.f407595g) && oy0.f.a(Integer.valueOf(this.f407596h), Integer.valueOf(psVar.f407596h)) && oy0.f.a(Integer.valueOf(this.f407597i), Integer.valueOf(psVar.f407597i)) && oy0.f.a(Integer.valueOf(this.f407598m), Integer.valueOf(psVar.f407598m)) && oy0.f.a(this.f407599n, psVar.f407599n) && oy0.f.a(Integer.valueOf(this.f407600o), Integer.valueOf(psVar.f407600o)) && oy0.f.a(this.f407601p, psVar.f407601p) && oy0.f.a(Integer.valueOf(this.f407602q), Integer.valueOf(psVar.f407602q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407592d);
            String str = this.f407593e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407594f);
            String str2 = this.f407595g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f407596h);
            aVar.e(6, this.f407597i);
            aVar.e(7, this.f407598m);
            String str3 = this.f407599n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(10, this.f407600o);
            String str4 = this.f407601p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            aVar.e(12, this.f407602q);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407592d) + 0;
            String str5 = this.f407593e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            int iE2 = iE + gl5.a.e(3, this.f407594f);
            String str6 = this.f407595g;
            if (str6 != null) {
                iE2 += gl5.a.j(4, str6);
            }
            int iE3 = iE2 + gl5.a.e(5, this.f407596h) + gl5.a.e(6, this.f407597i) + gl5.a.e(7, this.f407598m);
            String str7 = this.f407599n;
            if (str7 != null) {
                iE3 += gl5.a.j(8, str7);
            }
            int iE4 = iE3 + gl5.a.e(10, this.f407600o);
            String str8 = this.f407601p;
            if (str8 != null) {
                iE4 += gl5.a.j(11, str8);
            }
            return iE4 + gl5.a.e(12, this.f407602q);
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
        ps psVar = (ps) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                psVar.f407592d = aVar3.g(iIntValue);
                return 0;
            case 2:
                psVar.f407593e = aVar3.k(iIntValue);
                return 0;
            case 3:
                psVar.f407594f = aVar3.g(iIntValue);
                return 0;
            case 4:
                psVar.f407595g = aVar3.k(iIntValue);
                return 0;
            case 5:
                psVar.f407596h = aVar3.g(iIntValue);
                return 0;
            case 6:
                psVar.f407597i = aVar3.g(iIntValue);
                return 0;
            case 7:
                psVar.f407598m = aVar3.g(iIntValue);
                return 0;
            case 8:
                psVar.f407599n = aVar3.k(iIntValue);
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                psVar.f407600o = aVar3.g(iIntValue);
                return 0;
            case 11:
                psVar.f407601p = aVar3.k(iIntValue);
                return 0;
            case 12:
                psVar.f407602q = aVar3.g(iIntValue);
                return 0;
        }
    }
}
