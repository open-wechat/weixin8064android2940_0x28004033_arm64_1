package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ap extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394968d;

    /* renamed from: e, reason: collision with root package name */
    public String f394969e;

    /* renamed from: f, reason: collision with root package name */
    public String f394970f;

    /* renamed from: g, reason: collision with root package name */
    public String f394971g;

    /* renamed from: h, reason: collision with root package name */
    public String f394972h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394973i;

    /* renamed from: m, reason: collision with root package name */
    public String f394974m;

    /* renamed from: n, reason: collision with root package name */
    public bp f394975n;

    /* renamed from: o, reason: collision with root package name */
    public zo f394976o;

    /* renamed from: p, reason: collision with root package name */
    public cp f394977p;

    /* renamed from: q, reason: collision with root package name */
    public wo f394978q;

    /* renamed from: r, reason: collision with root package name */
    public xo f394979r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ap)) {
            return false;
        }
        ap apVar = (ap) fVar;
        return oy0.f.a(Integer.valueOf(this.f394968d), Integer.valueOf(apVar.f394968d)) && oy0.f.a(this.f394969e, apVar.f394969e) && oy0.f.a(this.f394970f, apVar.f394970f) && oy0.f.a(this.f394971g, apVar.f394971g) && oy0.f.a(this.f394972h, apVar.f394972h) && oy0.f.a(this.f394973i, apVar.f394973i) && oy0.f.a(this.f394974m, apVar.f394974m) && oy0.f.a(this.f394975n, apVar.f394975n) && oy0.f.a(this.f394976o, apVar.f394976o) && oy0.f.a(this.f394977p, apVar.f394977p) && oy0.f.a(this.f394978q, apVar.f394978q) && oy0.f.a(this.f394979r, apVar.f394979r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394968d);
            String str = this.f394969e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394970f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f394971g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f394972h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f394973i;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            String str5 = this.f394974m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            bp bpVar = this.f394975n;
            if (bpVar != null) {
                aVar.i(101, bpVar.computeSize());
                this.f394975n.writeFields(aVar);
            }
            zo zoVar = this.f394976o;
            if (zoVar != null) {
                aVar.i(102, zoVar.computeSize());
                this.f394976o.writeFields(aVar);
            }
            cp cpVar = this.f394977p;
            if (cpVar != null) {
                aVar.i(103, cpVar.computeSize());
                this.f394977p.writeFields(aVar);
            }
            wo woVar = this.f394978q;
            if (woVar != null) {
                aVar.i(104, woVar.computeSize());
                this.f394978q.writeFields(aVar);
            }
            xo xoVar = this.f394979r;
            if (xoVar != null) {
                aVar.i(107, xoVar.computeSize());
                this.f394979r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394968d) + 0;
            String str6 = this.f394969e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f394970f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f394971g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f394972h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f394973i;
            if (gVar2 != null) {
                iE += gl5.a.b(6, gVar2);
            }
            String str10 = this.f394974m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            bp bpVar2 = this.f394975n;
            if (bpVar2 != null) {
                iE += gl5.a.i(101, bpVar2.computeSize());
            }
            zo zoVar2 = this.f394976o;
            if (zoVar2 != null) {
                iE += gl5.a.i(102, zoVar2.computeSize());
            }
            cp cpVar2 = this.f394977p;
            if (cpVar2 != null) {
                iE += gl5.a.i(103, cpVar2.computeSize());
            }
            wo woVar2 = this.f394978q;
            if (woVar2 != null) {
                iE += gl5.a.i(104, woVar2.computeSize());
            }
            xo xoVar2 = this.f394979r;
            return xoVar2 != null ? iE + gl5.a.i(107, xoVar2.computeSize()) : iE;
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
        ap apVar = (ap) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 107) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                xo xoVar3 = new xo();
                if (bArr != null && bArr.length > 0) {
                    xoVar3.parseFrom(bArr);
                }
                apVar.f394979r = xoVar3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 1:
                apVar.f394968d = aVar3.g(iIntValue);
                return 0;
            case 2:
                apVar.f394969e = aVar3.k(iIntValue);
                return 0;
            case 3:
                apVar.f394970f = aVar3.k(iIntValue);
                return 0;
            case 4:
                apVar.f394971g = aVar3.k(iIntValue);
                return 0;
            case 5:
                apVar.f394972h = aVar3.k(iIntValue);
                return 0;
            case 6:
                apVar.f394973i = aVar3.d(iIntValue);
                return 0;
            case 7:
                apVar.f394974m = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                            bp bpVar3 = new bp();
                            if (bArr2 != null && bArr2.length > 0) {
                                bpVar3.parseFrom(bArr2);
                            }
                            apVar.f394975n = bpVar3;
                        }
                        return 0;
                    case 102:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                            zo zoVar3 = new zo();
                            if (bArr3 != null && bArr3.length > 0) {
                                zoVar3.parseFrom(bArr3);
                            }
                            apVar.f394976o = zoVar3;
                        }
                        return 0;
                    case 103:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i26 = 0; i26 < size4; i26++) {
                            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                            cp cpVar3 = new cp();
                            if (bArr4 != null && bArr4.length > 0) {
                                cpVar3.parseFrom(bArr4);
                            }
                            apVar.f394977p = cpVar3;
                        }
                        return 0;
                    case 104:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i27 = 0; i27 < size5; i27++) {
                            byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                            wo woVar3 = new wo();
                            if (bArr5 != null && bArr5.length > 0) {
                                woVar3.parseFrom(bArr5);
                            }
                            apVar.f394978q = woVar3;
                        }
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
