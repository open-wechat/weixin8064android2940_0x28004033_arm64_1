package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class uh6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public double f411634d;

    /* renamed from: e, reason: collision with root package name */
    public double f411635e;

    /* renamed from: f, reason: collision with root package name */
    public double f411636f;

    /* renamed from: g, reason: collision with root package name */
    public double f411637g;

    /* renamed from: h, reason: collision with root package name */
    public double f411638h;

    /* renamed from: i, reason: collision with root package name */
    public int f411639i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uh6)) {
            return false;
        }
        uh6 uh6Var = (uh6) fVar;
        return oy0.f.a(this.BaseRequest, uh6Var.BaseRequest) && oy0.f.a(Double.valueOf(this.f411634d), Double.valueOf(uh6Var.f411634d)) && oy0.f.a(Double.valueOf(this.f411635e), Double.valueOf(uh6Var.f411635e)) && oy0.f.a(Double.valueOf(this.f411636f), Double.valueOf(uh6Var.f411636f)) && oy0.f.a(Double.valueOf(this.f411637g), Double.valueOf(uh6Var.f411637g)) && oy0.f.a(Double.valueOf(this.f411638h), Double.valueOf(uh6Var.f411638h)) && oy0.f.a(Integer.valueOf(this.f411639i), Integer.valueOf(uh6Var.f411639i));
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
            aVar.c(2, this.f411634d);
            aVar.c(3, this.f411635e);
            aVar.c(4, this.f411636f);
            aVar.c(5, this.f411637g);
            aVar.c(6, this.f411638h);
            aVar.e(7, this.f411639i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.c(2, this.f411634d) + gl5.a.c(3, this.f411635e) + gl5.a.c(4, this.f411636f) + gl5.a.c(5, this.f411637g) + gl5.a.c(6, this.f411638h) + gl5.a.e(7, this.f411639i);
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
        uh6 uh6Var = (uh6) objArr[1];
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
                    uh6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                uh6Var.f411634d = aVar3.e(iIntValue);
                return 0;
            case 3:
                uh6Var.f411635e = aVar3.e(iIntValue);
                return 0;
            case 4:
                uh6Var.f411636f = aVar3.e(iIntValue);
                return 0;
            case 5:
                uh6Var.f411637g = aVar3.e(iIntValue);
                return 0;
            case 6:
                uh6Var.f411638h = aVar3.e(iIntValue);
                return 0;
            case 7:
                uh6Var.f411639i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
