package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ow0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f406848d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406849e;

    /* renamed from: f, reason: collision with root package name */
    public int f406850f;

    /* renamed from: g, reason: collision with root package name */
    public ni2 f406851g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ow0)) {
            return false;
        }
        ow0 ow0Var = (ow0) fVar;
        return oy0.f.a(this.BaseResponse, ow0Var.BaseResponse) && oy0.f.a(this.f406848d, ow0Var.f406848d) && oy0.f.a(this.f406849e, ow0Var.f406849e) && oy0.f.a(Integer.valueOf(this.f406850f), Integer.valueOf(ow0Var.f406850f)) && oy0.f.a(this.f406851g, ow0Var.f406851g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406848d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f406849e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f406850f);
            ni2 ni2Var = this.f406851g;
            if (ni2Var != null) {
                aVar.i(5, ni2Var.computeSize());
                this.f406851g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f406849e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iE = i17 + gl5.a.e(4, this.f406850f);
            ni2 ni2Var2 = this.f406851g;
            return ni2Var2 != null ? iE + gl5.a.i(5, ni2Var2.computeSize()) : iE;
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
        ow0 ow0Var = (ow0) objArr[1];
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
                ow0Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                FinderObject finderObject = new FinderObject();
                if (bArr3 != null && bArr3.length > 0) {
                    finderObject.parseFrom(bArr3);
                }
                ow0Var.f406848d.add(finderObject);
            }
            return 0;
        }
        if (iIntValue == 3) {
            ow0Var.f406849e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ow0Var.f406850f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            ni2 ni2Var3 = new ni2();
            if (bArr4 != null && bArr4.length > 0) {
                ni2Var3.parseFrom(bArr4);
            }
            ow0Var.f406851g = ni2Var3;
        }
        return 0;
    }
}
