package wq4;

/* loaded from: classes10.dex */
public class qc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408180d;

    /* renamed from: e, reason: collision with root package name */
    public String f408181e;

    /* renamed from: f, reason: collision with root package name */
    public String f408182f;

    /* renamed from: g, reason: collision with root package name */
    public String f408183g;

    /* renamed from: h, reason: collision with root package name */
    public String f408184h;

    /* renamed from: i, reason: collision with root package name */
    public String f408185i;

    /* renamed from: m, reason: collision with root package name */
    public String f408186m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f408187n;

    /* renamed from: o, reason: collision with root package name */
    public String f408188o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qc)) {
            return false;
        }
        qc qcVar = (qc) fVar;
        return oy0.f.a(this.f408180d, qcVar.f408180d) && oy0.f.a(this.f408181e, qcVar.f408181e) && oy0.f.a(this.f408182f, qcVar.f408182f) && oy0.f.a(this.f408183g, qcVar.f408183g) && oy0.f.a(this.f408184h, qcVar.f408184h) && oy0.f.a(this.f408185i, qcVar.f408185i) && oy0.f.a(this.f408186m, qcVar.f408186m) && oy0.f.a(Boolean.valueOf(this.f408187n), Boolean.valueOf(qcVar.f408187n)) && oy0.f.a(this.f408188o, qcVar.f408188o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408180d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408181e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f408182f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f408183g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f408184h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f408185i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f408186m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.a(9, this.f408187n);
            String str8 = this.f408188o;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f408180d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f408181e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f408182f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f408183g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f408184h;
            if (str13 != null) {
                iJ += gl5.a.j(5, str13);
            }
            String str14 = this.f408185i;
            if (str14 != null) {
                iJ += gl5.a.j(6, str14);
            }
            String str15 = this.f408186m;
            if (str15 != null) {
                iJ += gl5.a.j(8, str15);
            }
            int iA = iJ + gl5.a.a(9, this.f408187n);
            String str16 = this.f408188o;
            return str16 != null ? iA + gl5.a.j(10, str16) : iA;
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
        qc qcVar = (qc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qcVar.f408180d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qcVar.f408181e = aVar3.k(iIntValue);
                return 0;
            case 3:
                qcVar.f408182f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qcVar.f408183g = aVar3.k(iIntValue);
                return 0;
            case 5:
                qcVar.f408184h = aVar3.k(iIntValue);
                return 0;
            case 6:
                qcVar.f408185i = aVar3.k(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                qcVar.f408186m = aVar3.k(iIntValue);
                return 0;
            case 9:
                qcVar.f408187n = aVar3.c(iIntValue);
                return 0;
            case 10:
                qcVar.f408188o = aVar3.k(iIntValue);
                return 0;
        }
    }
}
