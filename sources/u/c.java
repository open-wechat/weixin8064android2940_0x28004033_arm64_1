package u;

import com.tencent.mm.protobuf.f;

/* loaded from: classes15.dex */
public class c extends f {
    public static final c D2 = new c();
    public String A2;
    public String B2;
    public final boolean[] C2 = new boolean[13];

    /* renamed from: q2 */
    public String f368535q2;

    /* renamed from: r2 */
    public String f368536r2;

    /* renamed from: s2 */
    public long f368537s2;

    /* renamed from: t2 */
    public String f368538t2;

    /* renamed from: u2 */
    public int f368539u2;

    /* renamed from: v2 */
    public String f368540v2;

    /* renamed from: w2 */
    public boolean f368541w2;

    /* renamed from: x2 */
    public boolean f368542x2;

    /* renamed from: y2 */
    public long f368543y2;

    /* renamed from: z2 */
    public long f368544z2;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f368535q2, cVar.f368535q2) && oy0.f.a(this.f368536r2, cVar.f368536r2) && oy0.f.a(Long.valueOf(this.f368537s2), Long.valueOf(cVar.f368537s2)) && oy0.f.a(this.f368538t2, cVar.f368538t2) && oy0.f.a(Integer.valueOf(this.f368539u2), Integer.valueOf(cVar.f368539u2)) && oy0.f.a(this.f368540v2, cVar.f368540v2) && oy0.f.a(Boolean.valueOf(this.f368541w2), Boolean.valueOf(cVar.f368541w2)) && oy0.f.a(Boolean.valueOf(this.f368542x2), Boolean.valueOf(cVar.f368542x2)) && oy0.f.a(Long.valueOf(this.f368543y2), Long.valueOf(cVar.f368543y2)) && oy0.f.a(Long.valueOf(this.f368544z2), Long.valueOf(cVar.f368544z2)) && oy0.f.a(this.A2, cVar.A2) && oy0.f.a(this.B2, cVar.B2);
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new c();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.C2;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f368535q2;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f368536r2;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.h(3, this.f368537s2);
            }
            String str3 = this.f368538t2;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f368539u2);
            }
            String str4 = this.f368540v2;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.a(7, this.f368541w2);
            }
            if (zArr[8]) {
                aVar.a(8, this.f368542x2);
            }
            if (zArr[9]) {
                aVar.h(9, this.f368543y2);
            }
            if (zArr[10]) {
                aVar.h(10, this.f368544z2);
            }
            String str5 = this.A2;
            if (str5 != null && zArr[11]) {
                aVar.j(11, str5);
            }
            String str6 = this.B2;
            if (str6 == null || !zArr[12]) {
                return 0;
            }
            aVar.j(12, str6);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f368535q2;
            int iJ = (str7 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str7);
            String str8 = this.f368536r2;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            if (zArr[3]) {
                iJ += gl5.a.h(3, this.f368537s2);
            }
            String str9 = this.f368538t2;
            if (str9 != null && zArr[4]) {
                iJ += gl5.a.j(4, str9);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f368539u2);
            }
            String str10 = this.f368540v2;
            if (str10 != null && zArr[6]) {
                iJ += gl5.a.j(6, str10);
            }
            if (zArr[7]) {
                iJ += gl5.a.a(7, this.f368541w2);
            }
            if (zArr[8]) {
                iJ += gl5.a.a(8, this.f368542x2);
            }
            if (zArr[9]) {
                iJ += gl5.a.h(9, this.f368543y2);
            }
            if (zArr[10]) {
                iJ += gl5.a.h(10, this.f368544z2);
            }
            String str11 = this.A2;
            if (str11 != null && zArr[11]) {
                iJ += gl5.a.j(11, str11);
            }
            String str12 = this.B2;
            return (str12 == null || !zArr[12]) ? iJ : iJ + gl5.a.j(12, str12);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
                this.f368535q2 = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f368536r2 = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f368537s2 = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f368538t2 = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f368539u2 = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f368540v2 = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f368541w2 = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f368542x2 = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f368543y2 = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f368544z2 = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.A2 = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.B2 = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public f parseFrom(byte[] bArr) {
        return (c) super.parseFrom(bArr);
    }
}
