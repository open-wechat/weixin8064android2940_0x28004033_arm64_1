package wq4;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ds2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f397592d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f397593e;

    /* renamed from: f, reason: collision with root package name */
    public int f397594f;

    /* renamed from: g, reason: collision with root package name */
    public int f397595g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397596h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ds2)) {
            return false;
        }
        ds2 ds2Var = (ds2) fVar;
        return oy0.f.a(this.BaseResponse, ds2Var.BaseResponse) && oy0.f.a(this.f397592d, ds2Var.f397592d) && oy0.f.a(Integer.valueOf(this.f397593e), Integer.valueOf(ds2Var.f397593e)) && oy0.f.a(Integer.valueOf(this.f397594f), Integer.valueOf(ds2Var.f397594f)) && oy0.f.a(Integer.valueOf(this.f397595g), Integer.valueOf(ds2Var.f397595g)) && oy0.f.a(this.f397596h, ds2Var.f397596h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397592d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f397593e);
            aVar.e(4, this.f397594f);
            aVar.e(5, this.f397595g);
            com.tencent.mm.protobuf.g gVar = this.f397596h;
            if (gVar != null) {
                aVar.b(100, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f397593e) + gl5.a.e(4, this.f397594f) + gl5.a.e(5, this.f397595g);
            com.tencent.mm.protobuf.g gVar2 = this.f397596h;
            return gVar2 != null ? i17 + gl5.a.b(100, gVar2) : i17;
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
        ds2 ds2Var = (ds2) objArr[1];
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
                ds2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                FinderCommentInfo finderCommentInfo = new FinderCommentInfo();
                if (bArr3 != null && bArr3.length > 0) {
                    finderCommentInfo.parseFrom(bArr3);
                }
                ds2Var.f397592d.add(finderCommentInfo);
            }
            return 0;
        }
        if (iIntValue == 3) {
            ds2Var.f397593e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ds2Var.f397594f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            ds2Var.f397595g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        ds2Var.f397596h = aVar3.d(iIntValue);
        return 0;
    }
}
