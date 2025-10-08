package xg3;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f423503d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f423504e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public long f423505f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) fVar;
        return oy0.f.a(Long.valueOf(this.f423503d), Long.valueOf(p1Var.f423503d)) && oy0.f.a(this.f423504e, p1Var.f423504e) && oy0.f.a(Long.valueOf(this.f423505f), Long.valueOf(p1Var.f423505f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f423504e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f423503d);
            aVar.g(2, 1, linkedList);
            aVar.h(3, this.f423505f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f423503d) + 0 + gl5.a.g(2, 1, linkedList) + gl5.a.h(3, this.f423505f);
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
        p1 p1Var = (p1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p1Var.f423503d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            p1Var.f423504e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        p1Var.f423505f = aVar3.i(iIntValue);
        return 0;
    }
}
