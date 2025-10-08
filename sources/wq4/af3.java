package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class af3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f394733d;

    /* renamed from: e, reason: collision with root package name */
    public String f394734e;

    /* renamed from: f, reason: collision with root package name */
    public String f394735f;

    /* renamed from: g, reason: collision with root package name */
    public String f394736g;

    /* renamed from: h, reason: collision with root package name */
    public String f394737h;

    /* renamed from: i, reason: collision with root package name */
    public String f394738i;

    /* renamed from: m, reason: collision with root package name */
    public String f394739m;

    /* renamed from: n, reason: collision with root package name */
    public int f394740n;

    /* renamed from: o, reason: collision with root package name */
    public String f394741o;

    /* renamed from: p, reason: collision with root package name */
    public String f394742p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof af3)) {
            return false;
        }
        af3 af3Var = (af3) fVar;
        return oy0.f.a(this.BaseRequest, af3Var.BaseRequest) && oy0.f.a(this.f394733d, af3Var.f394733d) && oy0.f.a(this.f394734e, af3Var.f394734e) && oy0.f.a(this.f394735f, af3Var.f394735f) && oy0.f.a(this.f394736g, af3Var.f394736g) && oy0.f.a(this.f394737h, af3Var.f394737h) && oy0.f.a(this.f394738i, af3Var.f394738i) && oy0.f.a(this.f394739m, af3Var.f394739m) && oy0.f.a(Integer.valueOf(this.f394740n), Integer.valueOf(af3Var.f394740n)) && oy0.f.a(this.f394741o, af3Var.f394741o) && oy0.f.a(this.f394742p, af3Var.f394742p);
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
            nh5 nh5Var = this.f394733d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f394733d.writeFields(aVar);
            }
            String str = this.f394734e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f394735f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f394736g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f394737h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f394738i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f394739m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(9, this.f394740n);
            String str7 = this.f394741o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f394742p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f394733d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            String str9 = this.f394734e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f394735f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            String str11 = this.f394736g;
            if (str11 != null) {
                i17 += gl5.a.j(5, str11);
            }
            String str12 = this.f394737h;
            if (str12 != null) {
                i17 += gl5.a.j(6, str12);
            }
            String str13 = this.f394738i;
            if (str13 != null) {
                i17 += gl5.a.j(7, str13);
            }
            String str14 = this.f394739m;
            if (str14 != null) {
                i17 += gl5.a.j(8, str14);
            }
            int iE = i17 + gl5.a.e(9, this.f394740n);
            String str15 = this.f394741o;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            String str16 = this.f394742p;
            return str16 != null ? iE + gl5.a.j(11, str16) : iE;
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
        af3 af3Var = (af3) objArr[1];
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
                    af3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    af3Var.f394733d = nh5Var3;
                }
                return 0;
            case 3:
                af3Var.f394734e = aVar3.k(iIntValue);
                return 0;
            case 4:
                af3Var.f394735f = aVar3.k(iIntValue);
                return 0;
            case 5:
                af3Var.f394736g = aVar3.k(iIntValue);
                return 0;
            case 6:
                af3Var.f394737h = aVar3.k(iIntValue);
                return 0;
            case 7:
                af3Var.f394738i = aVar3.k(iIntValue);
                return 0;
            case 8:
                af3Var.f394739m = aVar3.k(iIntValue);
                return 0;
            case 9:
                af3Var.f394740n = aVar3.g(iIntValue);
                return 0;
            case 10:
                af3Var.f394741o = aVar3.k(iIntValue);
                return 0;
            case 11:
                af3Var.f394742p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
