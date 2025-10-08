package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class du4 extends df5 {

    /* renamed from: d */
    public int f397641d;

    /* renamed from: e */
    public String f397642e;

    /* renamed from: f */
    public int f397643f;

    /* renamed from: g */
    public String f397644g;

    /* renamed from: h */
    public r1 f397645h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof du4)) {
            return false;
        }
        du4 du4Var = (du4) fVar;
        return oy0.f.a(this.BaseRequest, du4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f397641d), Integer.valueOf(du4Var.f397641d)) && oy0.f.a(this.f397642e, du4Var.f397642e) && oy0.f.a(Integer.valueOf(this.f397643f), Integer.valueOf(du4Var.f397643f)) && oy0.f.a(this.f397644g, du4Var.f397644g) && oy0.f.a(this.f397645h, du4Var.f397645h);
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
            aVar.e(2, this.f397641d);
            String str = this.f397642e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f397643f);
            String str2 = this.f397644g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            r1 r1Var = this.f397645h;
            if (r1Var != null) {
                aVar.i(6, r1Var.computeSize());
                this.f397645h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397641d);
            String str3 = this.f397642e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f397643f);
            String str4 = this.f397644g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            r1 r1Var2 = this.f397645h;
            return r1Var2 != null ? iE + gl5.a.i(6, r1Var2.computeSize()) : iE;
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
        du4 du4Var = (du4) objArr[1];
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
                    du4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                du4Var.f397641d = aVar3.g(iIntValue);
                return 0;
            case 3:
                du4Var.f397642e = aVar3.k(iIntValue);
                return 0;
            case 4:
                du4Var.f397643f = aVar3.g(iIntValue);
                return 0;
            case 5:
                du4Var.f397644g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr2 != null && bArr2.length > 0) {
                        r1Var3.parseFrom(bArr2);
                    }
                    du4Var.f397645h = r1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
