package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fj3 extends df5 {

    /* renamed from: d */
    public String f399119d;

    /* renamed from: e */
    public k17 f399120e;

    /* renamed from: f */
    public l17 f399121f;

    /* renamed from: g */
    public m17 f399122g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fj3)) {
            return false;
        }
        fj3 fj3Var = (fj3) fVar;
        return oy0.f.a(this.BaseRequest, fj3Var.BaseRequest) && oy0.f.a(this.f399119d, fj3Var.f399119d) && oy0.f.a(this.f399120e, fj3Var.f399120e) && oy0.f.a(this.f399121f, fj3Var.f399121f) && oy0.f.a(this.f399122g, fj3Var.f399122g);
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
            String str = this.f399119d;
            if (str != null) {
                aVar.j(2, str);
            }
            k17 k17Var = this.f399120e;
            if (k17Var != null) {
                aVar.i(3, k17Var.computeSize());
                this.f399120e.writeFields(aVar);
            }
            l17 l17Var = this.f399121f;
            if (l17Var != null) {
                aVar.i(6, l17Var.computeSize());
                this.f399121f.writeFields(aVar);
            }
            m17 m17Var = this.f399122g;
            if (m17Var != null) {
                aVar.i(7, m17Var.computeSize());
                this.f399122g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f399119d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            k17 k17Var2 = this.f399120e;
            if (k17Var2 != null) {
                i17 += gl5.a.i(3, k17Var2.computeSize());
            }
            l17 l17Var2 = this.f399121f;
            if (l17Var2 != null) {
                i17 += gl5.a.i(6, l17Var2.computeSize());
            }
            m17 m17Var2 = this.f399122g;
            return m17Var2 != null ? i17 + gl5.a.i(7, m17Var2.computeSize()) : i17;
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
        fj3 fj3Var = (fj3) objArr[1];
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
                fj3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            fj3Var.f399119d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                k17 k17Var3 = new k17();
                if (bArr2 != null && bArr2.length > 0) {
                    k17Var3.parseFrom(bArr2);
                }
                fj3Var.f399120e = k17Var3;
            }
            return 0;
        }
        if (iIntValue == 6) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                l17 l17Var3 = new l17();
                if (bArr3 != null && bArr3.length > 0) {
                    l17Var3.parseFrom(bArr3);
                }
                fj3Var.f399121f = l17Var3;
            }
            return 0;
        }
        if (iIntValue != 7) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            m17 m17Var3 = new m17();
            if (bArr4 != null && bArr4.length > 0) {
                m17Var3.parseFrom(bArr4);
            }
            fj3Var.f399122g = m17Var3;
        }
        return 0;
    }
}
