package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386699d;

    /* renamed from: e, reason: collision with root package name */
    public String f386700e;

    /* renamed from: f, reason: collision with root package name */
    public g3 f386701f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q3)) {
            return false;
        }
        q3 q3Var = (q3) fVar;
        return oy0.f.a(Integer.valueOf(this.f386699d), Integer.valueOf(q3Var.f386699d)) && oy0.f.a(this.f386700e, q3Var.f386700e) && oy0.f.a(this.f386701f, q3Var.f386701f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386699d);
            String str = this.f386700e;
            if (str != null) {
                aVar.j(2, str);
            }
            g3 g3Var = this.f386701f;
            if (g3Var != null) {
                aVar.i(3, g3Var.computeSize());
                this.f386701f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386699d) + 0;
            String str2 = this.f386700e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            g3 g3Var2 = this.f386701f;
            return g3Var2 != null ? iE + gl5.a.i(3, g3Var2.computeSize()) : iE;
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
        q3 q3Var = (q3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            q3Var.f386699d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            q3Var.f386700e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            g3 g3Var3 = new g3();
            if (bArr != null && bArr.length > 0) {
                g3Var3.parseFrom(bArr);
            }
            q3Var.f386701f = g3Var3;
        }
        return 0;
    }
}
