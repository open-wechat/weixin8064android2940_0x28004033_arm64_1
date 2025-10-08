package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gk5 extends yf5 {

    /* renamed from: d */
    public uc4 f400001d;

    /* renamed from: e */
    public tl3 f400002e;

    /* renamed from: f */
    public ul3 f400003f;

    /* renamed from: g */
    public String f400004g;

    /* renamed from: h */
    public int f400005h;

    /* renamed from: i */
    public h6 f400006i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gk5)) {
            return false;
        }
        gk5 gk5Var = (gk5) fVar;
        return oy0.f.a(this.BaseResponse, gk5Var.BaseResponse) && oy0.f.a(this.f400001d, gk5Var.f400001d) && oy0.f.a(this.f400002e, gk5Var.f400002e) && oy0.f.a(this.f400003f, gk5Var.f400003f) && oy0.f.a(this.f400004g, gk5Var.f400004g) && oy0.f.a(Integer.valueOf(this.f400005h), Integer.valueOf(gk5Var.f400005h)) && oy0.f.a(this.f400006i, gk5Var.f400006i);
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
            uc4 uc4Var = this.f400001d;
            if (uc4Var != null) {
                aVar.i(2, uc4Var.computeSize());
                this.f400001d.writeFields(aVar);
            }
            tl3 tl3Var = this.f400002e;
            if (tl3Var != null) {
                aVar.i(3, tl3Var.computeSize());
                this.f400002e.writeFields(aVar);
            }
            ul3 ul3Var = this.f400003f;
            if (ul3Var != null) {
                aVar.i(4, ul3Var.computeSize());
                this.f400003f.writeFields(aVar);
            }
            String str = this.f400004g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f400005h);
            h6 h6Var = this.f400006i;
            if (h6Var != null) {
                aVar.i(7, h6Var.computeSize());
                this.f400006i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            uc4 uc4Var2 = this.f400001d;
            if (uc4Var2 != null) {
                i17 += gl5.a.i(2, uc4Var2.computeSize());
            }
            tl3 tl3Var2 = this.f400002e;
            if (tl3Var2 != null) {
                i17 += gl5.a.i(3, tl3Var2.computeSize());
            }
            ul3 ul3Var2 = this.f400003f;
            if (ul3Var2 != null) {
                i17 += gl5.a.i(4, ul3Var2.computeSize());
            }
            String str2 = this.f400004g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            int iE = i17 + gl5.a.e(6, this.f400005h);
            h6 h6Var2 = this.f400006i;
            return h6Var2 != null ? iE + gl5.a.i(7, h6Var2.computeSize()) : iE;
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
        gk5 gk5Var = (gk5) objArr[1];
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
                    gk5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    uc4 uc4Var3 = new uc4();
                    if (bArr2 != null && bArr2.length > 0) {
                        uc4Var3.parseFrom(bArr2);
                    }
                    gk5Var.f400001d = uc4Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    tl3 tl3Var3 = new tl3();
                    if (bArr3 != null && bArr3.length > 0) {
                        tl3Var3.parseFrom(bArr3);
                    }
                    gk5Var.f400002e = tl3Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ul3 ul3Var3 = new ul3();
                    if (bArr4 != null && bArr4.length > 0) {
                        ul3Var3.parseFrom(bArr4);
                    }
                    gk5Var.f400003f = ul3Var3;
                }
                return 0;
            case 5:
                gk5Var.f400004g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gk5Var.f400005h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    h6 h6Var3 = new h6();
                    if (bArr5 != null && bArr5.length > 0) {
                        h6Var3.parseFrom(bArr5);
                    }
                    gk5Var.f400006i = h6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
