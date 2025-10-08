package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gy5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400387d;

    /* renamed from: e, reason: collision with root package name */
    public String f400388e;

    /* renamed from: f, reason: collision with root package name */
    public long f400389f;

    /* renamed from: g, reason: collision with root package name */
    public int f400390g;

    /* renamed from: h, reason: collision with root package name */
    public long f400391h;

    /* renamed from: i, reason: collision with root package name */
    public int f400392i;

    /* renamed from: m, reason: collision with root package name */
    public int f400393m;

    /* renamed from: n, reason: collision with root package name */
    public int f400394n;

    /* renamed from: o, reason: collision with root package name */
    public int f400395o;

    /* renamed from: p, reason: collision with root package name */
    public int f400396p;

    /* renamed from: q, reason: collision with root package name */
    public int f400397q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gy5)) {
            return false;
        }
        gy5 gy5Var = (gy5) fVar;
        return oy0.f.a(this.BaseRequest, gy5Var.BaseRequest) && oy0.f.a(this.f400387d, gy5Var.f400387d) && oy0.f.a(this.f400388e, gy5Var.f400388e) && oy0.f.a(Long.valueOf(this.f400389f), Long.valueOf(gy5Var.f400389f)) && oy0.f.a(Integer.valueOf(this.f400390g), Integer.valueOf(gy5Var.f400390g)) && oy0.f.a(Long.valueOf(this.f400391h), Long.valueOf(gy5Var.f400391h)) && oy0.f.a(Integer.valueOf(this.f400392i), Integer.valueOf(gy5Var.f400392i)) && oy0.f.a(Integer.valueOf(this.f400393m), Integer.valueOf(gy5Var.f400393m)) && oy0.f.a(Integer.valueOf(this.f400394n), Integer.valueOf(gy5Var.f400394n)) && oy0.f.a(Integer.valueOf(this.f400395o), Integer.valueOf(gy5Var.f400395o)) && oy0.f.a(Integer.valueOf(this.f400396p), Integer.valueOf(gy5Var.f400396p)) && oy0.f.a(Integer.valueOf(this.f400397q), Integer.valueOf(gy5Var.f400397q));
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
            String str = this.f400387d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400388e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f400389f);
            aVar.e(5, this.f400390g);
            aVar.h(6, this.f400391h);
            aVar.e(7, this.f400392i);
            aVar.e(8, this.f400393m);
            aVar.e(9, this.f400394n);
            aVar.e(10, this.f400395o);
            aVar.e(11, this.f400396p);
            aVar.e(12, this.f400397q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f400387d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f400388e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.h(4, this.f400389f) + gl5.a.e(5, this.f400390g) + gl5.a.h(6, this.f400391h) + gl5.a.e(7, this.f400392i) + gl5.a.e(8, this.f400393m) + gl5.a.e(9, this.f400394n) + gl5.a.e(10, this.f400395o) + gl5.a.e(11, this.f400396p) + gl5.a.e(12, this.f400397q);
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
        gy5 gy5Var = (gy5) objArr[1];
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
                    gy5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gy5Var.f400387d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gy5Var.f400388e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gy5Var.f400389f = aVar3.i(iIntValue);
                return 0;
            case 5:
                gy5Var.f400390g = aVar3.g(iIntValue);
                return 0;
            case 6:
                gy5Var.f400391h = aVar3.i(iIntValue);
                return 0;
            case 7:
                gy5Var.f400392i = aVar3.g(iIntValue);
                return 0;
            case 8:
                gy5Var.f400393m = aVar3.g(iIntValue);
                return 0;
            case 9:
                gy5Var.f400394n = aVar3.g(iIntValue);
                return 0;
            case 10:
                gy5Var.f400395o = aVar3.g(iIntValue);
                return 0;
            case 11:
                gy5Var.f400396p = aVar3.g(iIntValue);
                return 0;
            case 12:
                gy5Var.f400397q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
