package qg1;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f336806d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f336807e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(this.f336806d, mVar.f336806d) && oy0.f.a(this.f336807e, mVar.f336807e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, this.f336806d);
            aVar.g(2, 3, this.f336807e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, this.f336806d) + 0 + gl5.a.g(2, 3, this.f336807e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f336806d.clear();
            this.f336807e.clear();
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
        m mVar = (m) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mVar.f336806d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        mVar.f336807e.add(Long.valueOf(aVar3.i(iIntValue)));
        return 0;
    }
}
