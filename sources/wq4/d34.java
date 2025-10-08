package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397034d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397035e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f397036f;

    /* renamed from: g, reason: collision with root package name */
    public ic f397037g;

    /* renamed from: h, reason: collision with root package name */
    public String f397038h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f397039i;

    /* renamed from: m, reason: collision with root package name */
    public int f397040m;

    /* renamed from: n, reason: collision with root package name */
    public String f397041n;

    /* renamed from: o, reason: collision with root package name */
    public int f397042o;

    /* renamed from: p, reason: collision with root package name */
    public g96 f397043p;

    /* renamed from: q, reason: collision with root package name */
    public x30 f397044q;

    /* renamed from: r, reason: collision with root package name */
    public String f397045r;

    /* renamed from: s, reason: collision with root package name */
    public String f397046s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d34)) {
            return false;
        }
        d34 d34Var = (d34) fVar;
        return oy0.f.a(this.f397034d, d34Var.f397034d) && oy0.f.a(this.f397035e, d34Var.f397035e) && oy0.f.a(Boolean.valueOf(this.f397036f), Boolean.valueOf(d34Var.f397036f)) && oy0.f.a(this.f397037g, d34Var.f397037g) && oy0.f.a(this.f397038h, d34Var.f397038h) && oy0.f.a(Boolean.valueOf(this.f397039i), Boolean.valueOf(d34Var.f397039i)) && oy0.f.a(Integer.valueOf(this.f397040m), Integer.valueOf(d34Var.f397040m)) && oy0.f.a(this.f397041n, d34Var.f397041n) && oy0.f.a(Integer.valueOf(this.f397042o), Integer.valueOf(d34Var.f397042o)) && oy0.f.a(this.f397043p, d34Var.f397043p) && oy0.f.a(this.f397044q, d34Var.f397044q) && oy0.f.a(this.f397045r, d34Var.f397045r) && oy0.f.a(this.f397046s, d34Var.f397046s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397035e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397034d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f397036f);
            ic icVar = this.f397037g;
            if (icVar != null) {
                aVar.i(4, icVar.computeSize());
                this.f397037g.writeFields(aVar);
            }
            String str2 = this.f397038h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.a(6, this.f397039i);
            aVar.e(7, this.f397040m);
            String str3 = this.f397041n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f397042o);
            g96 g96Var = this.f397043p;
            if (g96Var != null) {
                aVar.i(10, g96Var.computeSize());
                this.f397043p.writeFields(aVar);
            }
            x30 x30Var = this.f397044q;
            if (x30Var != null) {
                aVar.i(11, x30Var.computeSize());
                this.f397044q.writeFields(aVar);
            }
            String str4 = this.f397045r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f397046s;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f397034d;
            int iJ = (str6 != null ? gl5.a.j(1, str6) + 0 : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f397036f);
            ic icVar2 = this.f397037g;
            if (icVar2 != null) {
                iJ += gl5.a.i(4, icVar2.computeSize());
            }
            String str7 = this.f397038h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            int iA = iJ + gl5.a.a(6, this.f397039i) + gl5.a.e(7, this.f397040m);
            String str8 = this.f397041n;
            if (str8 != null) {
                iA += gl5.a.j(8, str8);
            }
            int iE = iA + gl5.a.e(9, this.f397042o);
            g96 g96Var2 = this.f397043p;
            if (g96Var2 != null) {
                iE += gl5.a.i(10, g96Var2.computeSize());
            }
            x30 x30Var2 = this.f397044q;
            if (x30Var2 != null) {
                iE += gl5.a.i(11, x30Var2.computeSize());
            }
            String str9 = this.f397045r;
            if (str9 != null) {
                iE += gl5.a.j(12, str9);
            }
            String str10 = this.f397046s;
            return str10 != null ? iE + gl5.a.j(13, str10) : iE;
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
        d34 d34Var = (d34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d34Var.f397034d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ys ysVar = new ys();
                    if (bArr2 != null && bArr2.length > 0) {
                        ysVar.parseFrom(bArr2);
                    }
                    d34Var.f397035e.add(ysVar);
                }
                return 0;
            case 3:
                d34Var.f397036f = aVar3.c(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ic icVar3 = new ic();
                    if (bArr3 != null && bArr3.length > 0) {
                        icVar3.parseFrom(bArr3);
                    }
                    d34Var.f397037g = icVar3;
                }
                return 0;
            case 5:
                d34Var.f397038h = aVar3.k(iIntValue);
                return 0;
            case 6:
                d34Var.f397039i = aVar3.c(iIntValue);
                return 0;
            case 7:
                d34Var.f397040m = aVar3.g(iIntValue);
                return 0;
            case 8:
                d34Var.f397041n = aVar3.k(iIntValue);
                return 0;
            case 9:
                d34Var.f397042o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    g96 g96Var3 = new g96();
                    if (bArr4 != null && bArr4.length > 0) {
                        g96Var3.parseFrom(bArr4);
                    }
                    d34Var.f397043p = g96Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    x30 x30Var3 = new x30();
                    if (bArr5 != null && bArr5.length > 0) {
                        x30Var3.parseFrom(bArr5);
                    }
                    d34Var.f397044q = x30Var3;
                }
                return 0;
            case 12:
                d34Var.f397045r = aVar3.k(iIntValue);
                return 0;
            case 13:
                d34Var.f397046s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
