package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m33 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public double f404626d;

    /* renamed from: e, reason: collision with root package name */
    public double f404627e;

    /* renamed from: f, reason: collision with root package name */
    public String f404628f;

    /* renamed from: g, reason: collision with root package name */
    public String f404629g;

    /* renamed from: h, reason: collision with root package name */
    public String f404630h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m33)) {
            return false;
        }
        m33 m33Var = (m33) fVar;
        return oy0.f.a(this.BaseRequest, m33Var.BaseRequest) && oy0.f.a(Double.valueOf(this.f404626d), Double.valueOf(m33Var.f404626d)) && oy0.f.a(Double.valueOf(this.f404627e), Double.valueOf(m33Var.f404627e)) && oy0.f.a(this.f404628f, m33Var.f404628f) && oy0.f.a(this.f404629g, m33Var.f404629g) && oy0.f.a(this.f404630h, m33Var.f404630h);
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
            aVar.c(2, this.f404626d);
            aVar.c(3, this.f404627e);
            String str = this.f404628f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f404629g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f404630h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.c(2, this.f404626d) + gl5.a.c(3, this.f404627e);
            String str4 = this.f404628f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f404629g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            String str6 = this.f404630h;
            return str6 != null ? i17 + gl5.a.j(6, str6) : i17;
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
        m33 m33Var = (m33) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    m33Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m33Var.f404626d = aVar3.e(iIntValue);
                return 0;
            case 3:
                m33Var.f404627e = aVar3.e(iIntValue);
                return 0;
            case 4:
                m33Var.f404628f = aVar3.k(iIntValue);
                return 0;
            case 5:
                m33Var.f404629g = aVar3.k(iIntValue);
                return 0;
            case 6:
                m33Var.f404630h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
