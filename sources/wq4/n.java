package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class n extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405287d = 268513600;

    /* renamed from: e, reason: collision with root package name */
    public String f405288e = "\u8bf7\u6c42\u4e0d\u6210\u529f\uff0c\u8bf7\u7a0d\u5019\u518d\u8bd5";

    /* renamed from: f, reason: collision with root package name */
    public String f405289f;

    /* renamed from: g, reason: collision with root package name */
    public String f405290g;

    /* renamed from: h, reason: collision with root package name */
    public g0 f405291h;

    /* renamed from: i, reason: collision with root package name */
    public a f405292i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(this.BaseResponse, nVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405287d), Integer.valueOf(nVar.f405287d)) && oy0.f.a(this.f405288e, nVar.f405288e) && oy0.f.a(this.f405289f, nVar.f405289f) && oy0.f.a(this.f405290g, nVar.f405290g) && oy0.f.a(this.f405291h, nVar.f405291h) && oy0.f.a(this.f405292i, nVar.f405292i);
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
            aVar.e(2, this.f405287d);
            String str = this.f405288e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f405289f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405290g;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            g0 g0Var = this.f405291h;
            if (g0Var != null) {
                aVar.i(7, g0Var.computeSize());
                this.f405291h.writeFields(aVar);
            }
            a aVar2 = this.f405292i;
            if (aVar2 != null) {
                aVar.i(8, aVar2.computeSize());
                this.f405292i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405287d);
            String str4 = this.f405288e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f405289f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f405290g;
            if (str6 != null) {
                i17 += gl5.a.j(6, str6);
            }
            g0 g0Var2 = this.f405291h;
            if (g0Var2 != null) {
                i17 += gl5.a.i(7, g0Var2.computeSize());
            }
            a aVar3 = this.f405292i;
            return aVar3 != null ? i17 + gl5.a.i(8, aVar3.computeSize()) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        n nVar = (n) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    nVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                nVar.f405287d = aVar5.g(iIntValue);
                return 0;
            case 3:
                nVar.f405288e = aVar5.k(iIntValue);
                return 0;
            case 4:
                nVar.f405289f = aVar5.k(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                nVar.f405290g = aVar5.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    g0 g0Var3 = new g0();
                    if (bArr2 != null && bArr2.length > 0) {
                        g0Var3.parseFrom(bArr2);
                    }
                    nVar.f405291h = g0Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    a aVar6 = new a();
                    if (bArr3 != null && bArr3.length > 0) {
                        aVar6.parseFrom(bArr3);
                    }
                    nVar.f405292i = aVar6;
                }
                return 0;
        }
    }
}
