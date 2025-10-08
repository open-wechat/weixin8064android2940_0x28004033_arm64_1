package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xb0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414180d;

    /* renamed from: e, reason: collision with root package name */
    public int f414181e;

    /* renamed from: f, reason: collision with root package name */
    public int f414182f;

    /* renamed from: g, reason: collision with root package name */
    public int f414183g;

    /* renamed from: h, reason: collision with root package name */
    public int f414184h;

    /* renamed from: i, reason: collision with root package name */
    public long f414185i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xb0)) {
            return false;
        }
        xb0 xb0Var = (xb0) fVar;
        return oy0.f.a(this.BaseRequest, xb0Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f414180d), Integer.valueOf(xb0Var.f414180d)) && oy0.f.a(Integer.valueOf(this.f414181e), Integer.valueOf(xb0Var.f414181e)) && oy0.f.a(Integer.valueOf(this.f414182f), Integer.valueOf(xb0Var.f414182f)) && oy0.f.a(Integer.valueOf(this.f414183g), Integer.valueOf(xb0Var.f414183g)) && oy0.f.a(Integer.valueOf(this.f414184h), Integer.valueOf(xb0Var.f414184h)) && oy0.f.a(Long.valueOf(this.f414185i), Long.valueOf(xb0Var.f414185i));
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
            aVar.e(2, this.f414180d);
            aVar.e(3, this.f414181e);
            aVar.e(4, this.f414182f);
            aVar.e(5, this.f414183g);
            aVar.e(6, this.f414184h);
            aVar.h(7, this.f414185i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414180d) + gl5.a.e(3, this.f414181e) + gl5.a.e(4, this.f414182f) + gl5.a.e(5, this.f414183g) + gl5.a.e(6, this.f414184h) + gl5.a.h(7, this.f414185i);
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
        xb0 xb0Var = (xb0) objArr[1];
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
                    xb0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                xb0Var.f414180d = aVar3.g(iIntValue);
                return 0;
            case 3:
                xb0Var.f414181e = aVar3.g(iIntValue);
                return 0;
            case 4:
                xb0Var.f414182f = aVar3.g(iIntValue);
                return 0;
            case 5:
                xb0Var.f414183g = aVar3.g(iIntValue);
                return 0;
            case 6:
                xb0Var.f414184h = aVar3.g(iIntValue);
                return 0;
            case 7:
                xb0Var.f414185i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
