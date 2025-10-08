package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s27 f397050d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f397051e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f397052f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d37)) {
            return false;
        }
        d37 d37Var = (d37) fVar;
        return oy0.f.a(this.f397050d, d37Var.f397050d) && oy0.f.a(Boolean.valueOf(this.f397051e), Boolean.valueOf(d37Var.f397051e)) && oy0.f.a(this.f397052f, d37Var.f397052f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397052f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s27 s27Var = this.f397050d;
            if (s27Var != null) {
                aVar.i(1, s27Var.computeSize());
                this.f397050d.writeFields(aVar);
            }
            aVar.a(2, this.f397051e);
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            s27 s27Var2 = this.f397050d;
            return (s27Var2 != null ? 0 + gl5.a.i(1, s27Var2.computeSize()) : 0) + gl5.a.a(2, this.f397051e) + gl5.a.g(3, 1, linkedList);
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
        d37 d37Var = (d37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                d37Var.f397051e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            d37Var.f397052f.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            s27 s27Var3 = new s27();
            if (bArr2 != null && bArr2.length > 0) {
                s27Var3.parseFrom(bArr2);
            }
            d37Var.f397050d = s27Var3;
        }
        return 0;
    }
}
