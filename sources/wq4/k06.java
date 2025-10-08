package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public fz2 f402795d;

    /* renamed from: e, reason: collision with root package name */
    public fz2 f402796e;

    /* renamed from: f, reason: collision with root package name */
    public long f402797f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k06)) {
            return false;
        }
        k06 k06Var = (k06) fVar;
        return oy0.f.a(this.f402795d, k06Var.f402795d) && oy0.f.a(this.f402796e, k06Var.f402796e) && oy0.f.a(Long.valueOf(this.f402797f), Long.valueOf(k06Var.f402797f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fz2 fz2Var = this.f402795d;
            if (fz2Var != null) {
                aVar.i(1, fz2Var.computeSize());
                this.f402795d.writeFields(aVar);
            }
            fz2 fz2Var2 = this.f402796e;
            if (fz2Var2 != null) {
                aVar.i(2, fz2Var2.computeSize());
                this.f402796e.writeFields(aVar);
            }
            aVar.h(3, this.f402797f);
            return 0;
        }
        if (i16 == 1) {
            fz2 fz2Var3 = this.f402795d;
            int i17 = fz2Var3 != null ? 0 + gl5.a.i(1, fz2Var3.computeSize()) : 0;
            fz2 fz2Var4 = this.f402796e;
            if (fz2Var4 != null) {
                i17 += gl5.a.i(2, fz2Var4.computeSize());
            }
            return i17 + gl5.a.h(3, this.f402797f);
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
        k06 k06Var = (k06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                fz2 fz2Var5 = new fz2();
                if (bArr != null && bArr.length > 0) {
                    fz2Var5.parseFrom(bArr);
                }
                k06Var.f402795d = fz2Var5;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            k06Var.f402797f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            fz2 fz2Var6 = new fz2();
            if (bArr2 != null && bArr2.length > 0) {
                fz2Var6.parseFrom(bArr2);
            }
            k06Var.f402796e = fz2Var6;
        }
        return 0;
    }
}
