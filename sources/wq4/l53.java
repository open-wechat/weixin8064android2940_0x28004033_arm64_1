package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l53 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403750d;

    /* renamed from: e, reason: collision with root package name */
    public String f403751e;

    /* renamed from: f, reason: collision with root package name */
    public String f403752f;

    /* renamed from: g, reason: collision with root package name */
    public int f403753g;

    /* renamed from: h, reason: collision with root package name */
    public int f403754h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f403755i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f403756m;

    /* renamed from: n, reason: collision with root package name */
    public af5 f403757n;

    /* renamed from: o, reason: collision with root package name */
    public String f403758o;

    /* renamed from: p, reason: collision with root package name */
    public String f403759p;

    /* renamed from: q, reason: collision with root package name */
    public int f403760q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l53)) {
            return false;
        }
        l53 l53Var = (l53) fVar;
        return oy0.f.a(Integer.valueOf(this.f403750d), Integer.valueOf(l53Var.f403750d)) && oy0.f.a(this.f403751e, l53Var.f403751e) && oy0.f.a(this.f403752f, l53Var.f403752f) && oy0.f.a(Integer.valueOf(this.f403753g), Integer.valueOf(l53Var.f403753g)) && oy0.f.a(Integer.valueOf(this.f403754h), Integer.valueOf(l53Var.f403754h)) && oy0.f.a(Boolean.valueOf(this.f403755i), Boolean.valueOf(l53Var.f403755i)) && oy0.f.a(Boolean.valueOf(this.f403756m), Boolean.valueOf(l53Var.f403756m)) && oy0.f.a(this.f403757n, l53Var.f403757n) && oy0.f.a(this.f403758o, l53Var.f403758o) && oy0.f.a(this.f403759p, l53Var.f403759p) && oy0.f.a(Integer.valueOf(this.f403760q), Integer.valueOf(l53Var.f403760q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403750d);
            String str = this.f403751e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403752f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f403753g);
            aVar.e(5, this.f403754h);
            aVar.a(6, this.f403755i);
            aVar.a(7, this.f403756m);
            af5 af5Var = this.f403757n;
            if (af5Var != null) {
                aVar.i(20, af5Var.computeSize());
                this.f403757n.writeFields(aVar);
            }
            String str3 = this.f403758o;
            if (str3 != null) {
                aVar.j(21, str3);
            }
            String str4 = this.f403759p;
            if (str4 != null) {
                aVar.j(22, str4);
            }
            aVar.e(23, this.f403760q);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403750d) + 0;
            String str5 = this.f403751e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f403752f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            int iE2 = iE + gl5.a.e(4, this.f403753g) + gl5.a.e(5, this.f403754h) + gl5.a.a(6, this.f403755i) + gl5.a.a(7, this.f403756m);
            af5 af5Var2 = this.f403757n;
            if (af5Var2 != null) {
                iE2 += gl5.a.i(20, af5Var2.computeSize());
            }
            String str7 = this.f403758o;
            if (str7 != null) {
                iE2 += gl5.a.j(21, str7);
            }
            String str8 = this.f403759p;
            if (str8 != null) {
                iE2 += gl5.a.j(22, str8);
            }
            return iE2 + gl5.a.e(23, this.f403760q);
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
        l53 l53Var = (l53) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l53Var.f403750d = aVar3.g(iIntValue);
                return 0;
            case 2:
                l53Var.f403751e = aVar3.k(iIntValue);
                return 0;
            case 3:
                l53Var.f403752f = aVar3.k(iIntValue);
                return 0;
            case 4:
                l53Var.f403753g = aVar3.g(iIntValue);
                return 0;
            case 5:
                l53Var.f403754h = aVar3.g(iIntValue);
                return 0;
            case 6:
                l53Var.f403755i = aVar3.c(iIntValue);
                return 0;
            case 7:
                l53Var.f403756m = aVar3.c(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 20:
                        LinkedList linkedListJ = aVar3.j(iIntValue);
                        int size = linkedListJ.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            byte[] bArr = (byte[]) linkedListJ.get(i17);
                            af5 af5Var3 = new af5();
                            if (bArr != null && bArr.length > 0) {
                                af5Var3.parseFrom(bArr);
                            }
                            l53Var.f403757n = af5Var3;
                        }
                        return 0;
                    case 21:
                        l53Var.f403758o = aVar3.k(iIntValue);
                        return 0;
                    case 22:
                        l53Var.f403759p = aVar3.k(iIntValue);
                        return 0;
                    case 23:
                        l53Var.f403760q = aVar3.g(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
