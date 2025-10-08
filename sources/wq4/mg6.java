package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class mg6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404893d;

    /* renamed from: e, reason: collision with root package name */
    public int f404894e;

    /* renamed from: f, reason: collision with root package name */
    public String f404895f;

    /* renamed from: g, reason: collision with root package name */
    public String f404896g;

    /* renamed from: h, reason: collision with root package name */
    public int f404897h;

    /* renamed from: i, reason: collision with root package name */
    public int f404898i;

    /* renamed from: m, reason: collision with root package name */
    public int f404899m;

    /* renamed from: n, reason: collision with root package name */
    public nh5 f404900n;

    /* renamed from: o, reason: collision with root package name */
    public int f404901o;

    /* renamed from: p, reason: collision with root package name */
    public String f404902p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mg6)) {
            return false;
        }
        mg6 mg6Var = (mg6) fVar;
        return oy0.f.a(this.BaseRequest, mg6Var.BaseRequest) && oy0.f.a(this.f404893d, mg6Var.f404893d) && oy0.f.a(Integer.valueOf(this.f404894e), Integer.valueOf(mg6Var.f404894e)) && oy0.f.a(this.f404895f, mg6Var.f404895f) && oy0.f.a(this.f404896g, mg6Var.f404896g) && oy0.f.a(Integer.valueOf(this.f404897h), Integer.valueOf(mg6Var.f404897h)) && oy0.f.a(Integer.valueOf(this.f404898i), Integer.valueOf(mg6Var.f404898i)) && oy0.f.a(Integer.valueOf(this.f404899m), Integer.valueOf(mg6Var.f404899m)) && oy0.f.a(this.f404900n, mg6Var.f404900n) && oy0.f.a(Integer.valueOf(this.f404901o), Integer.valueOf(mg6Var.f404901o)) && oy0.f.a(this.f404902p, mg6Var.f404902p);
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
            String str = this.f404893d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f404894e);
            String str2 = this.f404895f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f404896g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f404897h);
            aVar.e(7, this.f404898i);
            aVar.e(8, this.f404899m);
            nh5 nh5Var = this.f404900n;
            if (nh5Var != null) {
                aVar.i(9, nh5Var.computeSize());
                this.f404900n.writeFields(aVar);
            }
            aVar.e(10, this.f404901o);
            String str4 = this.f404902p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f404893d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f404894e);
            String str6 = this.f404895f;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f404896g;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iE2 = iE + gl5.a.e(6, this.f404897h) + gl5.a.e(7, this.f404898i) + gl5.a.e(8, this.f404899m);
            nh5 nh5Var2 = this.f404900n;
            if (nh5Var2 != null) {
                iE2 += gl5.a.i(9, nh5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(10, this.f404901o);
            String str8 = this.f404902p;
            return str8 != null ? iE3 + gl5.a.j(11, str8) : iE3;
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
        mg6 mg6Var = (mg6) objArr[1];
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
                    mg6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                mg6Var.f404893d = aVar3.k(iIntValue);
                return 0;
            case 3:
                mg6Var.f404894e = aVar3.g(iIntValue);
                return 0;
            case 4:
                mg6Var.f404895f = aVar3.k(iIntValue);
                return 0;
            case 5:
                mg6Var.f404896g = aVar3.k(iIntValue);
                return 0;
            case 6:
                mg6Var.f404897h = aVar3.g(iIntValue);
                return 0;
            case 7:
                mg6Var.f404898i = aVar3.g(iIntValue);
                return 0;
            case 8:
                mg6Var.f404899m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    mg6Var.f404900n = nh5Var3;
                }
                return 0;
            case 10:
                mg6Var.f404901o = aVar3.g(iIntValue);
                return 0;
            case 11:
                mg6Var.f404902p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
