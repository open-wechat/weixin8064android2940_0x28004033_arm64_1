package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class gc3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f399788d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f399789e;

    /* renamed from: f, reason: collision with root package name */
    public String f399790f;

    /* renamed from: g, reason: collision with root package name */
    public int f399791g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gc3)) {
            return false;
        }
        gc3 gc3Var = (gc3) fVar;
        return oy0.f.a(this.BaseResponse, gc3Var.BaseResponse) && oy0.f.a(this.f399788d, gc3Var.f399788d) && oy0.f.a(this.f399789e, gc3Var.f399789e) && oy0.f.a(this.f399790f, gc3Var.f399790f) && oy0.f.a(Integer.valueOf(this.f399791g), Integer.valueOf(gc3Var.f399791g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399788d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f399789e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399790f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f399791g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str3 = this.f399789e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f399790f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.e(5, this.f399791g);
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
        gc3 gc3Var = (gc3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                gc3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                gc3Var.f399789e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                gc3Var.f399790f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            gc3Var.f399791g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            d95 d95Var = new d95();
            if (bArr3 != null && bArr3.length > 0) {
                d95Var.parseFrom(bArr3);
            }
            gc3Var.f399788d.add(d95Var);
        }
        return 0;
    }
}
