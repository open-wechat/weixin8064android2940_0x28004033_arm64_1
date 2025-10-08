package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ai4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394821d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f394822e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f394823f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ai4)) {
            return false;
        }
        ai4 ai4Var = (ai4) fVar;
        return oy0.f.a(Integer.valueOf(this.f394821d), Integer.valueOf(ai4Var.f394821d)) && oy0.f.a(this.f394822e, ai4Var.f394822e) && oy0.f.a(this.f394823f, ai4Var.f394823f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394822e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394821d);
            aVar.g(2, 8, linkedList);
            String str = this.f394823f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394821d) + 0 + gl5.a.g(2, 8, linkedList);
            String str2 = this.f394823f;
            return str2 != null ? iE + gl5.a.j(4, str2) : iE;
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
        ai4 ai4Var = (ai4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ai4Var.f394821d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 4) {
                return -1;
            }
            ai4Var.f394823f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            bk2 bk2Var = new bk2();
            if (bArr2 != null && bArr2.length > 0) {
                bk2Var.parseFrom(bArr2);
            }
            ai4Var.f394822e.add(bk2Var);
        }
        return 0;
    }
}
