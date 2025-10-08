package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xr3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414579d;

    /* renamed from: e, reason: collision with root package name */
    public String f414580e;

    /* renamed from: f, reason: collision with root package name */
    public String f414581f;

    /* renamed from: g, reason: collision with root package name */
    public String f414582g;

    /* renamed from: h, reason: collision with root package name */
    public String f414583h;

    /* renamed from: i, reason: collision with root package name */
    public String f414584i;

    /* renamed from: m, reason: collision with root package name */
    public String f414585m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414586n;

    /* renamed from: o, reason: collision with root package name */
    public int f414587o;

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f414588p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public String f414589q;

    /* renamed from: r, reason: collision with root package name */
    public int f414590r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xr3)) {
            return false;
        }
        xr3 xr3Var = (xr3) fVar;
        return oy0.f.a(this.BaseRequest, xr3Var.BaseRequest) && oy0.f.a(this.f414579d, xr3Var.f414579d) && oy0.f.a(this.f414580e, xr3Var.f414580e) && oy0.f.a(this.f414581f, xr3Var.f414581f) && oy0.f.a(this.f414582g, xr3Var.f414582g) && oy0.f.a(this.f414583h, xr3Var.f414583h) && oy0.f.a(this.f414584i, xr3Var.f414584i) && oy0.f.a(this.f414585m, xr3Var.f414585m) && oy0.f.a(this.f414586n, xr3Var.f414586n) && oy0.f.a(Integer.valueOf(this.f414587o), Integer.valueOf(xr3Var.f414587o)) && oy0.f.a(this.f414588p, xr3Var.f414588p) && oy0.f.a(this.f414589q, xr3Var.f414589q) && oy0.f.a(Integer.valueOf(this.f414590r), Integer.valueOf(xr3Var.f414590r));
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
            String str = this.f414579d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414580e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414581f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414582g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f414583h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f414584i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f414585m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f414586n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            aVar.e(10, this.f414587o);
            aVar.g(11, 8, this.f414588p);
            String str8 = this.f414589q;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f414590r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str9 = this.f414579d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f414580e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            String str11 = this.f414581f;
            if (str11 != null) {
                i17 += gl5.a.j(4, str11);
            }
            String str12 = this.f414582g;
            if (str12 != null) {
                i17 += gl5.a.j(5, str12);
            }
            String str13 = this.f414583h;
            if (str13 != null) {
                i17 += gl5.a.j(6, str13);
            }
            String str14 = this.f414584i;
            if (str14 != null) {
                i17 += gl5.a.j(7, str14);
            }
            String str15 = this.f414585m;
            if (str15 != null) {
                i17 += gl5.a.j(8, str15);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f414586n;
            if (gVar2 != null) {
                i17 += gl5.a.b(9, gVar2);
            }
            int iE = i17 + gl5.a.e(10, this.f414587o) + gl5.a.g(11, 8, this.f414588p);
            String str16 = this.f414589q;
            if (str16 != null) {
                iE += gl5.a.j(12, str16);
            }
            return iE + gl5.a.e(13, this.f414590r);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f414588p.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        xr3 xr3Var = (xr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    xr3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                xr3Var.f414579d = aVar3.k(iIntValue);
                return 0;
            case 3:
                xr3Var.f414580e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xr3Var.f414581f = aVar3.k(iIntValue);
                return 0;
            case 5:
                xr3Var.f414582g = aVar3.k(iIntValue);
                return 0;
            case 6:
                xr3Var.f414583h = aVar3.k(iIntValue);
                return 0;
            case 7:
                xr3Var.f414584i = aVar3.k(iIntValue);
                return 0;
            case 8:
                xr3Var.f414585m = aVar3.k(iIntValue);
                return 0;
            case 9:
                xr3Var.f414586n = aVar3.d(iIntValue);
                return 0;
            case 10:
                xr3Var.f414587o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ms3 ms3Var = new ms3();
                    if (bArr3 != null && bArr3.length > 0) {
                        ms3Var.parseFrom(bArr3);
                    }
                    xr3Var.f414588p.add(ms3Var);
                }
                return 0;
            case 12:
                xr3Var.f414589q = aVar3.k(iIntValue);
                return 0;
            case 13:
                xr3Var.f414590r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
