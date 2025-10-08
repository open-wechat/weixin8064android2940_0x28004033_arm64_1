package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bs4 f410027d;

    /* renamed from: e, reason: collision with root package name */
    public v74 f410028e;

    /* renamed from: f, reason: collision with root package name */
    public int f410029f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sm6)) {
            return false;
        }
        sm6 sm6Var = (sm6) fVar;
        return oy0.f.a(this.f410027d, sm6Var.f410027d) && oy0.f.a(this.f410028e, sm6Var.f410028e) && oy0.f.a(Integer.valueOf(this.f410029f), Integer.valueOf(sm6Var.f410029f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bs4 bs4Var = this.f410027d;
            if (bs4Var != null) {
                aVar.i(1, bs4Var.computeSize());
                this.f410027d.writeFields(aVar);
            }
            v74 v74Var = this.f410028e;
            if (v74Var != null) {
                aVar.i(2, v74Var.computeSize());
                this.f410028e.writeFields(aVar);
            }
            aVar.e(3, this.f410029f);
            return 0;
        }
        if (i16 == 1) {
            bs4 bs4Var2 = this.f410027d;
            int i17 = bs4Var2 != null ? 0 + gl5.a.i(1, bs4Var2.computeSize()) : 0;
            v74 v74Var2 = this.f410028e;
            if (v74Var2 != null) {
                i17 += gl5.a.i(2, v74Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f410029f);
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
        sm6 sm6Var = (sm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                bs4 bs4Var3 = new bs4();
                if (bArr != null && bArr.length > 0) {
                    bs4Var3.parseFrom(bArr);
                }
                sm6Var.f410027d = bs4Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            sm6Var.f410029f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            v74 v74Var3 = new v74();
            if (bArr2 != null && bArr2.length > 0) {
                v74Var3.parseFrom(bArr2);
            }
            sm6Var.f410028e = v74Var3;
        }
        return 0;
    }
}
