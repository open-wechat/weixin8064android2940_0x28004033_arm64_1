package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gd4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public tl3 f399833d;

    /* renamed from: e, reason: collision with root package name */
    public ul3 f399834e;

    /* renamed from: f, reason: collision with root package name */
    public int f399835f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gd4)) {
            return false;
        }
        gd4 gd4Var = (gd4) fVar;
        return oy0.f.a(this.f399833d, gd4Var.f399833d) && oy0.f.a(this.f399834e, gd4Var.f399834e) && oy0.f.a(Integer.valueOf(this.f399835f), Integer.valueOf(gd4Var.f399835f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            tl3 tl3Var = this.f399833d;
            if (tl3Var != null) {
                aVar.i(1, tl3Var.computeSize());
                this.f399833d.writeFields(aVar);
            }
            ul3 ul3Var = this.f399834e;
            if (ul3Var != null) {
                aVar.i(2, ul3Var.computeSize());
                this.f399834e.writeFields(aVar);
            }
            aVar.e(3, this.f399835f);
            return 0;
        }
        if (i16 == 1) {
            tl3 tl3Var2 = this.f399833d;
            int i17 = tl3Var2 != null ? 0 + gl5.a.i(1, tl3Var2.computeSize()) : 0;
            ul3 ul3Var2 = this.f399834e;
            if (ul3Var2 != null) {
                i17 += gl5.a.i(2, ul3Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f399835f);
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
        gd4 gd4Var = (gd4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                tl3 tl3Var3 = new tl3();
                if (bArr != null && bArr.length > 0) {
                    tl3Var3.parseFrom(bArr);
                }
                gd4Var.f399833d = tl3Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            gd4Var.f399835f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ul3 ul3Var3 = new ul3();
            if (bArr2 != null && bArr2.length > 0) {
                ul3Var3.parseFrom(bArr2);
            }
            gd4Var.f399834e = ul3Var3;
        }
        return 0;
    }
}
