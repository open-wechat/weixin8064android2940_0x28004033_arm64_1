package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class te0 extends com.tencent.mm.protobuf.f {
    public s16 A;
    public int B;
    public long C;
    public com.tencent.mm.protobuf.g E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: d */
    public String f410698d;

    /* renamed from: e */
    public long f410699e;

    /* renamed from: f */
    public long f410700f;

    /* renamed from: g */
    public String f410701g;

    /* renamed from: h */
    public int f410702h;

    /* renamed from: i */
    public String f410703i;

    /* renamed from: m */
    public String f410704m;

    /* renamed from: n */
    public int f410705n;

    /* renamed from: o */
    public String f410706o;

    /* renamed from: p */
    public boolean f410707p;

    /* renamed from: q */
    public boolean f410708q;

    /* renamed from: r */
    public int f410709r;

    /* renamed from: s */
    public int f410710s;

    /* renamed from: t */
    public int f410711t;

    /* renamed from: u */
    public int f410712u;

    /* renamed from: w */
    public long f410714w;

    /* renamed from: x */
    public int f410715x;

    /* renamed from: y */
    public boolean f410716y;

    /* renamed from: z */
    public r95 f410717z;

    /* renamed from: v */
    public LinkedList f410713v = new LinkedList();
    public final LinkedList D = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof te0)) {
            return false;
        }
        te0 te0Var = (te0) fVar;
        return oy0.f.a(this.f410698d, te0Var.f410698d) && oy0.f.a(Long.valueOf(this.f410699e), Long.valueOf(te0Var.f410699e)) && oy0.f.a(Long.valueOf(this.f410700f), Long.valueOf(te0Var.f410700f)) && oy0.f.a(this.f410701g, te0Var.f410701g) && oy0.f.a(Integer.valueOf(this.f410702h), Integer.valueOf(te0Var.f410702h)) && oy0.f.a(this.f410703i, te0Var.f410703i) && oy0.f.a(this.f410704m, te0Var.f410704m) && oy0.f.a(Integer.valueOf(this.f410705n), Integer.valueOf(te0Var.f410705n)) && oy0.f.a(this.f410706o, te0Var.f410706o) && oy0.f.a(Boolean.valueOf(this.f410707p), Boolean.valueOf(te0Var.f410707p)) && oy0.f.a(Boolean.valueOf(this.f410708q), Boolean.valueOf(te0Var.f410708q)) && oy0.f.a(Integer.valueOf(this.f410709r), Integer.valueOf(te0Var.f410709r)) && oy0.f.a(Integer.valueOf(this.f410710s), Integer.valueOf(te0Var.f410710s)) && oy0.f.a(Integer.valueOf(this.f410711t), Integer.valueOf(te0Var.f410711t)) && oy0.f.a(Integer.valueOf(this.f410712u), Integer.valueOf(te0Var.f410712u)) && oy0.f.a(this.f410713v, te0Var.f410713v) && oy0.f.a(Long.valueOf(this.f410714w), Long.valueOf(te0Var.f410714w)) && oy0.f.a(Integer.valueOf(this.f410715x), Integer.valueOf(te0Var.f410715x)) && oy0.f.a(Boolean.valueOf(this.f410716y), Boolean.valueOf(te0Var.f410716y)) && oy0.f.a(this.f410717z, te0Var.f410717z) && oy0.f.a(this.A, te0Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(te0Var.B)) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(te0Var.C)) && oy0.f.a(this.D, te0Var.D) && oy0.f.a(this.E, te0Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(te0Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(te0Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(te0Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(te0Var.I));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.D;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410698d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f410699e);
            aVar.h(3, this.f410700f);
            String str2 = this.f410701g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f410702h);
            String str3 = this.f410703i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f410704m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f410705n);
            String str5 = this.f410706o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.a(10, this.f410707p);
            aVar.a(11, this.f410708q);
            aVar.e(12, this.f410709r);
            aVar.e(13, this.f410710s);
            aVar.e(14, this.f410711t);
            aVar.e(15, this.f410712u);
            aVar.g(16, 8, this.f410713v);
            aVar.h(17, this.f410714w);
            aVar.e(18, this.f410715x);
            aVar.a(19, this.f410716y);
            r95 r95Var = this.f410717z;
            if (r95Var != null) {
                aVar.i(20, r95Var.computeSize());
                this.f410717z.writeFields(aVar);
            }
            s16 s16Var = this.A;
            if (s16Var != null) {
                aVar.i(21, s16Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.e(22, this.B);
            aVar.h(23, this.C);
            aVar.g(24, 1, linkedList);
            com.tencent.mm.protobuf.g gVar = this.E;
            if (gVar != null) {
                aVar.b(25, gVar);
            }
            aVar.e(26, this.F);
            aVar.e(27, this.G);
            aVar.e(28, this.H);
            aVar.e(29, this.I);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f410698d;
            int iJ = (str6 != null ? gl5.a.j(1, str6) + 0 : 0) + gl5.a.h(2, this.f410699e) + gl5.a.h(3, this.f410700f);
            String str7 = this.f410701g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            int iE = iJ + gl5.a.e(5, this.f410702h);
            String str8 = this.f410703i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            String str9 = this.f410704m;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            int iE2 = iE + gl5.a.e(8, this.f410705n);
            String str10 = this.f410706o;
            if (str10 != null) {
                iE2 += gl5.a.j(9, str10);
            }
            int iA = iE2 + gl5.a.a(10, this.f410707p) + gl5.a.a(11, this.f410708q) + gl5.a.e(12, this.f410709r) + gl5.a.e(13, this.f410710s) + gl5.a.e(14, this.f410711t) + gl5.a.e(15, this.f410712u) + gl5.a.g(16, 8, this.f410713v) + gl5.a.h(17, this.f410714w) + gl5.a.e(18, this.f410715x) + gl5.a.a(19, this.f410716y);
            r95 r95Var2 = this.f410717z;
            if (r95Var2 != null) {
                iA += gl5.a.i(20, r95Var2.computeSize());
            }
            s16 s16Var2 = this.A;
            if (s16Var2 != null) {
                iA += gl5.a.i(21, s16Var2.computeSize());
            }
            int iE3 = iA + gl5.a.e(22, this.B) + gl5.a.h(23, this.C) + gl5.a.g(24, 1, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.E;
            if (gVar2 != null) {
                iE3 += gl5.a.b(25, gVar2);
            }
            return iE3 + gl5.a.e(26, this.F) + gl5.a.e(27, this.G) + gl5.a.e(28, this.H) + gl5.a.e(29, this.I);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410713v.clear();
            linkedList.clear();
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
        te0 te0Var = (te0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                te0Var.f410698d = aVar3.k(iIntValue);
                return 0;
            case 2:
                te0Var.f410699e = aVar3.i(iIntValue);
                return 0;
            case 3:
                te0Var.f410700f = aVar3.i(iIntValue);
                return 0;
            case 4:
                te0Var.f410701g = aVar3.k(iIntValue);
                return 0;
            case 5:
                te0Var.f410702h = aVar3.g(iIntValue);
                return 0;
            case 6:
                te0Var.f410703i = aVar3.k(iIntValue);
                return 0;
            case 7:
                te0Var.f410704m = aVar3.k(iIntValue);
                return 0;
            case 8:
                te0Var.f410705n = aVar3.g(iIntValue);
                return 0;
            case 9:
                te0Var.f410706o = aVar3.k(iIntValue);
                return 0;
            case 10:
                te0Var.f410707p = aVar3.c(iIntValue);
                return 0;
            case 11:
                te0Var.f410708q = aVar3.c(iIntValue);
                return 0;
            case 12:
                te0Var.f410709r = aVar3.g(iIntValue);
                return 0;
            case 13:
                te0Var.f410710s = aVar3.g(iIntValue);
                return 0;
            case 14:
                te0Var.f410711t = aVar3.g(iIntValue);
                return 0;
            case 15:
                te0Var.f410712u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    fd fdVar = new fd();
                    if (bArr2 != null && bArr2.length > 0) {
                        fdVar.parseFrom(bArr2);
                    }
                    te0Var.f410713v.add(fdVar);
                }
                return 0;
            case 17:
                te0Var.f410714w = aVar3.i(iIntValue);
                return 0;
            case 18:
                te0Var.f410715x = aVar3.g(iIntValue);
                return 0;
            case 19:
                te0Var.f410716y = aVar3.c(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    r95 r95Var3 = new r95();
                    if (bArr3 != null && bArr3.length > 0) {
                        r95Var3.parseFrom(bArr3);
                    }
                    te0Var.f410717z = r95Var3;
                }
                return 0;
            case 21:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    s16 s16Var3 = new s16();
                    if (bArr4 != null && bArr4.length > 0) {
                        s16Var3.parseFrom(bArr4);
                    }
                    te0Var.A = s16Var3;
                }
                return 0;
            case 22:
                te0Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                te0Var.C = aVar3.i(iIntValue);
                return 0;
            case 24:
                te0Var.D.add(aVar3.k(iIntValue));
                return 0;
            case 25:
                te0Var.E = aVar3.d(iIntValue);
                return 0;
            case 26:
                te0Var.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                te0Var.G = aVar3.g(iIntValue);
                return 0;
            case 28:
                te0Var.H = aVar3.g(iIntValue);
                return 0;
            case 29:
                te0Var.I = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
