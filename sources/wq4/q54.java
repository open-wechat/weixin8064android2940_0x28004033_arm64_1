package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408044d;

    /* renamed from: e, reason: collision with root package name */
    public String f408045e;

    /* renamed from: f, reason: collision with root package name */
    public String f408046f;

    /* renamed from: g, reason: collision with root package name */
    public String f408047g;

    /* renamed from: h, reason: collision with root package name */
    public String f408048h;

    /* renamed from: i, reason: collision with root package name */
    public String f408049i;

    /* renamed from: m, reason: collision with root package name */
    public c64 f408050m;

    /* renamed from: n, reason: collision with root package name */
    public xw3 f408051n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q54)) {
            return false;
        }
        q54 q54Var = (q54) fVar;
        return oy0.f.a(this.f408044d, q54Var.f408044d) && oy0.f.a(this.f408045e, q54Var.f408045e) && oy0.f.a(this.f408046f, q54Var.f408046f) && oy0.f.a(this.f408047g, q54Var.f408047g) && oy0.f.a(this.f408048h, q54Var.f408048h) && oy0.f.a(this.f408049i, q54Var.f408049i) && oy0.f.a(this.f408050m, q54Var.f408050m) && oy0.f.a(this.f408051n, q54Var.f408051n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408044d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408045e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f408046f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f408047g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f408048h;
            if (str5 != null) {
                aVar.j(2, str5);
            }
            String str6 = this.f408049i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            c64 c64Var = this.f408050m;
            if (c64Var != null) {
                aVar.i(7, c64Var.computeSize());
                this.f408050m.writeFields(aVar);
            }
            xw3 xw3Var = this.f408051n;
            if (xw3Var != null) {
                aVar.i(8, xw3Var.computeSize());
                this.f408051n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f408044d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f408045e;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f408046f;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f408047g;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            String str11 = this.f408048h;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f408049i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            c64 c64Var2 = this.f408050m;
            if (c64Var2 != null) {
                iJ += gl5.a.i(7, c64Var2.computeSize());
            }
            xw3 xw3Var2 = this.f408051n;
            return xw3Var2 != null ? iJ + gl5.a.i(8, xw3Var2.computeSize()) : iJ;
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
        q54 q54Var = (q54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q54Var.f408044d = aVar3.k(iIntValue);
                return 0;
            case 2:
                q54Var.f408048h = aVar3.k(iIntValue);
                return 0;
            case 3:
                q54Var.f408045e = aVar3.k(iIntValue);
                return 0;
            case 4:
                q54Var.f408046f = aVar3.k(iIntValue);
                return 0;
            case 5:
                q54Var.f408047g = aVar3.k(iIntValue);
                return 0;
            case 6:
                q54Var.f408049i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c64 c64Var3 = new c64();
                    if (bArr != null && bArr.length > 0) {
                        c64Var3.parseFrom(bArr);
                    }
                    q54Var.f408050m = c64Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xw3 xw3Var3 = new xw3();
                    if (bArr2 != null && bArr2.length > 0) {
                        xw3Var3.parseFrom(bArr2);
                    }
                    q54Var.f408051n = xw3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
