package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class gr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public t95 f400228d;

    /* renamed from: e, reason: collision with root package name */
    public int f400229e;

    /* renamed from: f, reason: collision with root package name */
    public int f400230f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gr4)) {
            return false;
        }
        gr4 gr4Var = (gr4) fVar;
        return oy0.f.a(this.f400228d, gr4Var.f400228d) && oy0.f.a(Integer.valueOf(this.f400229e), Integer.valueOf(gr4Var.f400229e)) && oy0.f.a(Integer.valueOf(this.f400230f), Integer.valueOf(gr4Var.f400230f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t95 t95Var = this.f400228d;
            if (t95Var != null) {
                aVar.i(1, t95Var.computeSize());
                this.f400228d.writeFields(aVar);
            }
            aVar.e(2, this.f400229e);
            aVar.e(3, this.f400230f);
            return 0;
        }
        if (i16 == 1) {
            t95 t95Var2 = this.f400228d;
            return (t95Var2 != null ? 0 + gl5.a.i(1, t95Var2.computeSize()) : 0) + gl5.a.e(2, this.f400229e) + gl5.a.e(3, this.f400230f);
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
        gr4 gr4Var = (gr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                gr4Var.f400229e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            gr4Var.f400230f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            t95 t95Var3 = new t95();
            if (bArr != null && bArr.length > 0) {
                t95Var3.parseFrom(bArr);
            }
            gr4Var.f400228d = t95Var3;
        }
        return 0;
    }
}
