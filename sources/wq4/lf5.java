package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class lf5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404023d;

    /* renamed from: e, reason: collision with root package name */
    public rf5 f404024e;

    /* renamed from: f, reason: collision with root package name */
    public qf5 f404025f;

    /* renamed from: g, reason: collision with root package name */
    public int f404026g;

    /* renamed from: h, reason: collision with root package name */
    public int f404027h;

    /* renamed from: i, reason: collision with root package name */
    public String f404028i;

    /* renamed from: m, reason: collision with root package name */
    public int f404029m;

    /* renamed from: n, reason: collision with root package name */
    public int f404030n;

    /* renamed from: o, reason: collision with root package name */
    public int f404031o;

    /* renamed from: p, reason: collision with root package name */
    public int f404032p;

    /* renamed from: q, reason: collision with root package name */
    public int f404033q;

    /* renamed from: r, reason: collision with root package name */
    public int f404034r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lf5)) {
            return false;
        }
        lf5 lf5Var = (lf5) fVar;
        return oy0.f.a(Integer.valueOf(this.f404023d), Integer.valueOf(lf5Var.f404023d)) && oy0.f.a(this.f404024e, lf5Var.f404024e) && oy0.f.a(this.f404025f, lf5Var.f404025f) && oy0.f.a(Integer.valueOf(this.f404026g), Integer.valueOf(lf5Var.f404026g)) && oy0.f.a(Integer.valueOf(this.f404027h), Integer.valueOf(lf5Var.f404027h)) && oy0.f.a(this.f404028i, lf5Var.f404028i) && oy0.f.a(Integer.valueOf(this.f404029m), Integer.valueOf(lf5Var.f404029m)) && oy0.f.a(Integer.valueOf(this.f404030n), Integer.valueOf(lf5Var.f404030n)) && oy0.f.a(Integer.valueOf(this.f404031o), Integer.valueOf(lf5Var.f404031o)) && oy0.f.a(Integer.valueOf(this.f404032p), Integer.valueOf(lf5Var.f404032p)) && oy0.f.a(Integer.valueOf(this.f404033q), Integer.valueOf(lf5Var.f404033q)) && oy0.f.a(Integer.valueOf(this.f404034r), Integer.valueOf(lf5Var.f404034r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404023d);
            rf5 rf5Var = this.f404024e;
            if (rf5Var != null) {
                aVar.i(2, rf5Var.computeSize());
                this.f404024e.writeFields(aVar);
            }
            qf5 qf5Var = this.f404025f;
            if (qf5Var != null) {
                aVar.i(3, qf5Var.computeSize());
                this.f404025f.writeFields(aVar);
            }
            aVar.e(4, this.f404026g);
            aVar.e(5, this.f404027h);
            String str = this.f404028i;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f404029m);
            aVar.e(8, this.f404030n);
            aVar.e(9, this.f404031o);
            aVar.e(10, this.f404032p);
            aVar.e(11, this.f404033q);
            aVar.e(12, this.f404034r);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404023d) + 0;
            rf5 rf5Var2 = this.f404024e;
            if (rf5Var2 != null) {
                iE += gl5.a.i(2, rf5Var2.computeSize());
            }
            qf5 qf5Var2 = this.f404025f;
            if (qf5Var2 != null) {
                iE += gl5.a.i(3, qf5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f404026g) + gl5.a.e(5, this.f404027h);
            String str2 = this.f404028i;
            if (str2 != null) {
                iE2 += gl5.a.j(6, str2);
            }
            return iE2 + gl5.a.e(7, this.f404029m) + gl5.a.e(8, this.f404030n) + gl5.a.e(9, this.f404031o) + gl5.a.e(10, this.f404032p) + gl5.a.e(11, this.f404033q) + gl5.a.e(12, this.f404034r);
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
        lf5 lf5Var = (lf5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lf5Var.f404023d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    rf5 rf5Var3 = new rf5();
                    if (bArr != null && bArr.length > 0) {
                        rf5Var3.parseFrom(bArr);
                    }
                    lf5Var.f404024e = rf5Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    qf5 qf5Var3 = new qf5();
                    if (bArr2 != null && bArr2.length > 0) {
                        qf5Var3.parseFrom(bArr2);
                    }
                    lf5Var.f404025f = qf5Var3;
                }
                return 0;
            case 4:
                lf5Var.f404026g = aVar3.g(iIntValue);
                return 0;
            case 5:
                lf5Var.f404027h = aVar3.g(iIntValue);
                return 0;
            case 6:
                lf5Var.f404028i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lf5Var.f404029m = aVar3.g(iIntValue);
                return 0;
            case 8:
                lf5Var.f404030n = aVar3.g(iIntValue);
                return 0;
            case 9:
                lf5Var.f404031o = aVar3.g(iIntValue);
                return 0;
            case 10:
                lf5Var.f404032p = aVar3.g(iIntValue);
                return 0;
            case 11:
                lf5Var.f404033q = aVar3.g(iIntValue);
                return 0;
            case 12:
                lf5Var.f404034r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
