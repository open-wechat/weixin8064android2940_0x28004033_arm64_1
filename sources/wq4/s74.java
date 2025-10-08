package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class s74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public t74 f409664d;

    /* renamed from: e */
    public r74 f409665e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s74)) {
            return false;
        }
        s74 s74Var = (s74) fVar;
        return oy0.f.a(this.f409664d, s74Var.f409664d) && oy0.f.a(this.f409665e, s74Var.f409665e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t74 t74Var = this.f409664d;
            if (t74Var != null) {
                aVar.i(1, t74Var.computeSize());
                this.f409664d.writeFields(aVar);
            }
            r74 r74Var = this.f409665e;
            if (r74Var != null) {
                aVar.i(2, r74Var.computeSize());
                this.f409665e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            t74 t74Var2 = this.f409664d;
            int i17 = t74Var2 != null ? 0 + gl5.a.i(1, t74Var2.computeSize()) : 0;
            r74 r74Var2 = this.f409665e;
            return r74Var2 != null ? i17 + gl5.a.i(2, r74Var2.computeSize()) : i17;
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
        s74 s74Var = (s74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                t74 t74Var3 = new t74();
                if (bArr != null && bArr.length > 0) {
                    t74Var3.parseFrom(bArr);
                }
                s74Var.f409664d = t74Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            r74 r74Var3 = new r74();
            if (bArr2 != null && bArr2.length > 0) {
                r74Var3.parseFrom(bArr2);
            }
            s74Var.f409665e = r74Var3;
        }
        return 0;
    }
}
