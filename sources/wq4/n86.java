package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405512d;

    /* renamed from: e, reason: collision with root package name */
    public cl3 f405513e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n86)) {
            return false;
        }
        n86 n86Var = (n86) fVar;
        return oy0.f.a(this.f405512d, n86Var.f405512d) && oy0.f.a(this.f405513e, n86Var.f405513e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405512d;
            if (str != null) {
                aVar.j(1, str);
            }
            cl3 cl3Var = this.f405513e;
            if (cl3Var != null) {
                aVar.i(2, cl3Var.computeSize());
                this.f405513e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f405512d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            cl3 cl3Var2 = this.f405513e;
            return cl3Var2 != null ? iJ + gl5.a.i(2, cl3Var2.computeSize()) : iJ;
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
        n86 n86Var = (n86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n86Var.f405512d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            cl3 cl3Var3 = new cl3();
            if (bArr != null && bArr.length > 0) {
                cl3Var3.parseFrom(bArr);
            }
            n86Var.f405513e = cl3Var3;
        }
        return 0;
    }
}
