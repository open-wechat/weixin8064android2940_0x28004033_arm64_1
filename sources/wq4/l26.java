package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l26 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f403692d;

    /* renamed from: e */
    public String f403693e;

    /* renamed from: f */
    public int f403694f;

    /* renamed from: g */
    public r95 f403695g;

    /* renamed from: h */
    public o16 f403696h;

    /* renamed from: i */
    public long f403697i;

    /* renamed from: m */
    public String f403698m;

    /* renamed from: n */
    public int f403699n;

    /* renamed from: o */
    public int f403700o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l26)) {
            return false;
        }
        l26 l26Var = (l26) fVar;
        return oy0.f.a(this.f403692d, l26Var.f403692d) && oy0.f.a(this.f403693e, l26Var.f403693e) && oy0.f.a(Integer.valueOf(this.f403694f), Integer.valueOf(l26Var.f403694f)) && oy0.f.a(this.f403695g, l26Var.f403695g) && oy0.f.a(this.f403696h, l26Var.f403696h) && oy0.f.a(Long.valueOf(this.f403697i), Long.valueOf(l26Var.f403697i)) && oy0.f.a(this.f403698m, l26Var.f403698m) && oy0.f.a(Integer.valueOf(this.f403699n), Integer.valueOf(l26Var.f403699n)) && oy0.f.a(Integer.valueOf(this.f403700o), Integer.valueOf(l26Var.f403700o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403692d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403693e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f403694f);
            r95 r95Var = this.f403695g;
            if (r95Var != null) {
                aVar.i(4, r95Var.computeSize());
                this.f403695g.writeFields(aVar);
            }
            o16 o16Var = this.f403696h;
            if (o16Var != null) {
                aVar.i(5, o16Var.computeSize());
                this.f403696h.writeFields(aVar);
            }
            aVar.h(6, this.f403697i);
            String str3 = this.f403698m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f403699n);
            aVar.e(9, this.f403700o);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f403692d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f403693e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f403694f);
            r95 r95Var2 = this.f403695g;
            if (r95Var2 != null) {
                iE += gl5.a.i(4, r95Var2.computeSize());
            }
            o16 o16Var2 = this.f403696h;
            if (o16Var2 != null) {
                iE += gl5.a.i(5, o16Var2.computeSize());
            }
            int iH = iE + gl5.a.h(6, this.f403697i);
            String str6 = this.f403698m;
            if (str6 != null) {
                iH += gl5.a.j(7, str6);
            }
            return iH + gl5.a.e(8, this.f403699n) + gl5.a.e(9, this.f403700o);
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
        l26 l26Var = (l26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l26Var.f403692d = aVar3.k(iIntValue);
                return 0;
            case 2:
                l26Var.f403693e = aVar3.k(iIntValue);
                return 0;
            case 3:
                l26Var.f403694f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    r95 r95Var3 = new r95();
                    if (bArr != null && bArr.length > 0) {
                        r95Var3.parseFrom(bArr);
                    }
                    l26Var.f403695g = r95Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    o16 o16Var3 = new o16();
                    if (bArr2 != null && bArr2.length > 0) {
                        o16Var3.parseFrom(bArr2);
                    }
                    l26Var.f403696h = o16Var3;
                }
                return 0;
            case 6:
                l26Var.f403697i = aVar3.i(iIntValue);
                return 0;
            case 7:
                l26Var.f403698m = aVar3.k(iIntValue);
                return 0;
            case 8:
                l26Var.f403699n = aVar3.g(iIntValue);
                return 0;
            case 9:
                l26Var.f403700o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
