package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class wn4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413563d;

    /* renamed from: e, reason: collision with root package name */
    public String f413564e;

    /* renamed from: f, reason: collision with root package name */
    public String f413565f;

    /* renamed from: g, reason: collision with root package name */
    public String f413566g;

    /* renamed from: h, reason: collision with root package name */
    public String f413567h;

    /* renamed from: i, reason: collision with root package name */
    public dy4 f413568i;

    /* renamed from: m, reason: collision with root package name */
    public cq4 f413569m;

    /* renamed from: n, reason: collision with root package name */
    public up3 f413570n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wn4)) {
            return false;
        }
        wn4 wn4Var = (wn4) fVar;
        return oy0.f.a(this.BaseResponse, wn4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413563d), Integer.valueOf(wn4Var.f413563d)) && oy0.f.a(this.f413564e, wn4Var.f413564e) && oy0.f.a(this.f413565f, wn4Var.f413565f) && oy0.f.a(this.f413566g, wn4Var.f413566g) && oy0.f.a(this.f413567h, wn4Var.f413567h) && oy0.f.a(this.f413568i, wn4Var.f413568i) && oy0.f.a(this.f413569m, wn4Var.f413569m) && oy0.f.a(this.f413570n, wn4Var.f413570n);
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
            aVar.e(2, this.f413563d);
            String str = this.f413564e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f413565f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f413566g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f413567h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            dy4 dy4Var = this.f413568i;
            if (dy4Var != null) {
                aVar.i(7, dy4Var.computeSize());
                this.f413568i.writeFields(aVar);
            }
            cq4 cq4Var = this.f413569m;
            if (cq4Var != null) {
                aVar.i(8, cq4Var.computeSize());
                this.f413569m.writeFields(aVar);
            }
            up3 up3Var = this.f413570n;
            if (up3Var != null) {
                aVar.i(9, up3Var.computeSize());
                this.f413570n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413563d);
            String str5 = this.f413564e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f413565f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f413566g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f413567h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            dy4 dy4Var2 = this.f413568i;
            if (dy4Var2 != null) {
                i17 += gl5.a.i(7, dy4Var2.computeSize());
            }
            cq4 cq4Var2 = this.f413569m;
            if (cq4Var2 != null) {
                i17 += gl5.a.i(8, cq4Var2.computeSize());
            }
            up3 up3Var2 = this.f413570n;
            return up3Var2 != null ? i17 + gl5.a.i(9, up3Var2.computeSize()) : i17;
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
        wn4 wn4Var = (wn4) objArr[1];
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
                    wn4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wn4Var.f413563d = aVar3.g(iIntValue);
                return 0;
            case 3:
                wn4Var.f413564e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wn4Var.f413565f = aVar3.k(iIntValue);
                return 0;
            case 5:
                wn4Var.f413566g = aVar3.k(iIntValue);
                return 0;
            case 6:
                wn4Var.f413567h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    dy4 dy4Var3 = new dy4();
                    if (bArr2 != null && bArr2.length > 0) {
                        dy4Var3.parseFrom(bArr2);
                    }
                    wn4Var.f413568i = dy4Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    cq4 cq4Var3 = new cq4();
                    if (bArr3 != null && bArr3.length > 0) {
                        cq4Var3.parseFrom(bArr3);
                    }
                    wn4Var.f413569m = cq4Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    up3 up3Var3 = new up3();
                    if (bArr4 != null && bArr4.length > 0) {
                        up3Var3.parseFrom(bArr4);
                    }
                    wn4Var.f413570n = up3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
