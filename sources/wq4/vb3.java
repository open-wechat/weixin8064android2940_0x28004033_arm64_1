package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vb3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412394d;

    /* renamed from: e, reason: collision with root package name */
    public String f412395e;

    /* renamed from: f, reason: collision with root package name */
    public String f412396f;

    /* renamed from: g, reason: collision with root package name */
    public float f412397g;

    /* renamed from: h, reason: collision with root package name */
    public float f412398h;

    /* renamed from: i, reason: collision with root package name */
    public float f412399i;

    /* renamed from: m, reason: collision with root package name */
    public int f412400m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vb3)) {
            return false;
        }
        vb3 vb3Var = (vb3) fVar;
        return oy0.f.a(this.BaseResponse, vb3Var.BaseResponse) && oy0.f.a(this.f412394d, vb3Var.f412394d) && oy0.f.a(this.f412395e, vb3Var.f412395e) && oy0.f.a(this.f412396f, vb3Var.f412396f) && oy0.f.a(Float.valueOf(this.f412397g), Float.valueOf(vb3Var.f412397g)) && oy0.f.a(Float.valueOf(this.f412398h), Float.valueOf(vb3Var.f412398h)) && oy0.f.a(Float.valueOf(this.f412399i), Float.valueOf(vb3Var.f412399i)) && oy0.f.a(Integer.valueOf(this.f412400m), Integer.valueOf(vb3Var.f412400m));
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
            String str = this.f412394d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412395e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412396f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.d(5, this.f412397g);
            aVar.d(6, this.f412398h);
            aVar.d(7, this.f412399i);
            aVar.e(8, this.f412400m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f412394d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f412395e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f412396f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            return i17 + gl5.a.d(5, this.f412397g) + gl5.a.d(6, this.f412398h) + gl5.a.d(7, this.f412399i) + gl5.a.e(8, this.f412400m);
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
        vb3 vb3Var = (vb3) objArr[1];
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
                    vb3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                vb3Var.f412394d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vb3Var.f412395e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vb3Var.f412396f = aVar3.k(iIntValue);
                return 0;
            case 5:
                vb3Var.f412397g = aVar3.f(iIntValue);
                return 0;
            case 6:
                vb3Var.f412398h = aVar3.f(iIntValue);
                return 0;
            case 7:
                vb3Var.f412399i = aVar3.f(iIntValue);
                return 0;
            case 8:
                vb3Var.f412400m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
