package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y06 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414818d;

    /* renamed from: e, reason: collision with root package name */
    public long f414819e;

    /* renamed from: f, reason: collision with root package name */
    public int f414820f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f414821g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y06)) {
            return false;
        }
        y06 y06Var = (y06) fVar;
        return oy0.f.a(this.BaseResponse, y06Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f414818d), Integer.valueOf(y06Var.f414818d)) && oy0.f.a(Long.valueOf(this.f414819e), Long.valueOf(y06Var.f414819e)) && oy0.f.a(Integer.valueOf(this.f414820f), Integer.valueOf(y06Var.f414820f)) && oy0.f.a(this.f414821g, y06Var.f414821g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414821g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f414818d);
            aVar.h(3, this.f414819e);
            aVar.e(4, this.f414820f);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414818d) + gl5.a.h(3, this.f414819e) + gl5.a.e(4, this.f414820f) + gl5.a.g(5, 8, linkedList);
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
        y06 y06Var = (y06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                y06Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            y06Var.f414818d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y06Var.f414819e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            y06Var.f414820f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            bw bwVar = new bw();
            if (bArr3 != null && bArr3.length > 0) {
                bwVar.parseFrom(bArr3);
            }
            y06Var.f414821g.add(bwVar);
        }
        return 0;
    }
}
