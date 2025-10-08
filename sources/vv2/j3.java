package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public u5 f386531d;

    /* renamed from: e, reason: collision with root package name */
    public g4 f386532e;

    /* renamed from: f, reason: collision with root package name */
    public j0 f386533f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) fVar;
        return oy0.f.a(this.f386531d, j3Var.f386531d) && oy0.f.a(this.f386532e, j3Var.f386532e) && oy0.f.a(this.f386533f, j3Var.f386533f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u5 u5Var = this.f386531d;
            if (u5Var != null) {
                aVar.i(1, u5Var.computeSize());
                this.f386531d.writeFields(aVar);
            }
            g4 g4Var = this.f386532e;
            if (g4Var != null) {
                aVar.i(2, g4Var.computeSize());
                this.f386532e.writeFields(aVar);
            }
            j0 j0Var = this.f386533f;
            if (j0Var != null) {
                aVar.i(3, j0Var.computeSize());
                this.f386533f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            u5 u5Var2 = this.f386531d;
            int i17 = u5Var2 != null ? 0 + gl5.a.i(1, u5Var2.computeSize()) : 0;
            g4 g4Var2 = this.f386532e;
            if (g4Var2 != null) {
                i17 += gl5.a.i(2, g4Var2.computeSize());
            }
            j0 j0Var2 = this.f386533f;
            return j0Var2 != null ? i17 + gl5.a.i(3, j0Var2.computeSize()) : i17;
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
        j3 j3Var = (j3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                u5 u5Var3 = new u5();
                if (bArr != null && bArr.length > 0) {
                    u5Var3.parseFrom(bArr);
                }
                j3Var.f386531d = u5Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                g4 g4Var3 = new g4();
                if (bArr2 != null && bArr2.length > 0) {
                    g4Var3.parseFrom(bArr2);
                }
                j3Var.f386532e = g4Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            j0 j0Var3 = new j0();
            if (bArr3 != null && bArr3.length > 0) {
                j0Var3.parseFrom(bArr3);
            }
            j3Var.f386533f = j0Var3;
        }
        return 0;
    }
}
