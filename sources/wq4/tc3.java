package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tc3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public r1 f410665d;

    /* renamed from: e, reason: collision with root package name */
    public String f410666e;

    /* renamed from: f, reason: collision with root package name */
    public String f410667f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tc3)) {
            return false;
        }
        tc3 tc3Var = (tc3) fVar;
        return oy0.f.a(this.BaseRequest, tc3Var.BaseRequest) && oy0.f.a(this.f410665d, tc3Var.f410665d) && oy0.f.a(this.f410666e, tc3Var.f410666e) && oy0.f.a(this.f410667f, tc3Var.f410667f);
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
            r1 r1Var = this.f410665d;
            if (r1Var != null) {
                aVar.i(2, r1Var.computeSize());
                this.f410665d.writeFields(aVar);
            }
            String str = this.f410666e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f410667f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            r1 r1Var2 = this.f410665d;
            if (r1Var2 != null) {
                i17 += gl5.a.i(2, r1Var2.computeSize());
            }
            String str3 = this.f410666e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f410667f;
            return str4 != null ? i17 + gl5.a.j(4, str4) : i17;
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
        tc3 tc3Var = (tc3) objArr[1];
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
                tc3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                tc3Var.f410666e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            tc3Var.f410667f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            r1 r1Var3 = new r1();
            if (bArr2 != null && bArr2.length > 0) {
                r1Var3.parseFrom(bArr2);
            }
            tc3Var.f410665d = r1Var3;
        }
        return 0;
    }
}
