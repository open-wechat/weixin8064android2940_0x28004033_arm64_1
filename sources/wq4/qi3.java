package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class qi3 extends yf5 {

    /* renamed from: d */
    public long f408285d;

    /* renamed from: e */
    public long f408286e;

    /* renamed from: f */
    public String f408287f;

    /* renamed from: g */
    public String f408288g;

    /* renamed from: i */
    public String f408290i;

    /* renamed from: m */
    public e20 f408291m;

    /* renamed from: n */
    public ey6 f408292n;

    /* renamed from: p */
    public hy6 f408294p;

    /* renamed from: h */
    public boolean f408289h = false;

    /* renamed from: o */
    public boolean f408293o = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qi3)) {
            return false;
        }
        qi3 qi3Var = (qi3) fVar;
        return oy0.f.a(this.BaseResponse, qi3Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f408285d), Long.valueOf(qi3Var.f408285d)) && oy0.f.a(Long.valueOf(this.f408286e), Long.valueOf(qi3Var.f408286e)) && oy0.f.a(this.f408287f, qi3Var.f408287f) && oy0.f.a(this.f408288g, qi3Var.f408288g) && oy0.f.a(Boolean.valueOf(this.f408289h), Boolean.valueOf(qi3Var.f408289h)) && oy0.f.a(this.f408290i, qi3Var.f408290i) && oy0.f.a(this.f408291m, qi3Var.f408291m) && oy0.f.a(this.f408292n, qi3Var.f408292n) && oy0.f.a(Boolean.valueOf(this.f408293o), Boolean.valueOf(qi3Var.f408293o)) && oy0.f.a(this.f408294p, qi3Var.f408294p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.h(2, this.f408285d);
            aVar.h(3, this.f408286e);
            String str = this.f408287f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f408288g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.a(6, this.f408289h);
            String str3 = this.f408290i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            e20 e20Var = this.f408291m;
            if (e20Var != null) {
                aVar.i(8, e20Var.computeSize());
                this.f408291m.writeFields(aVar);
            }
            ey6 ey6Var = this.f408292n;
            if (ey6Var != null) {
                aVar.i(9, ey6Var.computeSize());
                this.f408292n.writeFields(aVar);
            }
            aVar.a(10, this.f408293o);
            hy6 hy6Var = this.f408294p;
            if (hy6Var != null) {
                aVar.i(11, hy6Var.computeSize());
                this.f408294p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f408285d) + gl5.a.h(3, this.f408286e);
            String str4 = this.f408287f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f408288g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iA = i17 + gl5.a.a(6, this.f408289h);
            String str6 = this.f408290i;
            if (str6 != null) {
                iA += gl5.a.j(7, str6);
            }
            e20 e20Var2 = this.f408291m;
            if (e20Var2 != null) {
                iA += gl5.a.i(8, e20Var2.computeSize());
            }
            ey6 ey6Var2 = this.f408292n;
            if (ey6Var2 != null) {
                iA += gl5.a.i(9, ey6Var2.computeSize());
            }
            int iA2 = iA + gl5.a.a(10, this.f408293o);
            hy6 hy6Var2 = this.f408294p;
            return hy6Var2 != null ? iA2 + gl5.a.i(11, hy6Var2.computeSize()) : iA2;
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
        qi3 qi3Var = (qi3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    qi3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                qi3Var.f408285d = aVar3.i(iIntValue);
                return 0;
            case 3:
                qi3Var.f408286e = aVar3.i(iIntValue);
                return 0;
            case 4:
                qi3Var.f408287f = aVar3.k(iIntValue);
                return 0;
            case 5:
                qi3Var.f408288g = aVar3.k(iIntValue);
                return 0;
            case 6:
                qi3Var.f408289h = aVar3.c(iIntValue);
                return 0;
            case 7:
                qi3Var.f408290i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    e20 e20Var3 = new e20();
                    if (bArr2 != null && bArr2.length > 0) {
                        e20Var3.parseFrom(bArr2);
                    }
                    qi3Var.f408291m = e20Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ey6 ey6Var3 = new ey6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ey6Var3.parseFrom(bArr3);
                    }
                    qi3Var.f408292n = ey6Var3;
                }
                return 0;
            case 10:
                qi3Var.f408293o = aVar3.c(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    hy6 hy6Var3 = new hy6();
                    if (bArr4 != null && bArr4.length > 0) {
                        hy6Var3.parseFrom(bArr4);
                    }
                    qi3Var.f408294p = hy6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
