package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class a66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394496d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f394497e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a66)) {
            return false;
        }
        a66 a66Var = (a66) fVar;
        return oy0.f.a(Integer.valueOf(this.f394496d), Integer.valueOf(a66Var.f394496d)) && oy0.f.a(this.f394497e, a66Var.f394497e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394496d);
            aVar.g(2, 8, this.f394497e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f394496d) + 0 + gl5.a.g(2, 8, this.f394497e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394497e.clear();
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
        a66 a66Var = (a66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a66Var.f394496d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ju3 ju3Var = new ju3();
            if (bArr2 != null && bArr2.length > 0) {
                ju3Var.parseFrom(bArr2);
            }
            a66Var.f394497e.add(ju3Var);
        }
        return 0;
    }
}
