package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class gs3 extends df5 {

    /* renamed from: d */
    public String f400242d;

    /* renamed from: e */
    public LinkedList f400243e = new LinkedList();

    /* renamed from: f */
    public int f400244f;

    /* renamed from: g */
    public String f400245g;

    /* renamed from: h */
    public String f400246h;

    /* renamed from: i */
    public int f400247i;

    /* renamed from: m */
    public j17 f400248m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gs3)) {
            return false;
        }
        gs3 gs3Var = (gs3) fVar;
        return oy0.f.a(this.BaseRequest, gs3Var.BaseRequest) && oy0.f.a(this.f400242d, gs3Var.f400242d) && oy0.f.a(this.f400243e, gs3Var.f400243e) && oy0.f.a(Integer.valueOf(this.f400244f), Integer.valueOf(gs3Var.f400244f)) && oy0.f.a(this.f400245g, gs3Var.f400245g) && oy0.f.a(this.f400246h, gs3Var.f400246h) && oy0.f.a(Integer.valueOf(this.f400247i), Integer.valueOf(gs3Var.f400247i)) && oy0.f.a(this.f400248m, gs3Var.f400248m);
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
            String str = this.f400242d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f400243e);
            aVar.e(4, this.f400244f);
            String str2 = this.f400245g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f400246h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f400247i);
            j17 j17Var = this.f400248m;
            if (j17Var != null) {
                aVar.i(8, j17Var.computeSize());
                this.f400248m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f400242d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f400243e) + gl5.a.e(4, this.f400244f);
            String str5 = this.f400245g;
            if (str5 != null) {
                iG += gl5.a.j(5, str5);
            }
            String str6 = this.f400246h;
            if (str6 != null) {
                iG += gl5.a.j(6, str6);
            }
            int iE = iG + gl5.a.e(7, this.f400247i);
            j17 j17Var2 = this.f400248m;
            return j17Var2 != null ? iE + gl5.a.i(8, j17Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400243e.clear();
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
        gs3 gs3Var = (gs3) objArr[1];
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
                    gs3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gs3Var.f400242d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gs3Var.f400243e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                gs3Var.f400244f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gs3Var.f400245g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gs3Var.f400246h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gs3Var.f400247i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    j17 j17Var3 = new j17();
                    if (bArr3 != null && bArr3.length > 0) {
                        j17Var3.parseFrom(bArr3);
                    }
                    gs3Var.f400248m = j17Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
