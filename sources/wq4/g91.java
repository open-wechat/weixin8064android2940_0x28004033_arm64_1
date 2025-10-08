package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g91 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public FinderObject f399727d;

    /* renamed from: e */
    public String f399728e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g91)) {
            return false;
        }
        g91 g91Var = (g91) fVar;
        return oy0.f.a(this.f399727d, g91Var.f399727d) && oy0.f.a(this.f399728e, g91Var.f399728e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            FinderObject finderObject = this.f399727d;
            if (finderObject != null) {
                aVar.i(1, finderObject.computeSize());
                this.f399727d.writeFields(aVar);
            }
            String str = this.f399728e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            FinderObject finderObject2 = this.f399727d;
            int i17 = finderObject2 != null ? 0 + gl5.a.i(1, finderObject2.computeSize()) : 0;
            String str2 = this.f399728e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        g91 g91Var = (g91) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            g91Var.f399728e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            FinderObject finderObject3 = new FinderObject();
            if (bArr != null && bArr.length > 0) {
                finderObject3.parseFrom(bArr);
            }
            g91Var.f399727d = finderObject3;
        }
        return 0;
    }
}
