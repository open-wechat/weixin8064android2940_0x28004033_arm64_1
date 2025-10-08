package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414728d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f414729e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xx6)) {
            return false;
        }
        xx6 xx6Var = (xx6) fVar;
        return oy0.f.a(this.f414728d, xx6Var.f414728d) && oy0.f.a(this.f414729e, xx6Var.f414729e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414729e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414728d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f414728d;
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
        xx6 xx6Var = (xx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xx6Var.f414728d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        xx6Var.f414729e.add(aVar3.k(iIntValue));
        return 0;
    }
}
