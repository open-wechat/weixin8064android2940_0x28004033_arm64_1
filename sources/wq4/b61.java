package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b61 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f395323d;

    /* renamed from: e, reason: collision with root package name */
    public rq0 f395324e;

    /* renamed from: f, reason: collision with root package name */
    public int f395325f;

    /* renamed from: g, reason: collision with root package name */
    public int f395326g;

    /* renamed from: h, reason: collision with root package name */
    public long f395327h;

    /* renamed from: i, reason: collision with root package name */
    public long f395328i;

    /* renamed from: m, reason: collision with root package name */
    public bt2 f395329m;

    /* renamed from: n, reason: collision with root package name */
    public long f395330n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b61)) {
            return false;
        }
        b61 b61Var = (b61) fVar;
        return oy0.f.a(this.BaseRequest, b61Var.BaseRequest) && oy0.f.a(this.f395323d, b61Var.f395323d) && oy0.f.a(this.f395324e, b61Var.f395324e) && oy0.f.a(Integer.valueOf(this.f395325f), Integer.valueOf(b61Var.f395325f)) && oy0.f.a(Integer.valueOf(this.f395326g), Integer.valueOf(b61Var.f395326g)) && oy0.f.a(Long.valueOf(this.f395327h), Long.valueOf(b61Var.f395327h)) && oy0.f.a(Long.valueOf(this.f395328i), Long.valueOf(b61Var.f395328i)) && oy0.f.a(this.f395329m, b61Var.f395329m) && oy0.f.a(Long.valueOf(this.f395330n), Long.valueOf(b61Var.f395330n));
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
            String str = this.f395323d;
            if (str != null) {
                aVar.j(2, str);
            }
            rq0 rq0Var = this.f395324e;
            if (rq0Var != null) {
                aVar.i(3, rq0Var.computeSize());
                this.f395324e.writeFields(aVar);
            }
            aVar.e(4, this.f395325f);
            aVar.e(5, this.f395326g);
            aVar.h(62, this.f395327h);
            aVar.h(72, this.f395328i);
            bt2 bt2Var = this.f395329m;
            if (bt2Var != null) {
                aVar.i(8, bt2Var.computeSize());
                this.f395329m.writeFields(aVar);
            }
            aVar.h(9, this.f395330n);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f395323d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            rq0 rq0Var2 = this.f395324e;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(3, rq0Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f395325f) + gl5.a.e(5, this.f395326g) + gl5.a.h(62, this.f395327h) + gl5.a.h(72, this.f395328i);
            bt2 bt2Var2 = this.f395329m;
            if (bt2Var2 != null) {
                iE += gl5.a.i(8, bt2Var2.computeSize());
            }
            return iE + gl5.a.h(9, this.f395330n);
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
        b61 b61Var = (b61) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                b61Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            b61Var.f395323d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                rq0 rq0Var3 = new rq0();
                if (bArr2 != null && bArr2.length > 0) {
                    rq0Var3.parseFrom(bArr2);
                }
                b61Var.f395324e = rq0Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            b61Var.f395325f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            b61Var.f395326g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 8) {
            if (iIntValue == 9) {
                b61Var.f395330n = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue == 62) {
                b61Var.f395327h = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 72) {
                return -1;
            }
            b61Var.f395328i = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            bt2 bt2Var3 = new bt2();
            if (bArr3 != null && bArr3.length > 0) {
                bt2Var3.parseFrom(bArr3);
            }
            b61Var.f395329m = bt2Var3;
        }
        return 0;
    }
}
