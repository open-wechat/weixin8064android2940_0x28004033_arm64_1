package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zj0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f416053d;

    /* renamed from: e, reason: collision with root package name */
    public int f416054e;

    /* renamed from: f, reason: collision with root package name */
    public int f416055f;

    /* renamed from: g, reason: collision with root package name */
    public int f416056g;

    /* renamed from: h, reason: collision with root package name */
    public double f416057h;

    /* renamed from: i, reason: collision with root package name */
    public double f416058i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zj0)) {
            return false;
        }
        zj0 zj0Var = (zj0) fVar;
        return oy0.f.a(this.BaseRequest, zj0Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f416053d), Integer.valueOf(zj0Var.f416053d)) && oy0.f.a(Integer.valueOf(this.f416054e), Integer.valueOf(zj0Var.f416054e)) && oy0.f.a(Integer.valueOf(this.f416055f), Integer.valueOf(zj0Var.f416055f)) && oy0.f.a(Integer.valueOf(this.f416056g), Integer.valueOf(zj0Var.f416056g)) && oy0.f.a(Double.valueOf(this.f416057h), Double.valueOf(zj0Var.f416057h)) && oy0.f.a(Double.valueOf(this.f416058i), Double.valueOf(zj0Var.f416058i));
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
            aVar.e(2, this.f416053d);
            aVar.e(3, this.f416054e);
            aVar.e(4, this.f416055f);
            aVar.e(5, this.f416056g);
            aVar.c(6, this.f416057h);
            aVar.c(7, this.f416058i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f416053d) + gl5.a.e(3, this.f416054e) + gl5.a.e(4, this.f416055f) + gl5.a.e(5, this.f416056g) + gl5.a.c(6, this.f416057h) + gl5.a.c(7, this.f416058i);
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
        zj0 zj0Var = (zj0) objArr[1];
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
                    zj0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                zj0Var.f416053d = aVar3.g(iIntValue);
                return 0;
            case 3:
                zj0Var.f416054e = aVar3.g(iIntValue);
                return 0;
            case 4:
                zj0Var.f416055f = aVar3.g(iIntValue);
                return 0;
            case 5:
                zj0Var.f416056g = aVar3.g(iIntValue);
                return 0;
            case 6:
                zj0Var.f416057h = aVar3.e(iIntValue);
                return 0;
            case 7:
                zj0Var.f416058i = aVar3.e(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
