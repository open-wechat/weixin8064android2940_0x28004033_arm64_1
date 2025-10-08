package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class td5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public double f410690d;

    /* renamed from: e, reason: collision with root package name */
    public double f410691e;

    /* renamed from: f, reason: collision with root package name */
    public int f410692f;

    /* renamed from: g, reason: collision with root package name */
    public String f410693g;

    /* renamed from: h, reason: collision with root package name */
    public String f410694h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof td5)) {
            return false;
        }
        td5 td5Var = (td5) fVar;
        return oy0.f.a(this.BaseRequest, td5Var.BaseRequest) && oy0.f.a(Double.valueOf(this.f410690d), Double.valueOf(td5Var.f410690d)) && oy0.f.a(Double.valueOf(this.f410691e), Double.valueOf(td5Var.f410691e)) && oy0.f.a(Integer.valueOf(this.f410692f), Integer.valueOf(td5Var.f410692f)) && oy0.f.a(this.f410693g, td5Var.f410693g) && oy0.f.a(this.f410694h, td5Var.f410694h);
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
            aVar.c(2, this.f410690d);
            aVar.c(3, this.f410691e);
            aVar.e(4, this.f410692f);
            String str = this.f410693g;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f410694h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.c(2, this.f410690d) + gl5.a.c(3, this.f410691e) + gl5.a.e(4, this.f410692f);
            String str3 = this.f410693g;
            if (str3 != null) {
                i17 += gl5.a.j(5, str3);
            }
            String str4 = this.f410694h;
            return str4 != null ? i17 + gl5.a.j(6, str4) : i17;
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
        td5 td5Var = (td5) objArr[1];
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
                    td5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                td5Var.f410690d = aVar3.e(iIntValue);
                return 0;
            case 3:
                td5Var.f410691e = aVar3.e(iIntValue);
                return 0;
            case 4:
                td5Var.f410692f = aVar3.g(iIntValue);
                return 0;
            case 5:
                td5Var.f410693g = aVar3.k(iIntValue);
                return 0;
            case 6:
                td5Var.f410694h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
