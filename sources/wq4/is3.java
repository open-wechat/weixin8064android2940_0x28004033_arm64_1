package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class is3 extends df5 {

    /* renamed from: d */
    public String f401843d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f401844e;

    /* renamed from: f */
    public String f401845f;

    /* renamed from: g */
    public int f401846g;

    /* renamed from: h */
    public int f401847h;

    /* renamed from: i */
    public j17 f401848i;

    /* renamed from: m */
    public int f401849m;

    /* renamed from: n */
    public String f401850n;

    /* renamed from: o */
    public int f401851o;

    /* renamed from: p */
    public boolean f401852p;

    /* renamed from: q */
    public boolean f401853q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof is3)) {
            return false;
        }
        is3 is3Var = (is3) fVar;
        return oy0.f.a(this.BaseRequest, is3Var.BaseRequest) && oy0.f.a(this.f401843d, is3Var.f401843d) && oy0.f.a(this.f401844e, is3Var.f401844e) && oy0.f.a(this.f401845f, is3Var.f401845f) && oy0.f.a(Integer.valueOf(this.f401846g), Integer.valueOf(is3Var.f401846g)) && oy0.f.a(Integer.valueOf(this.f401847h), Integer.valueOf(is3Var.f401847h)) && oy0.f.a(this.f401848i, is3Var.f401848i) && oy0.f.a(Integer.valueOf(this.f401849m), Integer.valueOf(is3Var.f401849m)) && oy0.f.a(this.f401850n, is3Var.f401850n) && oy0.f.a(Integer.valueOf(this.f401851o), Integer.valueOf(is3Var.f401851o)) && oy0.f.a(Boolean.valueOf(this.f401852p), Boolean.valueOf(is3Var.f401852p)) && oy0.f.a(Boolean.valueOf(this.f401853q), Boolean.valueOf(is3Var.f401853q));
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
            String str = this.f401843d;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f401844e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str2 = this.f401845f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f401846g);
            aVar.e(6, this.f401847h);
            j17 j17Var = this.f401848i;
            if (j17Var != null) {
                aVar.i(7, j17Var.computeSize());
                this.f401848i.writeFields(aVar);
            }
            aVar.e(8, this.f401849m);
            String str3 = this.f401850n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f401851o);
            aVar.a(11, this.f401852p);
            aVar.a(12, this.f401853q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f401843d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401844e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            String str5 = this.f401845f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iE = i17 + gl5.a.e(5, this.f401846g) + gl5.a.e(6, this.f401847h);
            j17 j17Var2 = this.f401848i;
            if (j17Var2 != null) {
                iE += gl5.a.i(7, j17Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f401849m);
            String str6 = this.f401850n;
            if (str6 != null) {
                iE2 += gl5.a.j(9, str6);
            }
            return iE2 + gl5.a.e(10, this.f401851o) + gl5.a.a(11, this.f401852p) + gl5.a.a(12, this.f401853q);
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
        is3 is3Var = (is3) objArr[1];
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
                    is3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                is3Var.f401843d = aVar3.k(iIntValue);
                return 0;
            case 3:
                is3Var.f401844e = aVar3.d(iIntValue);
                return 0;
            case 4:
                is3Var.f401845f = aVar3.k(iIntValue);
                return 0;
            case 5:
                is3Var.f401846g = aVar3.g(iIntValue);
                return 0;
            case 6:
                is3Var.f401847h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    j17 j17Var3 = new j17();
                    if (bArr2 != null && bArr2.length > 0) {
                        j17Var3.parseFrom(bArr2);
                    }
                    is3Var.f401848i = j17Var3;
                }
                return 0;
            case 8:
                is3Var.f401849m = aVar3.g(iIntValue);
                return 0;
            case 9:
                is3Var.f401850n = aVar3.k(iIntValue);
                return 0;
            case 10:
                is3Var.f401851o = aVar3.g(iIntValue);
                return 0;
            case 11:
                is3Var.f401852p = aVar3.c(iIntValue);
                return 0;
            case 12:
                is3Var.f401853q = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
