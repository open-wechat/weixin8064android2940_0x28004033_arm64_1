package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class af6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f394748d;

    /* renamed from: e, reason: collision with root package name */
    public ji f394749e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof af6)) {
            return false;
        }
        af6 af6Var = (af6) fVar;
        return oy0.f.a(this.BaseRequest, af6Var.BaseRequest) && oy0.f.a(this.f394748d, af6Var.f394748d) && oy0.f.a(this.f394749e, af6Var.f394749e);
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
            String str = this.f394748d;
            if (str != null) {
                aVar.j(2, str);
            }
            ji jiVar = this.f394749e;
            if (jiVar != null) {
                aVar.i(3, jiVar.computeSize());
                this.f394749e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f394748d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            ji jiVar2 = this.f394749e;
            return jiVar2 != null ? i17 + gl5.a.i(3, jiVar2.computeSize()) : i17;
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
        af6 af6Var = (af6) objArr[1];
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
                af6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            af6Var.f394748d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ji jiVar3 = new ji();
            if (bArr2 != null && bArr2.length > 0) {
                jiVar3.parseFrom(bArr2);
            }
            af6Var.f394749e = jiVar3;
        }
        return 0;
    }
}
