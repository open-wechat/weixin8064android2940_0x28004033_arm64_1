package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386882d;

    /* renamed from: e, reason: collision with root package name */
    public String f386883e;

    /* renamed from: f, reason: collision with root package name */
    public r3 f386884f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x2)) {
            return false;
        }
        x2 x2Var = (x2) fVar;
        return oy0.f.a(Integer.valueOf(this.f386882d), Integer.valueOf(x2Var.f386882d)) && oy0.f.a(this.f386883e, x2Var.f386883e) && oy0.f.a(this.f386884f, x2Var.f386884f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386882d);
            String str = this.f386883e;
            if (str != null) {
                aVar.j(2, str);
            }
            r3 r3Var = this.f386884f;
            if (r3Var != null) {
                aVar.i(3, r3Var.computeSize());
                this.f386884f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386882d) + 0;
            String str2 = this.f386883e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            r3 r3Var2 = this.f386884f;
            return r3Var2 != null ? iE + gl5.a.i(3, r3Var2.computeSize()) : iE;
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
        x2 x2Var = (x2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            x2Var.f386882d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            x2Var.f386883e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            r3 r3Var3 = new r3();
            if (bArr != null && bArr.length > 0) {
                r3Var3.parseFrom(bArr);
            }
            x2Var.f386884f = r3Var3;
        }
        return 0;
    }
}
