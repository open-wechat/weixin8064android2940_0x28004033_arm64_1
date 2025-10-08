package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mk6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404989d;

    /* renamed from: e, reason: collision with root package name */
    public String f404990e;

    /* renamed from: f, reason: collision with root package name */
    public ax3 f404991f;

    /* renamed from: g, reason: collision with root package name */
    public l6 f404992g;

    /* renamed from: h, reason: collision with root package name */
    public String f404993h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mk6)) {
            return false;
        }
        mk6 mk6Var = (mk6) fVar;
        return oy0.f.a(this.BaseResponse, mk6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404989d), Integer.valueOf(mk6Var.f404989d)) && oy0.f.a(this.f404990e, mk6Var.f404990e) && oy0.f.a(this.f404991f, mk6Var.f404991f) && oy0.f.a(this.f404992g, mk6Var.f404992g) && oy0.f.a(this.f404993h, mk6Var.f404993h);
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
            aVar.e(2, this.f404989d);
            String str = this.f404990e;
            if (str != null) {
                aVar.j(3, str);
            }
            ax3 ax3Var = this.f404991f;
            if (ax3Var != null) {
                aVar.i(4, ax3Var.computeSize());
                this.f404991f.writeFields(aVar);
            }
            l6 l6Var = this.f404992g;
            if (l6Var != null) {
                aVar.i(5, l6Var.computeSize());
                this.f404992g.writeFields(aVar);
            }
            String str2 = this.f404993h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404989d);
            String str3 = this.f404990e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            ax3 ax3Var2 = this.f404991f;
            if (ax3Var2 != null) {
                i17 += gl5.a.i(4, ax3Var2.computeSize());
            }
            l6 l6Var2 = this.f404992g;
            if (l6Var2 != null) {
                i17 += gl5.a.i(5, l6Var2.computeSize());
            }
            String str4 = this.f404993h;
            return str4 != null ? i17 + gl5.a.j(6, str4) : i17;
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
        mk6 mk6Var = (mk6) objArr[1];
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
                    mk6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                mk6Var.f404989d = aVar3.g(iIntValue);
                return 0;
            case 3:
                mk6Var.f404990e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ax3 ax3Var3 = new ax3();
                    if (bArr2 != null && bArr2.length > 0) {
                        ax3Var3.parseFrom(bArr2);
                    }
                    mk6Var.f404991f = ax3Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    l6 l6Var3 = new l6();
                    if (bArr3 != null && bArr3.length > 0) {
                        l6Var3.parseFrom(bArr3);
                    }
                    mk6Var.f404992g = l6Var3;
                }
                return 0;
            case 6:
                mk6Var.f404993h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
