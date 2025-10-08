package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sk3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409948d;

    /* renamed from: e, reason: collision with root package name */
    public int f409949e;

    /* renamed from: f, reason: collision with root package name */
    public String f409950f;

    /* renamed from: g, reason: collision with root package name */
    public i74 f409951g;

    /* renamed from: h, reason: collision with root package name */
    public int f409952h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sk3)) {
            return false;
        }
        sk3 sk3Var = (sk3) fVar;
        return oy0.f.a(this.BaseResponse, sk3Var.BaseResponse) && oy0.f.a(this.f409948d, sk3Var.f409948d) && oy0.f.a(Integer.valueOf(this.f409949e), Integer.valueOf(sk3Var.f409949e)) && oy0.f.a(this.f409950f, sk3Var.f409950f) && oy0.f.a(this.f409951g, sk3Var.f409951g) && oy0.f.a(Integer.valueOf(this.f409952h), Integer.valueOf(sk3Var.f409952h));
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
            String str = this.f409948d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f409949e);
            String str2 = this.f409950f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            i74 i74Var = this.f409951g;
            if (i74Var != null) {
                aVar.i(5, i74Var.computeSize());
                this.f409951g.writeFields(aVar);
            }
            aVar.e(6, this.f409952h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f409948d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f409949e);
            String str4 = this.f409950f;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            i74 i74Var2 = this.f409951g;
            if (i74Var2 != null) {
                iE += gl5.a.i(5, i74Var2.computeSize());
            }
            return iE + gl5.a.e(6, this.f409952h);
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
        sk3 sk3Var = (sk3) objArr[1];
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
                    sk3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                sk3Var.f409948d = aVar3.k(iIntValue);
                return 0;
            case 3:
                sk3Var.f409949e = aVar3.g(iIntValue);
                return 0;
            case 4:
                sk3Var.f409950f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    i74 i74Var3 = new i74();
                    if (bArr2 != null && bArr2.length > 0) {
                        i74Var3.parseFrom(bArr2);
                    }
                    sk3Var.f409951g = i74Var3;
                }
                return 0;
            case 6:
                sk3Var.f409952h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
