package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fl5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public tl3 f399153d;

    /* renamed from: e, reason: collision with root package name */
    public String f399154e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fl5)) {
            return false;
        }
        fl5 fl5Var = (fl5) fVar;
        return oy0.f.a(this.BaseRequest, fl5Var.BaseRequest) && oy0.f.a(this.f399153d, fl5Var.f399153d) && oy0.f.a(this.f399154e, fl5Var.f399154e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            tl3 tl3Var = this.f399153d;
            if (tl3Var != null) {
                aVar.i(2, tl3Var.computeSize());
                this.f399153d.writeFields(aVar);
            }
            String str = this.f399154e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            tl3 tl3Var2 = this.f399153d;
            if (tl3Var2 != null) {
                i17 += gl5.a.i(2, tl3Var2.computeSize());
            }
            String str2 = this.f399154e;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        fl5 fl5Var = (fl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                fl5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            fl5Var.f399154e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            tl3 tl3Var3 = new tl3();
            if (bArr2 != null && bArr2.length > 0) {
                tl3Var3.parseFrom(bArr2);
            }
            fl5Var.f399153d = tl3Var3;
        }
        return 0;
    }
}
