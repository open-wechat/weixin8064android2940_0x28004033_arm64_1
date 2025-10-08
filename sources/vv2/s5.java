package vv2;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class s5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f386773d;

    /* renamed from: e, reason: collision with root package name */
    public long f386774e;

    /* renamed from: f, reason: collision with root package name */
    public l5 f386775f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s5)) {
            return false;
        }
        s5 s5Var = (s5) fVar;
        return oy0.f.a(Long.valueOf(this.f386773d), Long.valueOf(s5Var.f386773d)) && oy0.f.a(Long.valueOf(this.f386774e), Long.valueOf(s5Var.f386774e)) && oy0.f.a(this.f386775f, s5Var.f386775f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f386773d);
            aVar.h(2, this.f386774e);
            l5 l5Var = this.f386775f;
            if (l5Var != null) {
                aVar.i(3, l5Var.computeSize());
                this.f386775f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f386773d) + 0 + gl5.a.h(2, this.f386774e);
            l5 l5Var2 = this.f386775f;
            return l5Var2 != null ? iH + gl5.a.i(3, l5Var2.computeSize()) : iH;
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
        s5 s5Var = (s5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s5Var.f386773d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s5Var.f386774e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            l5 l5Var3 = new l5();
            if (bArr != null && bArr.length > 0) {
                l5Var3.parseFrom(bArr);
            }
            s5Var.f386775f = l5Var3;
        }
        return 0;
    }
}
