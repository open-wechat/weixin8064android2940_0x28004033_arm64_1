package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ok5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406625d;

    /* renamed from: e, reason: collision with root package name */
    public String f406626e;

    /* renamed from: f, reason: collision with root package name */
    public String f406627f;

    /* renamed from: g, reason: collision with root package name */
    public String f406628g;

    /* renamed from: h, reason: collision with root package name */
    public int f406629h;

    /* renamed from: i, reason: collision with root package name */
    public String f406630i;

    /* renamed from: m, reason: collision with root package name */
    public String f406631m;

    /* renamed from: n, reason: collision with root package name */
    public String f406632n;

    /* renamed from: o, reason: collision with root package name */
    public int f406633o;

    /* renamed from: p, reason: collision with root package name */
    public ho4 f406634p;

    /* renamed from: q, reason: collision with root package name */
    public String f406635q;

    /* renamed from: r, reason: collision with root package name */
    public String f406636r;

    /* renamed from: s, reason: collision with root package name */
    public int f406637s;

    /* renamed from: t, reason: collision with root package name */
    public String f406638t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ok5)) {
            return false;
        }
        ok5 ok5Var = (ok5) fVar;
        return oy0.f.a(this.f406625d, ok5Var.f406625d) && oy0.f.a(this.f406626e, ok5Var.f406626e) && oy0.f.a(this.f406627f, ok5Var.f406627f) && oy0.f.a(this.f406628g, ok5Var.f406628g) && oy0.f.a(Integer.valueOf(this.f406629h), Integer.valueOf(ok5Var.f406629h)) && oy0.f.a(this.f406630i, ok5Var.f406630i) && oy0.f.a(this.f406631m, ok5Var.f406631m) && oy0.f.a(this.f406632n, ok5Var.f406632n) && oy0.f.a(Integer.valueOf(this.f406633o), Integer.valueOf(ok5Var.f406633o)) && oy0.f.a(this.f406634p, ok5Var.f406634p) && oy0.f.a(this.f406635q, ok5Var.f406635q) && oy0.f.a(this.f406636r, ok5Var.f406636r) && oy0.f.a(Integer.valueOf(this.f406637s), Integer.valueOf(ok5Var.f406637s)) && oy0.f.a(this.f406638t, ok5Var.f406638t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406625d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406626e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f406627f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f406628g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f406629h);
            String str5 = this.f406630i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f406631m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f406632n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f406633o);
            ho4 ho4Var = this.f406634p;
            if (ho4Var != null) {
                aVar.i(10, ho4Var.computeSize());
                this.f406634p.writeFields(aVar);
            }
            String str8 = this.f406635q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f406636r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            aVar.e(13, this.f406637s);
            String str10 = this.f406638t;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f406625d;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.f406626e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f406627f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f406628g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            int iE = iJ + gl5.a.e(5, this.f406629h);
            String str15 = this.f406630i;
            if (str15 != null) {
                iE += gl5.a.j(6, str15);
            }
            String str16 = this.f406631m;
            if (str16 != null) {
                iE += gl5.a.j(7, str16);
            }
            String str17 = this.f406632n;
            if (str17 != null) {
                iE += gl5.a.j(8, str17);
            }
            int iE2 = iE + gl5.a.e(9, this.f406633o);
            ho4 ho4Var2 = this.f406634p;
            if (ho4Var2 != null) {
                iE2 += gl5.a.i(10, ho4Var2.computeSize());
            }
            String str18 = this.f406635q;
            if (str18 != null) {
                iE2 += gl5.a.j(11, str18);
            }
            String str19 = this.f406636r;
            if (str19 != null) {
                iE2 += gl5.a.j(12, str19);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f406637s);
            String str20 = this.f406638t;
            return str20 != null ? iE3 + gl5.a.j(14, str20) : iE3;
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
        ok5 ok5Var = (ok5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ok5Var.f406625d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ok5Var.f406626e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ok5Var.f406627f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ok5Var.f406628g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ok5Var.f406629h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ok5Var.f406630i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ok5Var.f406631m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ok5Var.f406632n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ok5Var.f406633o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ho4 ho4Var3 = new ho4();
                    if (bArr != null && bArr.length > 0) {
                        ho4Var3.parseFrom(bArr);
                    }
                    ok5Var.f406634p = ho4Var3;
                }
                return 0;
            case 11:
                ok5Var.f406635q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ok5Var.f406636r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ok5Var.f406637s = aVar3.g(iIntValue);
                return 0;
            case 14:
                ok5Var.f406638t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
