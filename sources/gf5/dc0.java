package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f239284d;

    /* renamed from: e */
    public String f239285e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f239286f;

    /* renamed from: g */
    public boolean f239287g;

    /* renamed from: h */
    public int f239288h;

    /* renamed from: i */
    public boolean f239289i;

    /* renamed from: m */
    public int f239290m;

    /* renamed from: n */
    public String f239291n;

    /* renamed from: o */
    public y20 f239292o;

    /* renamed from: p */
    public boolean f239293p;

    /* renamed from: q */
    public String f239294q;

    /* renamed from: r */
    public boolean f239295r;

    /* renamed from: s */
    public boolean f239296s;

    /* renamed from: t */
    public String f239297t;

    /* renamed from: u */
    public boolean f239298u;

    /* renamed from: v */
    public boolean f239299v;

    /* renamed from: w */
    public final boolean[] f239300w = new boolean[17];

    static {
        new dc0();
    }

    public boolean b() {
        return this.f239300w[9];
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public dc0 parseFrom(byte[] bArr) {
        return (dc0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dc0)) {
            return false;
        }
        dc0 dc0Var = (dc0) fVar;
        return oy0.f.a(Integer.valueOf(this.f239284d), Integer.valueOf(dc0Var.f239284d)) && oy0.f.a(this.f239285e, dc0Var.f239285e) && oy0.f.a(this.f239286f, dc0Var.f239286f) && oy0.f.a(Boolean.valueOf(this.f239287g), Boolean.valueOf(dc0Var.f239287g)) && oy0.f.a(Integer.valueOf(this.f239288h), Integer.valueOf(dc0Var.f239288h)) && oy0.f.a(Boolean.valueOf(this.f239289i), Boolean.valueOf(dc0Var.f239289i)) && oy0.f.a(Integer.valueOf(this.f239290m), Integer.valueOf(dc0Var.f239290m)) && oy0.f.a(this.f239291n, dc0Var.f239291n) && oy0.f.a(this.f239292o, dc0Var.f239292o) && oy0.f.a(Boolean.valueOf(this.f239293p), Boolean.valueOf(dc0Var.f239293p)) && oy0.f.a(this.f239294q, dc0Var.f239294q) && oy0.f.a(Boolean.valueOf(this.f239295r), Boolean.valueOf(dc0Var.f239295r)) && oy0.f.a(Boolean.valueOf(this.f239296s), Boolean.valueOf(dc0Var.f239296s)) && oy0.f.a(this.f239297t, dc0Var.f239297t) && oy0.f.a(Boolean.valueOf(this.f239298u), Boolean.valueOf(dc0Var.f239298u)) && oy0.f.a(Boolean.valueOf(this.f239299v), Boolean.valueOf(dc0Var.f239299v));
    }

    public String getUrl() {
        return this.f239300w[2] ? this.f239285e : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239300w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239284d);
            }
            String str = this.f239285e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f239286f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.a(4, this.f239287g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239288h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f239289i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239290m);
            }
            String str2 = this.f239291n;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            y20 y20Var = this.f239292o;
            if (y20Var != null && zArr[9]) {
                aVar.i(9, y20Var.computeSize());
                this.f239292o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.a(10, this.f239293p);
            }
            String str3 = this.f239294q;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            if (zArr[12]) {
                aVar.a(12, this.f239295r);
            }
            if (zArr[13]) {
                aVar.a(13, this.f239296s);
            }
            String str4 = this.f239297t;
            if (str4 != null && zArr[14]) {
                aVar.j(14, str4);
            }
            if (zArr[15]) {
                aVar.a(15, this.f239298u);
            }
            if (zArr[16]) {
                aVar.a(16, this.f239299v);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f239284d) + 0 : 0;
            String str5 = this.f239285e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239286f;
            if (gVar2 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            if (zArr[4]) {
                iE += gl5.a.a(4, this.f239287g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239288h);
            }
            if (zArr[6]) {
                iE += gl5.a.a(6, this.f239289i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239290m);
            }
            String str6 = this.f239291n;
            if (str6 != null && zArr[8]) {
                iE += gl5.a.j(8, str6);
            }
            y20 y20Var2 = this.f239292o;
            if (y20Var2 != null && zArr[9]) {
                iE += gl5.a.i(9, y20Var2.computeSize());
            }
            if (zArr[10]) {
                iE += gl5.a.a(10, this.f239293p);
            }
            String str7 = this.f239294q;
            if (str7 != null && zArr[11]) {
                iE += gl5.a.j(11, str7);
            }
            if (zArr[12]) {
                iE += gl5.a.a(12, this.f239295r);
            }
            if (zArr[13]) {
                iE += gl5.a.a(13, this.f239296s);
            }
            String str8 = this.f239297t;
            if (str8 != null && zArr[14]) {
                iE += gl5.a.j(14, str8);
            }
            if (zArr[15]) {
                iE += gl5.a.a(15, this.f239298u);
            }
            return zArr[16] ? iE + gl5.a.a(16, this.f239299v) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f239284d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239285e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239286f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239287g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239288h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239289i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239290m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239291n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    y20 y20Var3 = new y20();
                    if (bArr != null && bArr.length > 0) {
                        y20Var3.parseFrom(bArr);
                    }
                    this.f239292o = y20Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f239293p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239294q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239295r = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239296s = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f239297t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f239298u = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f239299v = aVar3.c(iIntValue);
                zArr[16] = true;
                return 0;
            default:
                return -1;
        }
    }
}
