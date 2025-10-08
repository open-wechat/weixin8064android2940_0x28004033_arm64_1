package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class om0 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f406671e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f406670d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f406672f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof om0)) {
            return false;
        }
        om0 om0Var = (om0) fVar;
        return oy0.f.a(this.f406670d, om0Var.f406670d) && oy0.f.a(this.f406671e, om0Var.f406671e) && oy0.f.a(this.f406672f, om0Var.f406672f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406672f;
        LinkedList linkedList2 = this.f406670d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, linkedList2);
            String str = this.f406671e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 5, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 2, linkedList2) + 0;
            String str2 = this.f406671e;
            if (str2 != null) {
                iG += gl5.a.j(2, str2);
            }
            return iG + gl5.a.g(3, 5, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        om0 om0Var = (om0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            om0Var.f406670d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 2) {
            om0Var.f406671e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        om0Var.f406672f.add(Float.valueOf(aVar3.f(iIntValue)));
        return 0;
    }
}
