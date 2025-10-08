package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397892d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f397893e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e4)) {
            return false;
        }
        e4 e4Var = (e4) fVar;
        return oy0.f.a(this.f397892d, e4Var.f397892d) && oy0.f.a(this.f397893e, e4Var.f397893e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397892d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, this.f397893e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f397892d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, this.f397893e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f397893e.clear();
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
        e4 e4Var = (e4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e4Var.f397892d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        e4Var.f397893e.add(aVar3.k(iIntValue));
        return 0;
    }
}
