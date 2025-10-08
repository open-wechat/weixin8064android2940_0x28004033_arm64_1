package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zc6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415928d;

    /* renamed from: e, reason: collision with root package name */
    public String f415929e;

    /* renamed from: f, reason: collision with root package name */
    public int f415930f;

    /* renamed from: g, reason: collision with root package name */
    public int f415931g;

    /* renamed from: h, reason: collision with root package name */
    public int f415932h;

    /* renamed from: i, reason: collision with root package name */
    public String f415933i;

    /* renamed from: m, reason: collision with root package name */
    public String f415934m;

    /* renamed from: n, reason: collision with root package name */
    public int f415935n;

    /* renamed from: o, reason: collision with root package name */
    public int f415936o;

    /* renamed from: p, reason: collision with root package name */
    public String f415937p;

    /* renamed from: q, reason: collision with root package name */
    public String f415938q;

    /* renamed from: r, reason: collision with root package name */
    public bd6 f415939r;

    /* renamed from: s, reason: collision with root package name */
    public int f415940s;

    /* renamed from: t, reason: collision with root package name */
    public xg0 f415941t;

    /* renamed from: u, reason: collision with root package name */
    public xg0 f415942u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zc6)) {
            return false;
        }
        zc6 zc6Var = (zc6) fVar;
        return oy0.f.a(this.f415928d, zc6Var.f415928d) && oy0.f.a(this.f415929e, zc6Var.f415929e) && oy0.f.a(Integer.valueOf(this.f415930f), Integer.valueOf(zc6Var.f415930f)) && oy0.f.a(Integer.valueOf(this.f415931g), Integer.valueOf(zc6Var.f415931g)) && oy0.f.a(Integer.valueOf(this.f415932h), Integer.valueOf(zc6Var.f415932h)) && oy0.f.a(this.f415933i, zc6Var.f415933i) && oy0.f.a(this.f415934m, zc6Var.f415934m) && oy0.f.a(Integer.valueOf(this.f415935n), Integer.valueOf(zc6Var.f415935n)) && oy0.f.a(Integer.valueOf(this.f415936o), Integer.valueOf(zc6Var.f415936o)) && oy0.f.a(this.f415937p, zc6Var.f415937p) && oy0.f.a(this.f415938q, zc6Var.f415938q) && oy0.f.a(this.f415939r, zc6Var.f415939r) && oy0.f.a(Integer.valueOf(this.f415940s), Integer.valueOf(zc6Var.f415940s)) && oy0.f.a(this.f415941t, zc6Var.f415941t) && oy0.f.a(this.f415942u, zc6Var.f415942u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415928d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415929e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415930f);
            aVar.e(4, this.f415931g);
            aVar.e(5, this.f415932h);
            String str3 = this.f415933i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f415934m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f415935n);
            aVar.e(9, this.f415936o);
            String str5 = this.f415937p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f415938q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            bd6 bd6Var = this.f415939r;
            if (bd6Var != null) {
                aVar.i(12, bd6Var.computeSize());
                this.f415939r.writeFields(aVar);
            }
            aVar.e(13, this.f415940s);
            xg0 xg0Var = this.f415941t;
            if (xg0Var != null) {
                aVar.i(14, xg0Var.computeSize());
                this.f415941t.writeFields(aVar);
            }
            xg0 xg0Var2 = this.f415942u;
            if (xg0Var2 != null) {
                aVar.i(15, xg0Var2.computeSize());
                this.f415942u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f415928d;
            int iJ = str7 != null ? gl5.a.j(1, str7) + 0 : 0;
            String str8 = this.f415929e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f415930f) + gl5.a.e(4, this.f415931g) + gl5.a.e(5, this.f415932h);
            String str9 = this.f415933i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f415934m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f415935n) + gl5.a.e(9, this.f415936o);
            String str11 = this.f415937p;
            if (str11 != null) {
                iE2 += gl5.a.j(10, str11);
            }
            String str12 = this.f415938q;
            if (str12 != null) {
                iE2 += gl5.a.j(11, str12);
            }
            bd6 bd6Var2 = this.f415939r;
            if (bd6Var2 != null) {
                iE2 += gl5.a.i(12, bd6Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(13, this.f415940s);
            xg0 xg0Var3 = this.f415941t;
            if (xg0Var3 != null) {
                iE3 += gl5.a.i(14, xg0Var3.computeSize());
            }
            xg0 xg0Var4 = this.f415942u;
            return xg0Var4 != null ? iE3 + gl5.a.i(15, xg0Var4.computeSize()) : iE3;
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
        zc6 zc6Var = (zc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zc6Var.f415928d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zc6Var.f415929e = aVar3.k(iIntValue);
                return 0;
            case 3:
                zc6Var.f415930f = aVar3.g(iIntValue);
                return 0;
            case 4:
                zc6Var.f415931g = aVar3.g(iIntValue);
                return 0;
            case 5:
                zc6Var.f415932h = aVar3.g(iIntValue);
                return 0;
            case 6:
                zc6Var.f415933i = aVar3.k(iIntValue);
                return 0;
            case 7:
                zc6Var.f415934m = aVar3.k(iIntValue);
                return 0;
            case 8:
                zc6Var.f415935n = aVar3.g(iIntValue);
                return 0;
            case 9:
                zc6Var.f415936o = aVar3.g(iIntValue);
                return 0;
            case 10:
                zc6Var.f415937p = aVar3.k(iIntValue);
                return 0;
            case 11:
                zc6Var.f415938q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bd6 bd6Var3 = new bd6();
                    if (bArr != null && bArr.length > 0) {
                        bd6Var3.parseFrom(bArr);
                    }
                    zc6Var.f415939r = bd6Var3;
                }
                return 0;
            case 13:
                zc6Var.f415940s = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xg0 xg0Var5 = new xg0();
                    if (bArr2 != null && bArr2.length > 0) {
                        xg0Var5.parseFrom(bArr2);
                    }
                    zc6Var.f415941t = xg0Var5;
                }
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    xg0 xg0Var6 = new xg0();
                    if (bArr3 != null && bArr3.length > 0) {
                        xg0Var6.parseFrom(bArr3);
                    }
                    zc6Var.f415942u = xg0Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
