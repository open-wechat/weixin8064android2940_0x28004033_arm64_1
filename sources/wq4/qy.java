package wq4;

/* loaded from: classes4.dex */
public class qy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408576d;

    /* renamed from: e, reason: collision with root package name */
    public int f408577e;

    /* renamed from: f, reason: collision with root package name */
    public String f408578f;

    /* renamed from: g, reason: collision with root package name */
    public String f408579g;

    /* renamed from: h, reason: collision with root package name */
    public String f408580h;

    /* renamed from: i, reason: collision with root package name */
    public String f408581i;

    /* renamed from: m, reason: collision with root package name */
    public String f408582m;

    /* renamed from: n, reason: collision with root package name */
    public String f408583n;

    /* renamed from: o, reason: collision with root package name */
    public String f408584o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qy)) {
            return false;
        }
        qy qyVar = (qy) fVar;
        return oy0.f.a(Integer.valueOf(this.f408576d), Integer.valueOf(qyVar.f408576d)) && oy0.f.a(Integer.valueOf(this.f408577e), Integer.valueOf(qyVar.f408577e)) && oy0.f.a(this.f408578f, qyVar.f408578f) && oy0.f.a(this.f408579g, qyVar.f408579g) && oy0.f.a(this.f408580h, qyVar.f408580h) && oy0.f.a(this.f408581i, qyVar.f408581i) && oy0.f.a(this.f408582m, qyVar.f408582m) && oy0.f.a(this.f408583n, qyVar.f408583n) && oy0.f.a(this.f408584o, qyVar.f408584o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408576d);
            aVar.e(2, this.f408577e);
            String str = this.f408578f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f408579g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f408580h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f408581i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f408582m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f408583n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f408584o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408576d) + 0 + gl5.a.e(2, this.f408577e);
            String str8 = this.f408578f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f408579g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f408580h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f408581i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f408582m;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            String str13 = this.f408583n;
            if (str13 != null) {
                iE += gl5.a.j(8, str13);
            }
            String str14 = this.f408584o;
            return str14 != null ? iE + gl5.a.j(9, str14) : iE;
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
        qy qyVar = (qy) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qyVar.f408576d = aVar3.g(iIntValue);
                return 0;
            case 2:
                qyVar.f408577e = aVar3.g(iIntValue);
                return 0;
            case 3:
                qyVar.f408578f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qyVar.f408579g = aVar3.k(iIntValue);
                return 0;
            case 5:
                qyVar.f408580h = aVar3.k(iIntValue);
                return 0;
            case 6:
                qyVar.f408581i = aVar3.k(iIntValue);
                return 0;
            case 7:
                qyVar.f408582m = aVar3.k(iIntValue);
                return 0;
            case 8:
                qyVar.f408583n = aVar3.k(iIntValue);
                return 0;
            case 9:
                qyVar.f408584o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
