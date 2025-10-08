package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n73 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405451d;

    /* renamed from: e, reason: collision with root package name */
    public int f405452e;

    /* renamed from: f, reason: collision with root package name */
    public tl3 f405453f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n73)) {
            return false;
        }
        n73 n73Var = (n73) fVar;
        return oy0.f.a(Integer.valueOf(this.f405451d), Integer.valueOf(n73Var.f405451d)) && oy0.f.a(Integer.valueOf(this.f405452e), Integer.valueOf(n73Var.f405452e)) && oy0.f.a(this.f405453f, n73Var.f405453f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405451d);
            aVar.e(2, this.f405452e);
            tl3 tl3Var = this.f405453f;
            if (tl3Var != null) {
                aVar.i(3, tl3Var.computeSize());
                this.f405453f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405451d) + 0 + gl5.a.e(2, this.f405452e);
            tl3 tl3Var2 = this.f405453f;
            return tl3Var2 != null ? iE + gl5.a.i(3, tl3Var2.computeSize()) : iE;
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
        n73 n73Var = (n73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n73Var.f405451d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            n73Var.f405452e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            tl3 tl3Var3 = new tl3();
            if (bArr != null && bArr.length > 0) {
                tl3Var3.parseFrom(bArr);
            }
            n73Var.f405453f = tl3Var3;
        }
        return 0;
    }
}
