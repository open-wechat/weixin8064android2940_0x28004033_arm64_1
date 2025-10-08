package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class td extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410681d;

    /* renamed from: f, reason: collision with root package name */
    public int f410683f;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f410682e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f410684g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof td)) {
            return false;
        }
        td tdVar = (td) fVar;
        return oy0.f.a(this.BaseRequest, tdVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f410681d), Integer.valueOf(tdVar.f410681d)) && oy0.f.a(this.f410682e, tdVar.f410682e) && oy0.f.a(Integer.valueOf(this.f410683f), Integer.valueOf(tdVar.f410683f)) && oy0.f.a(this.f410684g, tdVar.f410684g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410684g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f410681d);
            aVar.k(3, 2, this.f410682e);
            aVar.e(4, this.f410683f);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410681d) + gl5.a.k(3, 2, this.f410682e) + gl5.a.e(4, this.f410683f) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410682e.clear();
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
        td tdVar = (td) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                tdVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            tdVar.f410681d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            byte[] bArr3 = aVar3.d(iIntValue).f181696a;
            jl5.a aVar4 = new jl5.a(bArr3, 0, bArr3.length);
            LinkedList linkedList2 = new LinkedList();
            while (aVar4.f280927c < aVar4.f280926b) {
                linkedList2.add(Integer.valueOf(aVar4.f()));
            }
            tdVar.f410682e = linkedList2;
            return 0;
        }
        if (iIntValue == 4) {
            tdVar.f410683f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr4 = (byte[]) linkedListJ2.get(i18);
            jb6 jb6Var = new jb6();
            if (bArr4 != null && bArr4.length > 0) {
                jb6Var.parseFrom(bArr4);
            }
            tdVar.f410684g.add(jb6Var);
        }
        return 0;
    }
}
