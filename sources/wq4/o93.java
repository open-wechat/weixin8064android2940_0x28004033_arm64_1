package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o93 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406382d;

    /* renamed from: e, reason: collision with root package name */
    public int f406383e;

    /* renamed from: f, reason: collision with root package name */
    public double f406384f;

    /* renamed from: g, reason: collision with root package name */
    public double f406385g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o93)) {
            return false;
        }
        o93 o93Var = (o93) fVar;
        return oy0.f.a(this.BaseRequest, o93Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f406382d), Integer.valueOf(o93Var.f406382d)) && oy0.f.a(Integer.valueOf(this.f406383e), Integer.valueOf(o93Var.f406383e)) && oy0.f.a(Double.valueOf(this.f406384f), Double.valueOf(o93Var.f406384f)) && oy0.f.a(Double.valueOf(this.f406385g), Double.valueOf(o93Var.f406385g));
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
            aVar.e(2, this.f406382d);
            aVar.e(3, this.f406383e);
            aVar.c(4, this.f406384f);
            aVar.c(5, this.f406385g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406382d) + gl5.a.e(3, this.f406383e) + gl5.a.c(4, this.f406384f) + gl5.a.c(5, this.f406385g);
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
        o93 o93Var = (o93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                o93Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            o93Var.f406382d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o93Var.f406383e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            o93Var.f406384f = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        o93Var.f406385g = aVar3.e(iIntValue);
        return 0;
    }
}
