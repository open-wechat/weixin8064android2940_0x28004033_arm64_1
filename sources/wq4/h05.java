package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h05 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400444d;

    /* renamed from: e */
    public int f400445e;

    /* renamed from: f */
    public FinderObject f400446f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f400447g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h05)) {
            return false;
        }
        h05 h05Var = (h05) fVar;
        return oy0.f.a(this.f400444d, h05Var.f400444d) && oy0.f.a(Integer.valueOf(this.f400445e), Integer.valueOf(h05Var.f400445e)) && oy0.f.a(this.f400446f, h05Var.f400446f) && oy0.f.a(this.f400447g, h05Var.f400447g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400444d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400445e);
            FinderObject finderObject = this.f400446f;
            if (finderObject != null) {
                aVar.i(3, finderObject.computeSize());
                this.f400446f.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f400447g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f400444d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f400445e);
            FinderObject finderObject2 = this.f400446f;
            if (finderObject2 != null) {
                iJ += gl5.a.i(3, finderObject2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f400447g;
            return gVar2 != null ? iJ + gl5.a.b(4, gVar2) : iJ;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        h05 h05Var = (h05) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h05Var.f400444d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h05Var.f400445e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            h05Var.f400447g = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FinderObject finderObject3 = new FinderObject();
            if (bArr != null && bArr.length > 0) {
                finderObject3.parseFrom(bArr);
            }
            h05Var.f400446f = finderObject3;
        }
        return 0;
    }
}
