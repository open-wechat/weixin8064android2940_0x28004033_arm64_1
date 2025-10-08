package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class va0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f412365d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f412366e;

    /* renamed from: f, reason: collision with root package name */
    public String f412367f;

    /* renamed from: g, reason: collision with root package name */
    public String f412368g;

    /* renamed from: h, reason: collision with root package name */
    public String f412369h;

    /* renamed from: i, reason: collision with root package name */
    public int f412370i;

    /* renamed from: m, reason: collision with root package name */
    public int f412371m;

    /* renamed from: n, reason: collision with root package name */
    public ya0 f412372n;

    /* renamed from: o, reason: collision with root package name */
    public xa0 f412373o;

    /* renamed from: p, reason: collision with root package name */
    public bp3 f412374p;

    /* renamed from: q, reason: collision with root package name */
    public za0 f412375q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof va0)) {
            return false;
        }
        va0 va0Var = (va0) fVar;
        return oy0.f.a(this.f412365d, va0Var.f412365d) && oy0.f.a(this.f412366e, va0Var.f412366e) && oy0.f.a(this.f412367f, va0Var.f412367f) && oy0.f.a(this.f412368g, va0Var.f412368g) && oy0.f.a(this.f412369h, va0Var.f412369h) && oy0.f.a(Integer.valueOf(this.f412370i), Integer.valueOf(va0Var.f412370i)) && oy0.f.a(Integer.valueOf(this.f412371m), Integer.valueOf(va0Var.f412371m)) && oy0.f.a(this.f412372n, va0Var.f412372n) && oy0.f.a(this.f412373o, va0Var.f412373o) && oy0.f.a(this.f412374p, va0Var.f412374p) && oy0.f.a(this.f412375q, va0Var.f412375q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412365d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f412366e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412367f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412368g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412369h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f412370i);
            aVar.e(7, this.f412371m);
            ya0 ya0Var = this.f412372n;
            if (ya0Var != null) {
                aVar.i(8, ya0Var.computeSize());
                this.f412372n.writeFields(aVar);
            }
            xa0 xa0Var = this.f412373o;
            if (xa0Var != null) {
                aVar.i(9, xa0Var.computeSize());
                this.f412373o.writeFields(aVar);
            }
            bp3 bp3Var = this.f412374p;
            if (bp3Var != null) {
                aVar.i(10, bp3Var.computeSize());
                this.f412374p.writeFields(aVar);
            }
            za0 za0Var = this.f412375q;
            if (za0Var != null) {
                aVar.i(11, za0Var.computeSize());
                this.f412375q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str5 = this.f412366e;
            if (str5 != null) {
                iG += gl5.a.j(2, str5);
            }
            String str6 = this.f412367f;
            if (str6 != null) {
                iG += gl5.a.j(3, str6);
            }
            String str7 = this.f412368g;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            String str8 = this.f412369h;
            if (str8 != null) {
                iG += gl5.a.j(5, str8);
            }
            int iE = iG + gl5.a.e(6, this.f412370i) + gl5.a.e(7, this.f412371m);
            ya0 ya0Var2 = this.f412372n;
            if (ya0Var2 != null) {
                iE += gl5.a.i(8, ya0Var2.computeSize());
            }
            xa0 xa0Var2 = this.f412373o;
            if (xa0Var2 != null) {
                iE += gl5.a.i(9, xa0Var2.computeSize());
            }
            bp3 bp3Var2 = this.f412374p;
            if (bp3Var2 != null) {
                iE += gl5.a.i(10, bp3Var2.computeSize());
            }
            za0 za0Var2 = this.f412375q;
            return za0Var2 != null ? iE + gl5.a.i(11, za0Var2.computeSize()) : iE;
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
        va0 va0Var = (va0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    wa0 wa0Var = new wa0();
                    if (bArr2 != null && bArr2.length > 0) {
                        wa0Var.parseFrom(bArr2);
                    }
                    va0Var.f412365d.add(wa0Var);
                }
                return 0;
            case 2:
                va0Var.f412366e = aVar3.k(iIntValue);
                return 0;
            case 3:
                va0Var.f412367f = aVar3.k(iIntValue);
                return 0;
            case 4:
                va0Var.f412368g = aVar3.k(iIntValue);
                return 0;
            case 5:
                va0Var.f412369h = aVar3.k(iIntValue);
                return 0;
            case 6:
                va0Var.f412370i = aVar3.g(iIntValue);
                return 0;
            case 7:
                va0Var.f412371m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ya0 ya0Var3 = new ya0();
                    if (bArr3 != null && bArr3.length > 0) {
                        ya0Var3.parseFrom(bArr3);
                    }
                    va0Var.f412372n = ya0Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    xa0 xa0Var3 = new xa0();
                    if (bArr4 != null && bArr4.length > 0) {
                        xa0Var3.parseFrom(bArr4);
                    }
                    va0Var.f412373o = xa0Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    bp3 bp3Var3 = new bp3();
                    if (bArr5 != null && bArr5.length > 0) {
                        bp3Var3.parseFrom(bArr5);
                    }
                    va0Var.f412374p = bp3Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    za0 za0Var3 = new za0();
                    if (bArr6 != null && bArr6.length > 0) {
                        za0Var3.parseFrom(bArr6);
                    }
                    va0Var.f412375q = za0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
