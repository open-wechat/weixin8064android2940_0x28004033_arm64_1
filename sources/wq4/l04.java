package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l04 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f403637d;

    /* renamed from: e, reason: collision with root package name */
    public int f403638e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f403639f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l04)) {
            return false;
        }
        l04 l04Var = (l04) fVar;
        return oy0.f.a(Long.valueOf(this.f403637d), Long.valueOf(l04Var.f403637d)) && oy0.f.a(Integer.valueOf(this.f403638e), Integer.valueOf(l04Var.f403638e)) && oy0.f.a(this.f403639f, l04Var.f403639f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403639f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f403637d);
            aVar.e(2, this.f403638e);
            aVar.g(3, 3, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f403637d) + 0 + gl5.a.e(2, this.f403638e) + gl5.a.g(3, 3, linkedList);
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
        l04 l04Var = (l04) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l04Var.f403637d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l04Var.f403638e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        l04Var.f403639f.add(Long.valueOf(aVar3.i(iIntValue)));
        return 0;
    }
}
