package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f386371d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f386372e;

    /* renamed from: f, reason: collision with root package name */
    public int f386373f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e5)) {
            return false;
        }
        e5 e5Var = (e5) fVar;
        return oy0.f.a(this.f386371d, e5Var.f386371d) && oy0.f.a(this.f386372e, e5Var.f386372e) && oy0.f.a(Integer.valueOf(this.f386373f), Integer.valueOf(e5Var.f386373f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386371d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList);
            String str = this.f386372e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f386373f);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, linkedList) + 0;
            String str2 = this.f386372e;
            if (str2 != null) {
                iG += gl5.a.j(2, str2);
            }
            return iG + gl5.a.e(3, this.f386373f);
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
        e5 e5Var = (e5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e5Var.f386371d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 2) {
            e5Var.f386372e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        e5Var.f386373f = aVar3.g(iIntValue);
        return 0;
    }
}
