package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class p9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public r9 f407189d;

    /* renamed from: e, reason: collision with root package name */
    public q9 f407190e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407191f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p9)) {
            return false;
        }
        p9 p9Var = (p9) fVar;
        return oy0.f.a(this.f407189d, p9Var.f407189d) && oy0.f.a(this.f407190e, p9Var.f407190e) && oy0.f.a(this.f407191f, p9Var.f407191f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            r9 r9Var = this.f407189d;
            if (r9Var != null) {
                aVar.i(1, r9Var.computeSize());
                this.f407189d.writeFields(aVar);
            }
            q9 q9Var = this.f407190e;
            if (q9Var != null) {
                aVar.i(2, q9Var.computeSize());
                this.f407190e.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f407191f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            r9 r9Var2 = this.f407189d;
            int i17 = r9Var2 != null ? 0 + gl5.a.i(1, r9Var2.computeSize()) : 0;
            q9 q9Var2 = this.f407190e;
            if (q9Var2 != null) {
                i17 += gl5.a.i(2, q9Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f407191f;
            return gVar2 != null ? i17 + gl5.a.b(3, gVar2) : i17;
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
        p9 p9Var = (p9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                r9 r9Var3 = new r9();
                if (bArr != null && bArr.length > 0) {
                    r9Var3.parseFrom(bArr);
                }
                p9Var.f407189d = r9Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            p9Var.f407191f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            q9 q9Var3 = new q9();
            if (bArr2 != null && bArr2.length > 0) {
                q9Var3.parseFrom(bArr2);
            }
            p9Var.f407190e = q9Var3;
        }
        return 0;
    }
}
