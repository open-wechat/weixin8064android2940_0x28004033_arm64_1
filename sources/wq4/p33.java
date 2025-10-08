package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p33 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407022d;

    /* renamed from: e, reason: collision with root package name */
    public String f407023e;

    /* renamed from: f, reason: collision with root package name */
    public gs f407024f;

    /* renamed from: g, reason: collision with root package name */
    public int f407025g;

    /* renamed from: h, reason: collision with root package name */
    public ml5 f407026h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p33)) {
            return false;
        }
        p33 p33Var = (p33) fVar;
        return oy0.f.a(this.BaseResponse, p33Var.BaseResponse) && oy0.f.a(this.f407022d, p33Var.f407022d) && oy0.f.a(this.f407023e, p33Var.f407023e) && oy0.f.a(this.f407024f, p33Var.f407024f) && oy0.f.a(Integer.valueOf(this.f407025g), Integer.valueOf(p33Var.f407025g)) && oy0.f.a(this.f407026h, p33Var.f407026h);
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
            String str = this.f407022d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407023e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            gs gsVar = this.f407024f;
            if (gsVar != null) {
                aVar.i(4, gsVar.computeSize());
                this.f407024f.writeFields(aVar);
            }
            aVar.e(5, this.f407025g);
            ml5 ml5Var = this.f407026h;
            if (ml5Var != null) {
                aVar.i(6, ml5Var.computeSize());
                this.f407026h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f407022d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f407023e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            gs gsVar2 = this.f407024f;
            if (gsVar2 != null) {
                i17 += gl5.a.i(4, gsVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f407025g);
            ml5 ml5Var2 = this.f407026h;
            return ml5Var2 != null ? iE + gl5.a.i(6, ml5Var2.computeSize()) : iE;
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
        p33 p33Var = (p33) objArr[1];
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
                    p33Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                p33Var.f407022d = aVar3.k(iIntValue);
                return 0;
            case 3:
                p33Var.f407023e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    gs gsVar3 = new gs();
                    if (bArr2 != null && bArr2.length > 0) {
                        gsVar3.parseFrom(bArr2);
                    }
                    p33Var.f407024f = gsVar3;
                }
                return 0;
            case 5:
                p33Var.f407025g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ml5 ml5Var3 = new ml5();
                    if (bArr3 != null && bArr3.length > 0) {
                        ml5Var3.parseFrom(bArr3);
                    }
                    p33Var.f407026h = ml5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
