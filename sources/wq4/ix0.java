package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ix0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401934d;

    /* renamed from: e, reason: collision with root package name */
    public String f401935e;

    /* renamed from: f, reason: collision with root package name */
    public String f401936f;

    /* renamed from: g, reason: collision with root package name */
    public String f401937g;

    /* renamed from: h, reason: collision with root package name */
    public int f401938h;

    /* renamed from: i, reason: collision with root package name */
    public int f401939i;

    /* renamed from: m, reason: collision with root package name */
    public String f401940m;

    /* renamed from: n, reason: collision with root package name */
    public int f401941n;

    /* renamed from: o, reason: collision with root package name */
    public int f401942o;

    /* renamed from: p, reason: collision with root package name */
    public int f401943p;

    /* renamed from: q, reason: collision with root package name */
    public int f401944q;

    /* renamed from: r, reason: collision with root package name */
    public int f401945r;

    /* renamed from: s, reason: collision with root package name */
    public rg2 f401946s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f401947t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public l61 f401948u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ix0)) {
            return false;
        }
        ix0 ix0Var = (ix0) fVar;
        return oy0.f.a(this.f401934d, ix0Var.f401934d) && oy0.f.a(this.f401935e, ix0Var.f401935e) && oy0.f.a(this.f401936f, ix0Var.f401936f) && oy0.f.a(this.f401937g, ix0Var.f401937g) && oy0.f.a(Integer.valueOf(this.f401938h), Integer.valueOf(ix0Var.f401938h)) && oy0.f.a(Integer.valueOf(this.f401939i), Integer.valueOf(ix0Var.f401939i)) && oy0.f.a(this.f401940m, ix0Var.f401940m) && oy0.f.a(Integer.valueOf(this.f401941n), Integer.valueOf(ix0Var.f401941n)) && oy0.f.a(Integer.valueOf(this.f401942o), Integer.valueOf(ix0Var.f401942o)) && oy0.f.a(Integer.valueOf(this.f401943p), Integer.valueOf(ix0Var.f401943p)) && oy0.f.a(Integer.valueOf(this.f401944q), Integer.valueOf(ix0Var.f401944q)) && oy0.f.a(Integer.valueOf(this.f401945r), Integer.valueOf(ix0Var.f401945r)) && oy0.f.a(this.f401946s, ix0Var.f401946s) && oy0.f.a(this.f401947t, ix0Var.f401947t) && oy0.f.a(this.f401948u, ix0Var.f401948u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401947t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401934d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401935e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401936f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401937g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f401938h);
            aVar.e(6, this.f401939i);
            String str5 = this.f401940m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f401941n);
            aVar.e(9, this.f401942o);
            aVar.e(10, this.f401943p);
            aVar.e(11, this.f401944q);
            aVar.e(12, this.f401945r);
            rg2 rg2Var = this.f401946s;
            if (rg2Var != null) {
                aVar.i(13, rg2Var.computeSize());
                this.f401946s.writeFields(aVar);
            }
            aVar.g(14, 8, linkedList);
            l61 l61Var = this.f401948u;
            if (l61Var != null) {
                aVar.i(15, l61Var.computeSize());
                this.f401948u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f401934d;
            int iJ = str6 != null ? gl5.a.j(1, str6) + 0 : 0;
            String str7 = this.f401935e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f401936f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f401937g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f401938h) + gl5.a.e(6, this.f401939i);
            String str10 = this.f401940m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f401941n) + gl5.a.e(9, this.f401942o) + gl5.a.e(10, this.f401943p) + gl5.a.e(11, this.f401944q) + gl5.a.e(12, this.f401945r);
            rg2 rg2Var2 = this.f401946s;
            if (rg2Var2 != null) {
                iE2 += gl5.a.i(13, rg2Var2.computeSize());
            }
            int iG = iE2 + gl5.a.g(14, 8, linkedList);
            l61 l61Var2 = this.f401948u;
            return l61Var2 != null ? iG + gl5.a.i(15, l61Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        ix0 ix0Var = (ix0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ix0Var.f401934d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ix0Var.f401935e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ix0Var.f401936f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ix0Var.f401937g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ix0Var.f401938h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ix0Var.f401939i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ix0Var.f401940m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ix0Var.f401941n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ix0Var.f401942o = aVar3.g(iIntValue);
                return 0;
            case 10:
                ix0Var.f401943p = aVar3.g(iIntValue);
                return 0;
            case 11:
                ix0Var.f401944q = aVar3.g(iIntValue);
                return 0;
            case 12:
                ix0Var.f401945r = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    rg2 rg2Var3 = new rg2();
                    if (bArr2 != null && bArr2.length > 0) {
                        rg2Var3.parseFrom(bArr2);
                    }
                    ix0Var.f401946s = rg2Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    p61 p61Var = new p61();
                    if (bArr3 != null && bArr3.length > 0) {
                        p61Var.parseFrom(bArr3);
                    }
                    ix0Var.f401947t.add(p61Var);
                }
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    l61 l61Var3 = new l61();
                    if (bArr4 != null && bArr4.length > 0) {
                        l61Var3.parseFrom(bArr4);
                    }
                    ix0Var.f401948u = l61Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
