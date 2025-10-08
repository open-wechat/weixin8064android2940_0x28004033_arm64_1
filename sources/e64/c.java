package e64;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes8.dex */
public class c extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f219044d;

    /* renamed from: e, reason: collision with root package name */
    public q0 f219045e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.BaseRequest, cVar.BaseRequest) && oy0.f.a(this.f219044d, cVar.f219044d) && oy0.f.a(this.f219045e, cVar.f219045e);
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
            String str = this.f219044d;
            if (str != null) {
                aVar.j(2, str);
            }
            q0 q0Var = this.f219045e;
            if (q0Var != null) {
                aVar.i(3, q0Var.computeSize());
                this.f219045e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f219044d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            q0 q0Var2 = this.f219045e;
            return q0Var2 != null ? i17 + gl5.a.i(3, q0Var2.computeSize()) : i17;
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
        c cVar = (c) objArr[1];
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
                cVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            cVar.f219044d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            q0 q0Var3 = new q0();
            if (bArr2 != null && bArr2.length > 0) {
                q0Var3.parseFrom(bArr2);
            }
            cVar.f219045e = q0Var3;
        }
        return 0;
    }
}
