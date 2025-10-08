package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wc4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413287d;

    /* renamed from: e, reason: collision with root package name */
    public vc4 f413288e;

    /* renamed from: f, reason: collision with root package name */
    public int f413289f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wc4)) {
            return false;
        }
        wc4 wc4Var = (wc4) fVar;
        return oy0.f.a(Integer.valueOf(this.f413287d), Integer.valueOf(wc4Var.f413287d)) && oy0.f.a(this.f413288e, wc4Var.f413288e) && oy0.f.a(Integer.valueOf(this.f413289f), Integer.valueOf(wc4Var.f413289f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413287d);
            vc4 vc4Var = this.f413288e;
            if (vc4Var != null) {
                aVar.i(2, vc4Var.computeSize());
                this.f413288e.writeFields(aVar);
            }
            aVar.e(3, this.f413289f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413287d) + 0;
            vc4 vc4Var2 = this.f413288e;
            if (vc4Var2 != null) {
                iE += gl5.a.i(2, vc4Var2.computeSize());
            }
            return iE + gl5.a.e(3, this.f413289f);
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
        wc4 wc4Var = (wc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wc4Var.f413287d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            wc4Var.f413289f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            vc4 vc4Var3 = new vc4();
            if (bArr != null && bArr.length > 0) {
                vc4Var3.parseFrom(bArr);
            }
            wc4Var.f413288e = vc4Var3;
        }
        return 0;
    }
}
