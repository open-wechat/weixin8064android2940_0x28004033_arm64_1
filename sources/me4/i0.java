package me4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public u0 f304528d;

    /* renamed from: e, reason: collision with root package name */
    public String f304529e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(this.f304528d, i0Var.f304528d) && oy0.f.a(this.f304529e, i0Var.f304529e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u0 u0Var = this.f304528d;
            if (u0Var != null) {
                aVar.i(1, u0Var.computeSize());
                this.f304528d.writeFields(aVar);
            }
            String str = this.f304529e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            u0 u0Var2 = this.f304528d;
            int i17 = u0Var2 != null ? 0 + gl5.a.i(1, u0Var2.computeSize()) : 0;
            String str2 = this.f304529e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            i0Var.f304529e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            u0 u0Var3 = new u0();
            if (bArr != null && bArr.length > 0) {
                u0Var3.parseFrom(bArr);
            }
            i0Var.f304528d = u0Var3;
        }
        return 0;
    }
}
