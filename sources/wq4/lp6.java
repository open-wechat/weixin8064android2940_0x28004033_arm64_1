package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class lp6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404304d;

    /* renamed from: e, reason: collision with root package name */
    public long f404305e;

    /* renamed from: f, reason: collision with root package name */
    public int f404306f;

    /* renamed from: g, reason: collision with root package name */
    public int f404307g;

    /* renamed from: h, reason: collision with root package name */
    public int f404308h;

    /* renamed from: i, reason: collision with root package name */
    public int f404309i;

    /* renamed from: m, reason: collision with root package name */
    public int f404310m;

    /* renamed from: n, reason: collision with root package name */
    public int f404311n;

    /* renamed from: o, reason: collision with root package name */
    public nh5 f404312o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lp6)) {
            return false;
        }
        lp6 lp6Var = (lp6) fVar;
        return oy0.f.a(this.BaseRequest, lp6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f404304d), Integer.valueOf(lp6Var.f404304d)) && oy0.f.a(Long.valueOf(this.f404305e), Long.valueOf(lp6Var.f404305e)) && oy0.f.a(Integer.valueOf(this.f404306f), Integer.valueOf(lp6Var.f404306f)) && oy0.f.a(Integer.valueOf(this.f404307g), Integer.valueOf(lp6Var.f404307g)) && oy0.f.a(Integer.valueOf(this.f404308h), Integer.valueOf(lp6Var.f404308h)) && oy0.f.a(Integer.valueOf(this.f404309i), Integer.valueOf(lp6Var.f404309i)) && oy0.f.a(Integer.valueOf(this.f404310m), Integer.valueOf(lp6Var.f404310m)) && oy0.f.a(Integer.valueOf(this.f404311n), Integer.valueOf(lp6Var.f404311n)) && oy0.f.a(this.f404312o, lp6Var.f404312o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f404304d);
            aVar.h(3, this.f404305e);
            aVar.e(4, this.f404306f);
            aVar.e(5, this.f404307g);
            aVar.e(6, this.f404308h);
            aVar.e(7, this.f404309i);
            aVar.e(8, this.f404310m);
            aVar.e(9, this.f404311n);
            nh5 nh5Var = this.f404312o;
            if (nh5Var != null) {
                aVar.i(10, nh5Var.computeSize());
                this.f404312o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404304d) + gl5.a.h(3, this.f404305e) + gl5.a.e(4, this.f404306f) + gl5.a.e(5, this.f404307g) + gl5.a.e(6, this.f404308h) + gl5.a.e(7, this.f404309i) + gl5.a.e(8, this.f404310m) + gl5.a.e(9, this.f404311n);
            nh5 nh5Var2 = this.f404312o;
            return nh5Var2 != null ? i17 + gl5.a.i(10, nh5Var2.computeSize()) : i17;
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
        lp6 lp6Var = (lp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    lp6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                lp6Var.f404304d = aVar3.g(iIntValue);
                return 0;
            case 3:
                lp6Var.f404305e = aVar3.i(iIntValue);
                return 0;
            case 4:
                lp6Var.f404306f = aVar3.g(iIntValue);
                return 0;
            case 5:
                lp6Var.f404307g = aVar3.g(iIntValue);
                return 0;
            case 6:
                lp6Var.f404308h = aVar3.g(iIntValue);
                return 0;
            case 7:
                lp6Var.f404309i = aVar3.g(iIntValue);
                return 0;
            case 8:
                lp6Var.f404310m = aVar3.g(iIntValue);
                return 0;
            case 9:
                lp6Var.f404311n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    lp6Var.f404312o = nh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
