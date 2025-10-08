package js1;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class r extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f283878d;

    /* renamed from: e, reason: collision with root package name */
    public v f283879e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(this.BaseRequest, rVar.BaseRequest) && oy0.f.a(this.f283878d, rVar.f283878d) && oy0.f.a(this.f283879e, rVar.f283879e);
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
            String str = this.f283878d;
            if (str != null) {
                aVar.j(2, str);
            }
            v vVar = this.f283879e;
            if (vVar != null) {
                aVar.i(3, vVar.computeSize());
                this.f283879e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f283878d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            v vVar2 = this.f283879e;
            return vVar2 != null ? i17 + gl5.a.i(3, vVar2.computeSize()) : i17;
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
        r rVar = (r) objArr[1];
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
                rVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rVar.f283878d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            v vVar3 = new v();
            if (bArr2 != null && bArr2.length > 0) {
                vVar3.parseFrom(bArr2);
            }
            rVar.f283879e = vVar3;
        }
        return 0;
    }
}
