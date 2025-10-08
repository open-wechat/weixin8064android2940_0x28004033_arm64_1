package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ln0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404251d;

    /* renamed from: e, reason: collision with root package name */
    public int f404252e;

    /* renamed from: f, reason: collision with root package name */
    public String f404253f;

    /* renamed from: g, reason: collision with root package name */
    public int f404254g;

    /* renamed from: h, reason: collision with root package name */
    public String f404255h;

    /* renamed from: i, reason: collision with root package name */
    public sv1 f404256i;

    /* renamed from: m, reason: collision with root package name */
    public int f404257m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ln0)) {
            return false;
        }
        ln0 ln0Var = (ln0) fVar;
        return oy0.f.a(this.BaseResponse, ln0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404251d), Integer.valueOf(ln0Var.f404251d)) && oy0.f.a(Integer.valueOf(this.f404252e), Integer.valueOf(ln0Var.f404252e)) && oy0.f.a(this.f404253f, ln0Var.f404253f) && oy0.f.a(Integer.valueOf(this.f404254g), Integer.valueOf(ln0Var.f404254g)) && oy0.f.a(this.f404255h, ln0Var.f404255h) && oy0.f.a(this.f404256i, ln0Var.f404256i) && oy0.f.a(Integer.valueOf(this.f404257m), Integer.valueOf(ln0Var.f404257m));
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
            aVar.e(2, this.f404251d);
            aVar.e(3, this.f404252e);
            String str = this.f404253f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f404254g);
            String str2 = this.f404255h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            sv1 sv1Var = this.f404256i;
            if (sv1Var != null) {
                aVar.i(7, sv1Var.computeSize());
                this.f404256i.writeFields(aVar);
            }
            aVar.e(16, this.f404257m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404251d) + gl5.a.e(3, this.f404252e);
            String str3 = this.f404253f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f404254g);
            String str4 = this.f404255h;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            sv1 sv1Var2 = this.f404256i;
            if (sv1Var2 != null) {
                iE += gl5.a.i(7, sv1Var2.computeSize());
            }
            return iE + gl5.a.e(16, this.f404257m);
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
        ln0 ln0Var = (ln0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 16) {
            ln0Var.f404257m = aVar3.g(iIntValue);
            return 0;
        }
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
                    ln0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ln0Var.f404251d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ln0Var.f404252e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ln0Var.f404253f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ln0Var.f404254g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ln0Var.f404255h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    sv1 sv1Var3 = new sv1();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv1Var3.parseFrom(bArr2);
                    }
                    ln0Var.f404256i = sv1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
