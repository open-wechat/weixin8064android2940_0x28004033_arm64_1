package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class r64 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408791d;

    /* renamed from: e, reason: collision with root package name */
    public float f408792e;

    /* renamed from: f, reason: collision with root package name */
    public float f408793f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f408794g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public long f408795h;

    /* renamed from: i, reason: collision with root package name */
    public long f408796i;

    /* renamed from: m, reason: collision with root package name */
    public long f408797m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f408798n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r64)) {
            return false;
        }
        r64 r64Var = (r64) fVar;
        return oy0.f.a(this.BaseRequest, r64Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f408791d), Integer.valueOf(r64Var.f408791d)) && oy0.f.a(Float.valueOf(this.f408792e), Float.valueOf(r64Var.f408792e)) && oy0.f.a(Float.valueOf(this.f408793f), Float.valueOf(r64Var.f408793f)) && oy0.f.a(this.f408794g, r64Var.f408794g) && oy0.f.a(Long.valueOf(this.f408795h), Long.valueOf(r64Var.f408795h)) && oy0.f.a(Long.valueOf(this.f408796i), Long.valueOf(r64Var.f408796i)) && oy0.f.a(Long.valueOf(this.f408797m), Long.valueOf(r64Var.f408797m)) && oy0.f.a(this.f408798n, r64Var.f408798n);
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
            aVar.e(2, this.f408791d);
            aVar.d(3, this.f408792e);
            aVar.d(4, this.f408793f);
            aVar.g(5, 6, this.f408794g);
            aVar.h(6, this.f408795h);
            aVar.h(7, this.f408796i);
            aVar.h(8, this.f408797m);
            com.tencent.mm.protobuf.g gVar = this.f408798n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408791d) + gl5.a.d(3, this.f408792e) + gl5.a.d(4, this.f408793f) + gl5.a.g(5, 6, this.f408794g) + gl5.a.h(6, this.f408795h) + gl5.a.h(7, this.f408796i) + gl5.a.h(8, this.f408797m);
            com.tencent.mm.protobuf.g gVar2 = this.f408798n;
            return gVar2 != null ? i17 + gl5.a.b(9, gVar2) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408794g.clear();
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
        r64 r64Var = (r64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    r64Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                r64Var.f408791d = aVar3.g(iIntValue);
                return 0;
            case 3:
                r64Var.f408792e = aVar3.f(iIntValue);
                return 0;
            case 4:
                r64Var.f408793f = aVar3.f(iIntValue);
                return 0;
            case 5:
                r64Var.f408794g.add(aVar3.d(iIntValue));
                return 0;
            case 6:
                r64Var.f408795h = aVar3.i(iIntValue);
                return 0;
            case 7:
                r64Var.f408796i = aVar3.i(iIntValue);
                return 0;
            case 8:
                r64Var.f408797m = aVar3.i(iIntValue);
                return 0;
            case 9:
                r64Var.f408798n = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
