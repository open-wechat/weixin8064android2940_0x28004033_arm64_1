package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h82 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public i82 f400607d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f400608e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public l82 f400609f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h82)) {
            return false;
        }
        h82 h82Var = (h82) fVar;
        return oy0.f.a(this.BaseResponse, h82Var.BaseResponse) && oy0.f.a(this.f400607d, h82Var.f400607d) && oy0.f.a(this.f400608e, h82Var.f400608e) && oy0.f.a(this.f400609f, h82Var.f400609f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400608e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            i82 i82Var = this.f400607d;
            if (i82Var != null) {
                aVar.i(2, i82Var.computeSize());
                this.f400607d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            l82 l82Var = this.f400609f;
            if (l82Var != null) {
                aVar.i(4, l82Var.computeSize());
                this.f400609f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            i82 i82Var2 = this.f400607d;
            if (i82Var2 != null) {
                i17 += gl5.a.i(2, i82Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            l82 l82Var2 = this.f400609f;
            return l82Var2 != null ? iG + gl5.a.i(4, l82Var2.computeSize()) : iG;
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
        h82 h82Var = (h82) objArr[1];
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
                h82Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                i82 i82Var3 = new i82();
                if (bArr3 != null && bArr3.length > 0) {
                    i82Var3.parseFrom(bArr3);
                }
                h82Var.f400607d = i82Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                FinderObject finderObject = new FinderObject();
                if (bArr4 != null && bArr4.length > 0) {
                    finderObject.parseFrom(bArr4);
                }
                h82Var.f400608e.add(finderObject);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
            l82 l82Var3 = new l82();
            if (bArr5 != null && bArr5.length > 0) {
                l82Var3.parseFrom(bArr5);
            }
            h82Var.f400609f = l82Var3;
        }
        return 0;
    }
}
