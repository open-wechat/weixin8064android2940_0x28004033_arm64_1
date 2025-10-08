package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i03 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public double f401216d;

    /* renamed from: e, reason: collision with root package name */
    public double f401217e;

    /* renamed from: f, reason: collision with root package name */
    public int f401218f;

    /* renamed from: g, reason: collision with root package name */
    public String f401219g;

    /* renamed from: h, reason: collision with root package name */
    public int f401220h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i03)) {
            return false;
        }
        i03 i03Var = (i03) fVar;
        return oy0.f.a(this.BaseRequest, i03Var.BaseRequest) && oy0.f.a(Double.valueOf(this.f401216d), Double.valueOf(i03Var.f401216d)) && oy0.f.a(Double.valueOf(this.f401217e), Double.valueOf(i03Var.f401217e)) && oy0.f.a(Integer.valueOf(this.f401218f), Integer.valueOf(i03Var.f401218f)) && oy0.f.a(this.f401219g, i03Var.f401219g) && oy0.f.a(Integer.valueOf(this.f401220h), Integer.valueOf(i03Var.f401220h));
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
            aVar.c(2, this.f401216d);
            aVar.c(3, this.f401217e);
            aVar.e(4, this.f401218f);
            String str = this.f401219g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f401220h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.c(2, this.f401216d) + gl5.a.c(3, this.f401217e) + gl5.a.e(4, this.f401218f);
            String str2 = this.f401219g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            return i17 + gl5.a.e(6, this.f401220h);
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
        i03 i03Var = (i03) objArr[1];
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
                    i03Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                i03Var.f401216d = aVar3.e(iIntValue);
                return 0;
            case 3:
                i03Var.f401217e = aVar3.e(iIntValue);
                return 0;
            case 4:
                i03Var.f401218f = aVar3.g(iIntValue);
                return 0;
            case 5:
                i03Var.f401219g = aVar3.k(iIntValue);
                return 0;
            case 6:
                i03Var.f401220h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
