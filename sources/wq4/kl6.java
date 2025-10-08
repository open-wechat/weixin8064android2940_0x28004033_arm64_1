package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class kl6 extends df5 {

    /* renamed from: d */
    public xn6 f403235d;

    /* renamed from: e */
    public int f403236e;

    /* renamed from: f */
    public int f403237f;

    /* renamed from: g */
    public String f403238g;

    /* renamed from: h */
    public nh5 f403239h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kl6)) {
            return false;
        }
        kl6 kl6Var = (kl6) fVar;
        return oy0.f.a(this.BaseRequest, kl6Var.BaseRequest) && oy0.f.a(this.f403235d, kl6Var.f403235d) && oy0.f.a(Integer.valueOf(this.f403236e), Integer.valueOf(kl6Var.f403236e)) && oy0.f.a(Integer.valueOf(this.f403237f), Integer.valueOf(kl6Var.f403237f)) && oy0.f.a(this.f403238g, kl6Var.f403238g) && oy0.f.a(this.f403239h, kl6Var.f403239h);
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
            xn6 xn6Var = this.f403235d;
            if (xn6Var != null) {
                aVar.i(2, xn6Var.computeSize());
                this.f403235d.writeFields(aVar);
            }
            aVar.e(3, this.f403236e);
            aVar.e(4, this.f403237f);
            String str = this.f403238g;
            if (str != null) {
                aVar.j(5, str);
            }
            nh5 nh5Var = this.f403239h;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f403239h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            xn6 xn6Var2 = this.f403235d;
            if (xn6Var2 != null) {
                i17 += gl5.a.i(2, xn6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f403236e) + gl5.a.e(4, this.f403237f);
            String str2 = this.f403238g;
            if (str2 != null) {
                iE += gl5.a.j(5, str2);
            }
            nh5 nh5Var2 = this.f403239h;
            return nh5Var2 != null ? iE + gl5.a.i(6, nh5Var2.computeSize()) : iE;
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
        kl6 kl6Var = (kl6) objArr[1];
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
                    kl6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    xn6 xn6Var3 = new xn6();
                    if (bArr2 != null && bArr2.length > 0) {
                        xn6Var3.parseFrom(bArr2);
                    }
                    kl6Var.f403235d = xn6Var3;
                }
                return 0;
            case 3:
                kl6Var.f403236e = aVar3.g(iIntValue);
                return 0;
            case 4:
                kl6Var.f403237f = aVar3.g(iIntValue);
                return 0;
            case 5:
                kl6Var.f403238g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    kl6Var.f403239h = nh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
