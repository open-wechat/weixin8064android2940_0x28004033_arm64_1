package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class qv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f408557d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f408558e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f408559f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qv6)) {
            return false;
        }
        qv6 qv6Var = (qv6) fVar;
        return oy0.f.a(this.f408557d, qv6Var.f408557d) && oy0.f.a(Integer.valueOf(this.f408558e), Integer.valueOf(qv6Var.f408558e)) && oy0.f.a(Boolean.valueOf(this.f408559f), Boolean.valueOf(qv6Var.f408559f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408557d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f408558e);
            aVar.a(3, this.f408559f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f408558e) + gl5.a.a(3, this.f408559f);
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
        qv6 qv6Var = (qv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                qv6Var.f408558e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            qv6Var.f408559f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            jv6 jv6Var = new jv6();
            if (bArr2 != null && bArr2.length > 0) {
                jv6Var.parseFrom(bArr2);
            }
            qv6Var.f408557d.add(jv6Var);
        }
        return 0;
    }
}
