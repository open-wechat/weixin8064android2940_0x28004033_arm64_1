package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ld6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f403975d;

    /* renamed from: e */
    public String f403976e;

    /* renamed from: f */
    public int f403977f;

    /* renamed from: g */
    public int f403978g;

    /* renamed from: h */
    public String f403979h;

    /* renamed from: i */
    public String f403980i;

    /* renamed from: m */
    public int f403981m;

    /* renamed from: n */
    public bd6 f403982n;

    /* renamed from: o */
    public sd6 f403983o;

    /* renamed from: p */
    public int f403984p;

    /* renamed from: q */
    public int f403985q;

    /* renamed from: r */
    public int f403986r;

    /* renamed from: s */
    public int f403987s;

    /* renamed from: t */
    public xg0 f403988t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ld6)) {
            return false;
        }
        ld6 ld6Var = (ld6) fVar;
        return oy0.f.a(this.f403975d, ld6Var.f403975d) && oy0.f.a(this.f403976e, ld6Var.f403976e) && oy0.f.a(Integer.valueOf(this.f403977f), Integer.valueOf(ld6Var.f403977f)) && oy0.f.a(Integer.valueOf(this.f403978g), Integer.valueOf(ld6Var.f403978g)) && oy0.f.a(this.f403979h, ld6Var.f403979h) && oy0.f.a(this.f403980i, ld6Var.f403980i) && oy0.f.a(Integer.valueOf(this.f403981m), Integer.valueOf(ld6Var.f403981m)) && oy0.f.a(this.f403982n, ld6Var.f403982n) && oy0.f.a(this.f403983o, ld6Var.f403983o) && oy0.f.a(Integer.valueOf(this.f403984p), Integer.valueOf(ld6Var.f403984p)) && oy0.f.a(Integer.valueOf(this.f403985q), Integer.valueOf(ld6Var.f403985q)) && oy0.f.a(Integer.valueOf(this.f403986r), Integer.valueOf(ld6Var.f403986r)) && oy0.f.a(Integer.valueOf(this.f403987s), Integer.valueOf(ld6Var.f403987s)) && oy0.f.a(this.f403988t, ld6Var.f403988t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403975d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403976e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f403977f);
            aVar.e(4, this.f403978g);
            String str3 = this.f403979h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f403980i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f403981m);
            bd6 bd6Var = this.f403982n;
            if (bd6Var != null) {
                aVar.i(8, bd6Var.computeSize());
                this.f403982n.writeFields(aVar);
            }
            sd6 sd6Var = this.f403983o;
            if (sd6Var != null) {
                aVar.i(9, sd6Var.computeSize());
                this.f403983o.writeFields(aVar);
            }
            aVar.e(10, this.f403984p);
            aVar.e(11, this.f403985q);
            aVar.e(12, this.f403986r);
            aVar.e(13, this.f403987s);
            xg0 xg0Var = this.f403988t;
            if (xg0Var != null) {
                aVar.i(14, xg0Var.computeSize());
                this.f403988t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f403975d;
            int iJ = str5 != null ? gl5.a.j(1, str5) + 0 : 0;
            String str6 = this.f403976e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f403977f) + gl5.a.e(4, this.f403978g);
            String str7 = this.f403979h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f403980i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            int iE2 = iE + gl5.a.e(7, this.f403981m);
            bd6 bd6Var2 = this.f403982n;
            if (bd6Var2 != null) {
                iE2 += gl5.a.i(8, bd6Var2.computeSize());
            }
            sd6 sd6Var2 = this.f403983o;
            if (sd6Var2 != null) {
                iE2 += gl5.a.i(9, sd6Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(10, this.f403984p) + gl5.a.e(11, this.f403985q) + gl5.a.e(12, this.f403986r) + gl5.a.e(13, this.f403987s);
            xg0 xg0Var2 = this.f403988t;
            return xg0Var2 != null ? iE3 + gl5.a.i(14, xg0Var2.computeSize()) : iE3;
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
        ld6 ld6Var = (ld6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ld6Var.f403975d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ld6Var.f403976e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ld6Var.f403977f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ld6Var.f403978g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ld6Var.f403979h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ld6Var.f403980i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ld6Var.f403981m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bd6 bd6Var3 = new bd6();
                    if (bArr != null && bArr.length > 0) {
                        bd6Var3.parseFrom(bArr);
                    }
                    ld6Var.f403982n = bd6Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sd6 sd6Var3 = new sd6();
                    if (bArr2 != null && bArr2.length > 0) {
                        sd6Var3.parseFrom(bArr2);
                    }
                    ld6Var.f403983o = sd6Var3;
                }
                return 0;
            case 10:
                ld6Var.f403984p = aVar3.g(iIntValue);
                return 0;
            case 11:
                ld6Var.f403985q = aVar3.g(iIntValue);
                return 0;
            case 12:
                ld6Var.f403986r = aVar3.g(iIntValue);
                return 0;
            case 13:
                ld6Var.f403987s = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    xg0 xg0Var3 = new xg0();
                    if (bArr3 != null && bArr3.length > 0) {
                        xg0Var3.parseFrom(bArr3);
                    }
                    ld6Var.f403988t = xg0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
