package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s27 f399601d;

    /* renamed from: e, reason: collision with root package name */
    public int f399602e;

    /* renamed from: f, reason: collision with root package name */
    public int f399603f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g37)) {
            return false;
        }
        g37 g37Var = (g37) fVar;
        return oy0.f.a(this.f399601d, g37Var.f399601d) && oy0.f.a(Integer.valueOf(this.f399602e), Integer.valueOf(g37Var.f399602e)) && oy0.f.a(Integer.valueOf(this.f399603f), Integer.valueOf(g37Var.f399603f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s27 s27Var = this.f399601d;
            if (s27Var != null) {
                aVar.i(1, s27Var.computeSize());
                this.f399601d.writeFields(aVar);
            }
            aVar.e(2, this.f399602e);
            aVar.e(3, this.f399603f);
            return 0;
        }
        if (i16 == 1) {
            s27 s27Var2 = this.f399601d;
            return (s27Var2 != null ? 0 + gl5.a.i(1, s27Var2.computeSize()) : 0) + gl5.a.e(2, this.f399602e) + gl5.a.e(3, this.f399603f);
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
        g37 g37Var = (g37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                g37Var.f399602e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            g37Var.f399603f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            s27 s27Var3 = new s27();
            if (bArr != null && bArr.length > 0) {
                s27Var3.parseFrom(bArr);
            }
            g37Var.f399601d = s27Var3;
        }
        return 0;
    }
}
