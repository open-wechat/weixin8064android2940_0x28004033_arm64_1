package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class fv4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399426d;

    /* renamed from: e, reason: collision with root package name */
    public String f399427e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399428f;

    /* renamed from: g, reason: collision with root package name */
    public int f399429g;

    /* renamed from: h, reason: collision with root package name */
    public int f399430h;

    /* renamed from: i, reason: collision with root package name */
    public int f399431i;

    /* renamed from: m, reason: collision with root package name */
    public r1 f399432m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fv4)) {
            return false;
        }
        fv4 fv4Var = (fv4) fVar;
        return oy0.f.a(this.BaseRequest, fv4Var.BaseRequest) && oy0.f.a(this.f399426d, fv4Var.f399426d) && oy0.f.a(this.f399427e, fv4Var.f399427e) && oy0.f.a(this.f399428f, fv4Var.f399428f) && oy0.f.a(Integer.valueOf(this.f399429g), Integer.valueOf(fv4Var.f399429g)) && oy0.f.a(Integer.valueOf(this.f399430h), Integer.valueOf(fv4Var.f399430h)) && oy0.f.a(Integer.valueOf(this.f399431i), Integer.valueOf(fv4Var.f399431i)) && oy0.f.a(this.f399432m, fv4Var.f399432m);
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
            String str = this.f399426d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399427e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f399428f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f399429g);
            aVar.e(6, this.f399430h);
            aVar.e(7, this.f399431i);
            r1 r1Var = this.f399432m;
            if (r1Var != null) {
                aVar.i(8, r1Var.computeSize());
                this.f399432m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f399426d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f399427e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f399428f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            int iE = i17 + gl5.a.e(5, this.f399429g) + gl5.a.e(6, this.f399430h) + gl5.a.e(7, this.f399431i);
            r1 r1Var2 = this.f399432m;
            return r1Var2 != null ? iE + gl5.a.i(8, r1Var2.computeSize()) : iE;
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
        fv4 fv4Var = (fv4) objArr[1];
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
                    fv4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fv4Var.f399426d = aVar3.k(iIntValue);
                return 0;
            case 3:
                fv4Var.f399427e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fv4Var.f399428f = aVar3.d(iIntValue);
                return 0;
            case 5:
                fv4Var.f399429g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fv4Var.f399430h = aVar3.g(iIntValue);
                return 0;
            case 7:
                fv4Var.f399431i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr2 != null && bArr2.length > 0) {
                        r1Var3.parseFrom(bArr2);
                    }
                    fv4Var.f399432m = r1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
