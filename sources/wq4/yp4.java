package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class yp4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f415394d;

    /* renamed from: e, reason: collision with root package name */
    public String f415395e;

    /* renamed from: f, reason: collision with root package name */
    public jk0 f415396f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yp4)) {
            return false;
        }
        yp4 yp4Var = (yp4) fVar;
        return oy0.f.a(Boolean.valueOf(this.f415394d), Boolean.valueOf(yp4Var.f415394d)) && oy0.f.a(this.f415395e, yp4Var.f415395e) && oy0.f.a(this.f415396f, yp4Var.f415396f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f415394d);
            String str = this.f415395e;
            if (str != null) {
                aVar.j(2, str);
            }
            jk0 jk0Var = this.f415396f;
            if (jk0Var != null) {
                aVar.i(3, jk0Var.computeSize());
                this.f415396f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f415394d) + 0;
            String str2 = this.f415395e;
            if (str2 != null) {
                iA += gl5.a.j(2, str2);
            }
            jk0 jk0Var2 = this.f415396f;
            return jk0Var2 != null ? iA + gl5.a.i(3, jk0Var2.computeSize()) : iA;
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
        yp4 yp4Var = (yp4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yp4Var.f415394d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yp4Var.f415395e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jk0 jk0Var3 = new jk0();
            if (bArr != null && bArr.length > 0) {
                jk0Var3.parseFrom(bArr);
            }
            yp4Var.f415396f = jk0Var3;
        }
        return 0;
    }
}
