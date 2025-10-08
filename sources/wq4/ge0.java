package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ge0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399840d;

    /* renamed from: e, reason: collision with root package name */
    public int f399841e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f399842f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ge0)) {
            return false;
        }
        ge0 ge0Var = (ge0) fVar;
        return oy0.f.a(this.f399840d, ge0Var.f399840d) && oy0.f.a(Integer.valueOf(this.f399841e), Integer.valueOf(ge0Var.f399841e)) && oy0.f.a(this.f399842f, ge0Var.f399842f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399842f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399840d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399841e);
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399840d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f399841e) + gl5.a.g(3, 1, linkedList);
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
        ge0 ge0Var = (ge0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ge0Var.f399840d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ge0Var.f399841e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ge0Var.f399842f.add(aVar3.k(iIntValue));
        return 0;
    }
}
