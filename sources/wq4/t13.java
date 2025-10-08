package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class t13 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f410389d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public bo3 f410390e;

    /* renamed from: f, reason: collision with root package name */
    public long f410391f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t13)) {
            return false;
        }
        t13 t13Var = (t13) fVar;
        return oy0.f.a(this.BaseRequest, t13Var.BaseRequest) && oy0.f.a(this.f410389d, t13Var.f410389d) && oy0.f.a(this.f410390e, t13Var.f410390e) && oy0.f.a(Long.valueOf(this.f410391f), Long.valueOf(t13Var.f410391f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410389d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            bo3 bo3Var = this.f410390e;
            if (bo3Var != null) {
                aVar.i(4, bo3Var.computeSize());
                this.f410390e.writeFields(aVar);
            }
            aVar.h(5, this.f410391f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            bo3 bo3Var2 = this.f410390e;
            if (bo3Var2 != null) {
                i17 += gl5.a.i(4, bo3Var2.computeSize());
            }
            return i17 + gl5.a.h(5, this.f410391f);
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
        t13 t13Var = (t13) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                t13Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                ao3 ao3Var = new ao3();
                if (bArr3 != null && bArr3.length > 0) {
                    ao3Var.parseFrom(bArr3);
                }
                t13Var.f410389d.add(ao3Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            t13Var.f410391f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            bo3 bo3Var3 = new bo3();
            if (bArr4 != null && bArr4.length > 0) {
                bo3Var3.parseFrom(bArr4);
            }
            t13Var.f410390e = bo3Var3;
        }
        return 0;
    }
}
