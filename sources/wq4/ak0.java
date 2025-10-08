package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ak0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394838d;

    /* renamed from: e, reason: collision with root package name */
    public String f394839e;

    /* renamed from: f, reason: collision with root package name */
    public String f394840f;

    /* renamed from: g, reason: collision with root package name */
    public String f394841g;

    /* renamed from: h, reason: collision with root package name */
    public String f394842h;

    /* renamed from: i, reason: collision with root package name */
    public cq3 f394843i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ak0)) {
            return false;
        }
        ak0 ak0Var = (ak0) fVar;
        return oy0.f.a(this.BaseResponse, ak0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f394838d), Integer.valueOf(ak0Var.f394838d)) && oy0.f.a(this.f394839e, ak0Var.f394839e) && oy0.f.a(this.f394840f, ak0Var.f394840f) && oy0.f.a(this.f394841g, ak0Var.f394841g) && oy0.f.a(this.f394842h, ak0Var.f394842h) && oy0.f.a(this.f394843i, ak0Var.f394843i);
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
            aVar.e(2, this.f394838d);
            String str = this.f394839e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f394840f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f394841g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f394842h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            cq3 cq3Var = this.f394843i;
            if (cq3Var != null) {
                aVar.i(7, cq3Var.computeSize());
                this.f394843i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394838d);
            String str5 = this.f394839e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f394840f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f394841g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f394842h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            cq3 cq3Var2 = this.f394843i;
            return cq3Var2 != null ? i17 + gl5.a.i(7, cq3Var2.computeSize()) : i17;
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
        ak0 ak0Var = (ak0) objArr[1];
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
                    ak0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ak0Var.f394838d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ak0Var.f394839e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ak0Var.f394840f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ak0Var.f394841g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ak0Var.f394842h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    cq3 cq3Var3 = new cq3();
                    if (bArr2 != null && bArr2.length > 0) {
                        cq3Var3.parseFrom(bArr2);
                    }
                    ak0Var.f394843i = cq3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
