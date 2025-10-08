package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f404751d;

    /* renamed from: e, reason: collision with root package name */
    public int f404752e;

    /* renamed from: f, reason: collision with root package name */
    public long f404753f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m80)) {
            return false;
        }
        m80 m80Var = (m80) fVar;
        return oy0.f.a(this.f404751d, m80Var.f404751d) && oy0.f.a(Integer.valueOf(this.f404752e), Integer.valueOf(m80Var.f404752e)) && oy0.f.a(Long.valueOf(this.f404753f), Long.valueOf(m80Var.f404753f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f404751d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f404751d.writeFields(aVar);
            }
            aVar.e(2, this.f404752e);
            aVar.h(3, this.f404753f);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var2 = this.f404751d;
            return (oh5Var2 != null ? 0 + gl5.a.i(1, oh5Var2.computeSize()) : 0) + gl5.a.e(2, this.f404752e) + gl5.a.h(3, this.f404753f);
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
        m80 m80Var = (m80) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                m80Var.f404752e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            m80Var.f404753f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var3 = new oh5();
            if (bArr != null && bArr.length > 0) {
                oh5Var3.b(bArr);
            }
            m80Var.f404751d = oh5Var3;
        }
        return 0;
    }
}
