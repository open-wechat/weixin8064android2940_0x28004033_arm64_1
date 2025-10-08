package wt2;

/* loaded from: classes9.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f417170d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f417171e;

    /* renamed from: f, reason: collision with root package name */
    public String f417172f;

    /* renamed from: g, reason: collision with root package name */
    public long f417173g;

    /* renamed from: h, reason: collision with root package name */
    public String f417174h;

    /* renamed from: i, reason: collision with root package name */
    public String f417175i;

    /* renamed from: m, reason: collision with root package name */
    public String f417176m;

    /* renamed from: n, reason: collision with root package name */
    public String f417177n;

    /* renamed from: o, reason: collision with root package name */
    public String f417178o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Long.valueOf(this.f417170d), Long.valueOf(cVar.f417170d)) && oy0.f.a(Boolean.valueOf(this.f417171e), Boolean.valueOf(cVar.f417171e)) && oy0.f.a(this.f417172f, cVar.f417172f) && oy0.f.a(Long.valueOf(this.f417173g), Long.valueOf(cVar.f417173g)) && oy0.f.a(this.f417174h, cVar.f417174h) && oy0.f.a(this.f417175i, cVar.f417175i) && oy0.f.a(this.f417176m, cVar.f417176m) && oy0.f.a(this.f417177n, cVar.f417177n) && oy0.f.a(this.f417178o, cVar.f417178o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f417170d);
            aVar.a(2, this.f417171e);
            String str = this.f417172f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f417173g);
            String str2 = this.f417174h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f417175i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f417176m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f417177n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f417178o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f417170d) + 0 + gl5.a.a(2, this.f417171e);
            String str7 = this.f417172f;
            if (str7 != null) {
                iH += gl5.a.j(3, str7);
            }
            int iH2 = iH + gl5.a.h(4, this.f417173g);
            String str8 = this.f417174h;
            if (str8 != null) {
                iH2 += gl5.a.j(5, str8);
            }
            String str9 = this.f417175i;
            if (str9 != null) {
                iH2 += gl5.a.j(6, str9);
            }
            String str10 = this.f417176m;
            if (str10 != null) {
                iH2 += gl5.a.j(7, str10);
            }
            String str11 = this.f417177n;
            if (str11 != null) {
                iH2 += gl5.a.j(8, str11);
            }
            String str12 = this.f417178o;
            return str12 != null ? iH2 + gl5.a.j(9, str12) : iH2;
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f417170d = aVar3.i(iIntValue);
                return 0;
            case 2:
                cVar.f417171e = aVar3.c(iIntValue);
                return 0;
            case 3:
                cVar.f417172f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cVar.f417173g = aVar3.i(iIntValue);
                return 0;
            case 5:
                cVar.f417174h = aVar3.k(iIntValue);
                return 0;
            case 6:
                cVar.f417175i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cVar.f417176m = aVar3.k(iIntValue);
                return 0;
            case 8:
                cVar.f417177n = aVar3.k(iIntValue);
                return 0;
            case 9:
                cVar.f417178o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
