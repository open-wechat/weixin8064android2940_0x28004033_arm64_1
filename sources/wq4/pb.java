package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class pb extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public bd f407238d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f407239e;

    /* renamed from: f, reason: collision with root package name */
    public String f407240f;

    /* renamed from: g, reason: collision with root package name */
    public String f407241g;

    /* renamed from: h, reason: collision with root package name */
    public int f407242h;

    /* renamed from: i, reason: collision with root package name */
    public String f407243i;

    /* renamed from: m, reason: collision with root package name */
    public String f407244m;

    /* renamed from: n, reason: collision with root package name */
    public String f407245n;

    /* renamed from: o, reason: collision with root package name */
    public String f407246o;

    /* renamed from: p, reason: collision with root package name */
    public String f407247p;

    /* renamed from: q, reason: collision with root package name */
    public String f407248q;

    /* renamed from: r, reason: collision with root package name */
    public int f407249r;

    /* renamed from: s, reason: collision with root package name */
    public nh5 f407250s;

    /* renamed from: t, reason: collision with root package name */
    public nh5 f407251t;

    /* renamed from: u, reason: collision with root package name */
    public String f407252u;

    /* renamed from: v, reason: collision with root package name */
    public String f407253v;

    /* renamed from: w, reason: collision with root package name */
    public z25 f407254w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pb)) {
            return false;
        }
        pb pbVar = (pb) fVar;
        return oy0.f.a(this.BaseRequest, pbVar.BaseRequest) && oy0.f.a(this.f407238d, pbVar.f407238d) && oy0.f.a(this.f407239e, pbVar.f407239e) && oy0.f.a(this.f407240f, pbVar.f407240f) && oy0.f.a(this.f407241g, pbVar.f407241g) && oy0.f.a(Integer.valueOf(this.f407242h), Integer.valueOf(pbVar.f407242h)) && oy0.f.a(this.f407243i, pbVar.f407243i) && oy0.f.a(this.f407244m, pbVar.f407244m) && oy0.f.a(this.f407245n, pbVar.f407245n) && oy0.f.a(this.f407246o, pbVar.f407246o) && oy0.f.a(this.f407247p, pbVar.f407247p) && oy0.f.a(this.f407248q, pbVar.f407248q) && oy0.f.a(Integer.valueOf(this.f407249r), Integer.valueOf(pbVar.f407249r)) && oy0.f.a(this.f407250s, pbVar.f407250s) && oy0.f.a(this.f407251t, pbVar.f407251t) && oy0.f.a(this.f407252u, pbVar.f407252u) && oy0.f.a(this.f407253v, pbVar.f407253v) && oy0.f.a(this.f407254w, pbVar.f407254w);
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
            bd bdVar = this.f407238d;
            if (bdVar != null) {
                aVar.i(2, bdVar.computeSize());
                this.f407238d.writeFields(aVar);
            }
            nh5 nh5Var = this.f407239e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f407239e.writeFields(aVar);
            }
            String str = this.f407240f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f407241g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f407242h);
            String str3 = this.f407243i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f407244m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f407245n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f407246o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f407247p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f407248q;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f407249r);
            nh5 nh5Var2 = this.f407250s;
            if (nh5Var2 != null) {
                aVar.i(14, nh5Var2.computeSize());
                this.f407250s.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f407251t;
            if (nh5Var3 != null) {
                aVar.i(15, nh5Var3.computeSize());
                this.f407251t.writeFields(aVar);
            }
            String str9 = this.f407252u;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f407253v;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            z25 z25Var = this.f407254w;
            if (z25Var != null) {
                aVar.i(18, z25Var.computeSize());
                this.f407254w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            bd bdVar2 = this.f407238d;
            if (bdVar2 != null) {
                i17 += gl5.a.i(2, bdVar2.computeSize());
            }
            nh5 nh5Var4 = this.f407239e;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(3, nh5Var4.computeSize());
            }
            String str11 = this.f407240f;
            if (str11 != null) {
                i17 += gl5.a.j(4, str11);
            }
            String str12 = this.f407241g;
            if (str12 != null) {
                i17 += gl5.a.j(5, str12);
            }
            int iE = i17 + gl5.a.e(6, this.f407242h);
            String str13 = this.f407243i;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f407244m;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            String str15 = this.f407245n;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            String str16 = this.f407246o;
            if (str16 != null) {
                iE += gl5.a.j(10, str16);
            }
            String str17 = this.f407247p;
            if (str17 != null) {
                iE += gl5.a.j(11, str17);
            }
            String str18 = this.f407248q;
            if (str18 != null) {
                iE += gl5.a.j(12, str18);
            }
            int iE2 = iE + gl5.a.e(13, this.f407249r);
            nh5 nh5Var5 = this.f407250s;
            if (nh5Var5 != null) {
                iE2 += gl5.a.i(14, nh5Var5.computeSize());
            }
            nh5 nh5Var6 = this.f407251t;
            if (nh5Var6 != null) {
                iE2 += gl5.a.i(15, nh5Var6.computeSize());
            }
            String str19 = this.f407252u;
            if (str19 != null) {
                iE2 += gl5.a.j(16, str19);
            }
            String str20 = this.f407253v;
            if (str20 != null) {
                iE2 += gl5.a.j(17, str20);
            }
            z25 z25Var2 = this.f407254w;
            return z25Var2 != null ? iE2 + gl5.a.i(18, z25Var2.computeSize()) : iE2;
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
        pb pbVar = (pb) objArr[1];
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
                    pbVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    bd bdVar3 = new bd();
                    if (bArr2 != null && bArr2.length > 0) {
                        bdVar3.parseFrom(bArr2);
                    }
                    pbVar.f407238d = bdVar3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var7 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var7.b(bArr3);
                    }
                    pbVar.f407239e = nh5Var7;
                }
                return 0;
            case 4:
                pbVar.f407240f = aVar3.k(iIntValue);
                return 0;
            case 5:
                pbVar.f407241g = aVar3.k(iIntValue);
                return 0;
            case 6:
                pbVar.f407242h = aVar3.g(iIntValue);
                return 0;
            case 7:
                pbVar.f407243i = aVar3.k(iIntValue);
                return 0;
            case 8:
                pbVar.f407244m = aVar3.k(iIntValue);
                return 0;
            case 9:
                pbVar.f407245n = aVar3.k(iIntValue);
                return 0;
            case 10:
                pbVar.f407246o = aVar3.k(iIntValue);
                return 0;
            case 11:
                pbVar.f407247p = aVar3.k(iIntValue);
                return 0;
            case 12:
                pbVar.f407248q = aVar3.k(iIntValue);
                return 0;
            case 13:
                pbVar.f407249r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var8 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var8.b(bArr4);
                    }
                    pbVar.f407250s = nh5Var8;
                }
                return 0;
            case 15:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var9 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var9.b(bArr5);
                    }
                    pbVar.f407251t = nh5Var9;
                }
                return 0;
            case 16:
                pbVar.f407252u = aVar3.k(iIntValue);
                return 0;
            case 17:
                pbVar.f407253v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    z25 z25Var3 = new z25();
                    if (bArr6 != null && bArr6.length > 0) {
                        z25Var3.parseFrom(bArr6);
                    }
                    pbVar.f407254w = z25Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
