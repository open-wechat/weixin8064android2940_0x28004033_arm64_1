package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k93 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402989d;

    /* renamed from: e, reason: collision with root package name */
    public int f402990e;

    /* renamed from: f, reason: collision with root package name */
    public double f402991f;

    /* renamed from: g, reason: collision with root package name */
    public double f402992g;

    /* renamed from: h, reason: collision with root package name */
    public int f402993h;

    /* renamed from: i, reason: collision with root package name */
    public int f402994i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k93)) {
            return false;
        }
        k93 k93Var = (k93) fVar;
        return oy0.f.a(this.BaseRequest, k93Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f402989d), Integer.valueOf(k93Var.f402989d)) && oy0.f.a(Integer.valueOf(this.f402990e), Integer.valueOf(k93Var.f402990e)) && oy0.f.a(Double.valueOf(this.f402991f), Double.valueOf(k93Var.f402991f)) && oy0.f.a(Double.valueOf(this.f402992g), Double.valueOf(k93Var.f402992g)) && oy0.f.a(Integer.valueOf(this.f402993h), Integer.valueOf(k93Var.f402993h)) && oy0.f.a(Integer.valueOf(this.f402994i), Integer.valueOf(k93Var.f402994i));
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
            aVar.e(2, this.f402989d);
            aVar.e(3, this.f402990e);
            aVar.c(4, this.f402991f);
            aVar.c(5, this.f402992g);
            aVar.e(6, this.f402993h);
            aVar.e(7, this.f402994i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402989d) + gl5.a.e(3, this.f402990e) + gl5.a.c(4, this.f402991f) + gl5.a.c(5, this.f402992g) + gl5.a.e(6, this.f402993h) + gl5.a.e(7, this.f402994i);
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
        k93 k93Var = (k93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    k93Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                k93Var.f402989d = aVar3.g(iIntValue);
                return 0;
            case 3:
                k93Var.f402990e = aVar3.g(iIntValue);
                return 0;
            case 4:
                k93Var.f402991f = aVar3.e(iIntValue);
                return 0;
            case 5:
                k93Var.f402992g = aVar3.e(iIntValue);
                return 0;
            case 6:
                k93Var.f402993h = aVar3.g(iIntValue);
                return 0;
            case 7:
                k93Var.f402994i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
