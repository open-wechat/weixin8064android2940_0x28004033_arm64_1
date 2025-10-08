package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ap6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f394990d;

    /* renamed from: e, reason: collision with root package name */
    public long f394991e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f394992f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ap6)) {
            return false;
        }
        ap6 ap6Var = (ap6) fVar;
        return oy0.f.a(this.BaseRequest, ap6Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f394990d), Long.valueOf(ap6Var.f394990d)) && oy0.f.a(Long.valueOf(this.f394991e), Long.valueOf(ap6Var.f394991e)) && oy0.f.a(this.f394992f, ap6Var.f394992f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394992f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.h(2, this.f394990d);
            aVar.h(3, this.f394991e);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f394990d) + gl5.a.h(3, this.f394991e) + gl5.a.g(4, 8, linkedList);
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
        ap6 ap6Var = (ap6) objArr[1];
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
                ap6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ap6Var.f394990d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ap6Var.f394991e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            zo6 zo6Var = new zo6();
            if (bArr3 != null && bArr3.length > 0) {
                zo6Var.parseFrom(bArr3);
            }
            ap6Var.f394992f.add(zo6Var);
        }
        return 0;
    }
}
