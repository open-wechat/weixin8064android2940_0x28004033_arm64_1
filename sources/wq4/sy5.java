package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sy5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f410291d = new LinkedList();

    /* renamed from: e */
    public String f410292e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sy5)) {
            return false;
        }
        sy5 sy5Var = (sy5) fVar;
        return oy0.f.a(this.f410291d, sy5Var.f410291d) && oy0.f.a(this.f410292e, sy5Var.f410292e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410291d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 3, linkedList);
            String str = this.f410292e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 3, linkedList) + 0;
            String str2 = this.f410292e;
            return str2 != null ? iG + gl5.a.j(2, str2) : iG;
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
        sy5 sy5Var = (sy5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sy5Var.f410291d.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        sy5Var.f410292e = aVar3.k(iIntValue);
        return 0;
    }
}
