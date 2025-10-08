package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class gb5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399756d;

    /* renamed from: e, reason: collision with root package name */
    public String f399757e;

    /* renamed from: f, reason: collision with root package name */
    public int f399758f;

    /* renamed from: g, reason: collision with root package name */
    public String f399759g;

    /* renamed from: h, reason: collision with root package name */
    public String f399760h;

    /* renamed from: i, reason: collision with root package name */
    public String f399761i;

    /* renamed from: m, reason: collision with root package name */
    public String f399762m;

    /* renamed from: n, reason: collision with root package name */
    public String f399763n;

    /* renamed from: o, reason: collision with root package name */
    public int f399764o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gb5)) {
            return false;
        }
        gb5 gb5Var = (gb5) fVar;
        return oy0.f.a(this.BaseRequest, gb5Var.BaseRequest) && oy0.f.a(this.f399756d, gb5Var.f399756d) && oy0.f.a(this.f399757e, gb5Var.f399757e) && oy0.f.a(Integer.valueOf(this.f399758f), Integer.valueOf(gb5Var.f399758f)) && oy0.f.a(this.f399759g, gb5Var.f399759g) && oy0.f.a(this.f399760h, gb5Var.f399760h) && oy0.f.a(this.f399761i, gb5Var.f399761i) && oy0.f.a(this.f399762m, gb5Var.f399762m) && oy0.f.a(this.f399763n, gb5Var.f399763n) && oy0.f.a(Integer.valueOf(this.f399764o), Integer.valueOf(gb5Var.f399764o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f399756d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399757e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f399758f);
            String str3 = this.f399759g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f399760h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f399761i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f399762m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f399763n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.e(10, this.f399764o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str8 = this.f399756d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f399757e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iE = i17 + gl5.a.e(4, this.f399758f);
            String str10 = this.f399759g;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f399760h;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f399761i;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            String str13 = this.f399762m;
            if (str13 != null) {
                iE += gl5.a.j(8, str13);
            }
            String str14 = this.f399763n;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            return iE + gl5.a.e(10, this.f399764o);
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
        gb5 gb5Var = (gb5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    gb5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gb5Var.f399756d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gb5Var.f399757e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gb5Var.f399758f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gb5Var.f399759g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gb5Var.f399760h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gb5Var.f399761i = aVar3.k(iIntValue);
                return 0;
            case 8:
                gb5Var.f399762m = aVar3.k(iIntValue);
                return 0;
            case 9:
                gb5Var.f399763n = aVar3.k(iIntValue);
                return 0;
            case 10:
                gb5Var.f399764o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
