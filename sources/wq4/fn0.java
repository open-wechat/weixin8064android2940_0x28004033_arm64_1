package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fn0 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399218e;

    /* renamed from: f, reason: collision with root package name */
    public int f399219f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f399217d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f399220g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fn0)) {
            return false;
        }
        fn0 fn0Var = (fn0) fVar;
        return oy0.f.a(this.BaseResponse, fn0Var.BaseResponse) && oy0.f.a(this.f399217d, fn0Var.f399217d) && oy0.f.a(this.f399218e, fn0Var.f399218e) && oy0.f.a(Integer.valueOf(this.f399219f), Integer.valueOf(fn0Var.f399219f)) && oy0.f.a(this.f399220g, fn0Var.f399220g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399220g;
        LinkedList linkedList2 = this.f399217d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar = this.f399218e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f399219f);
            aVar.g(5, 3, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar2 = this.f399218e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.e(4, this.f399219f) + gl5.a.g(5, 3, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        fn0 fn0Var = (fn0) objArr[1];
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
                fn0Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                fn0Var.f399218e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                fn0Var.f399219f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            fn0Var.f399220g.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            FinderObject finderObject = new FinderObject();
            if (bArr3 != null && bArr3.length > 0) {
                finderObject.parseFrom(bArr3);
            }
            fn0Var.f399217d.add(finderObject);
        }
        return 0;
    }
}
