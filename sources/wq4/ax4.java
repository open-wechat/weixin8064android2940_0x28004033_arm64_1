package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ax4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395161d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395162e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ax4)) {
            return false;
        }
        ax4 ax4Var = (ax4) fVar;
        return oy0.f.a(this.f395161d, ax4Var.f395161d) && oy0.f.a(this.f395162e, ax4Var.f395162e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395162e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395161d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f395161d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ax4 ax4Var = (ax4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ax4Var.f395161d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ax4Var.f395162e.add(aVar3.k(iIntValue));
        return 0;
    }
}
