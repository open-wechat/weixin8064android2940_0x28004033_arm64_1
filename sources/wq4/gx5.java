package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gx5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public SnsObject f400363d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f400364e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gx5)) {
            return false;
        }
        gx5 gx5Var = (gx5) fVar;
        return oy0.f.a(this.f400363d, gx5Var.f400363d) && oy0.f.a(this.f400364e, gx5Var.f400364e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            SnsObject snsObject = this.f400363d;
            if (snsObject != null) {
                aVar.i(1, snsObject.computeSize());
                this.f400363d.writeFields(aVar);
            }
            oh5 oh5Var = this.f400364e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f400364e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            SnsObject snsObject2 = this.f400363d;
            int i17 = snsObject2 != null ? 0 + gl5.a.i(1, snsObject2.computeSize()) : 0;
            oh5 oh5Var2 = this.f400364e;
            return oh5Var2 != null ? i17 + gl5.a.i(2, oh5Var2.computeSize()) : i17;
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
        gx5 gx5Var = (gx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                SnsObject snsObject3 = new SnsObject();
                if (bArr != null && bArr.length > 0) {
                    snsObject3.parseFrom(bArr);
                }
                gx5Var.f400363d = snsObject3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            oh5 oh5Var3 = new oh5();
            if (bArr2 != null && bArr2.length > 0) {
                oh5Var3.b(bArr2);
            }
            gx5Var.f400364e = oh5Var3;
        }
        return 0;
    }
}
