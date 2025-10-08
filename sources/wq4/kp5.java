package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kp5 extends df5 {

    /* renamed from: d */
    public String f403328d;

    /* renamed from: e */
    public String f403329e;

    /* renamed from: f */
    public int f403330f;

    /* renamed from: g */
    public String f403331g;

    /* renamed from: h */
    public int f403332h;

    /* renamed from: i */
    public final LinkedList f403333i = new LinkedList();

    /* renamed from: m */
    public int f403334m;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = q51.z1.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/micromsg-bin/setchatroomannouncement";
        lVar.f66574a = this;
        lVar.f66575b = new lp5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kp5)) {
            return false;
        }
        kp5 kp5Var = (kp5) fVar;
        return oy0.f.a(this.BaseRequest, kp5Var.BaseRequest) && oy0.f.a(this.f403328d, kp5Var.f403328d) && oy0.f.a(this.f403329e, kp5Var.f403329e) && oy0.f.a(Integer.valueOf(this.f403330f), Integer.valueOf(kp5Var.f403330f)) && oy0.f.a(this.f403331g, kp5Var.f403331g) && oy0.f.a(Integer.valueOf(this.f403332h), Integer.valueOf(kp5Var.f403332h)) && oy0.f.a(this.f403333i, kp5Var.f403333i) && oy0.f.a(Integer.valueOf(this.f403334m), Integer.valueOf(kp5Var.f403334m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403333i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f403328d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403329e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f403330f);
            String str3 = this.f403331g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f403332h);
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f403334m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f403328d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f403329e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f403330f);
            String str6 = this.f403331g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f403332h) + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f403334m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        kp5 kp5Var = (kp5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    kp5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                kp5Var.f403328d = aVar3.k(iIntValue);
                return 0;
            case 3:
                kp5Var.f403329e = aVar3.k(iIntValue);
                return 0;
            case 4:
                kp5Var.f403330f = aVar3.g(iIntValue);
                return 0;
            case 5:
                kp5Var.f403331g = aVar3.k(iIntValue);
                return 0;
            case 6:
                kp5Var.f403332h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    bq bqVar = new bq();
                    if (bArr3 != null && bArr3.length > 0) {
                        bqVar.parseFrom(bArr3);
                    }
                    kp5Var.f403333i.add(bqVar);
                }
                return 0;
            case 8:
                kp5Var.f403334m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
