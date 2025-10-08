package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399939d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f399940e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f399941f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gi)) {
            return false;
        }
        gi giVar = (gi) fVar;
        return oy0.f.a(this.f399939d, giVar.f399939d) && oy0.f.a(this.f399940e, giVar.f399940e) && oy0.f.a(Boolean.valueOf(this.f399941f), Boolean.valueOf(giVar.f399941f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399940e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399939d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f399941f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399939d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f399941f);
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
        gi giVar = (gi) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            giVar.f399939d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            giVar.f399941f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ii iiVar = new ii();
            if (bArr2 != null && bArr2.length > 0) {
                iiVar.parseFrom(bArr2);
            }
            giVar.f399940e.add(iiVar);
        }
        return 0;
    }
}
