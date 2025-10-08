package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f386317d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386318e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f386319f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c5)) {
            return false;
        }
        c5 c5Var = (c5) fVar;
        return oy0.f.a(Boolean.valueOf(this.f386317d), Boolean.valueOf(c5Var.f386317d)) && oy0.f.a(this.f386318e, c5Var.f386318e) && oy0.f.a(Integer.valueOf(this.f386319f), Integer.valueOf(c5Var.f386319f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386318e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f386317d);
            aVar.g(3, 1, linkedList);
            aVar.e(4, this.f386319f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f386317d) + 0 + gl5.a.g(3, 1, linkedList) + gl5.a.e(4, this.f386319f);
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
        c5 c5Var = (c5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c5Var.f386317d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c5Var.f386318e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        c5Var.f386319f = aVar3.g(iIntValue);
        return 0;
    }
}
