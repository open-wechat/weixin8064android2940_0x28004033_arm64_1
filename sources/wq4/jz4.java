package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class jz4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402765d;

    /* renamed from: e, reason: collision with root package name */
    public String f402766e;

    /* renamed from: f, reason: collision with root package name */
    public String f402767f;

    /* renamed from: g, reason: collision with root package name */
    public gy4 f402768g;

    /* renamed from: h, reason: collision with root package name */
    public e34 f402769h;

    /* renamed from: i, reason: collision with root package name */
    public String f402770i;

    /* renamed from: m, reason: collision with root package name */
    public xa0 f402771m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jz4)) {
            return false;
        }
        jz4 jz4Var = (jz4) fVar;
        return oy0.f.a(this.BaseResponse, jz4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402765d), Integer.valueOf(jz4Var.f402765d)) && oy0.f.a(this.f402766e, jz4Var.f402766e) && oy0.f.a(this.f402767f, jz4Var.f402767f) && oy0.f.a(this.f402768g, jz4Var.f402768g) && oy0.f.a(this.f402769h, jz4Var.f402769h) && oy0.f.a(this.f402770i, jz4Var.f402770i) && oy0.f.a(this.f402771m, jz4Var.f402771m);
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
            aVar.e(2, this.f402765d);
            String str = this.f402766e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402767f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            gy4 gy4Var = this.f402768g;
            if (gy4Var != null) {
                aVar.i(98, gy4Var.computeSize());
                this.f402768g.writeFields(aVar);
            }
            e34 e34Var = this.f402769h;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.f402769h.writeFields(aVar);
            }
            String str3 = this.f402770i;
            if (str3 != null) {
                aVar.j(100, str3);
            }
            xa0 xa0Var = this.f402771m;
            if (xa0Var != null) {
                aVar.i(101, xa0Var.computeSize());
                this.f402771m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402765d);
            String str4 = this.f402766e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f402767f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            gy4 gy4Var2 = this.f402768g;
            if (gy4Var2 != null) {
                i17 += gl5.a.i(98, gy4Var2.computeSize());
            }
            e34 e34Var2 = this.f402769h;
            if (e34Var2 != null) {
                i17 += gl5.a.i(99, e34Var2.computeSize());
            }
            String str6 = this.f402770i;
            if (str6 != null) {
                i17 += gl5.a.j(100, str6);
            }
            xa0 xa0Var2 = this.f402771m;
            return xa0Var2 != null ? i17 + gl5.a.i(101, xa0Var2.computeSize()) : i17;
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
        jz4 jz4Var = (jz4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                jz4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            jz4Var.f402765d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jz4Var.f402766e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            jz4Var.f402767f = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 98:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    gy4 gy4Var3 = new gy4();
                    if (bArr2 != null && bArr2.length > 0) {
                        gy4Var3.parseFrom(bArr2);
                    }
                    jz4Var.f402768g = gy4Var3;
                }
                return 0;
            case 99:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    e34 e34Var3 = new e34();
                    if (bArr3 != null && bArr3.length > 0) {
                        e34Var3.parseFrom(bArr3);
                    }
                    jz4Var.f402769h = e34Var3;
                }
                return 0;
            case 100:
                jz4Var.f402770i = aVar3.k(iIntValue);
                return 0;
            case 101:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    xa0 xa0Var3 = new xa0();
                    if (bArr4 != null && bArr4.length > 0) {
                        xa0Var3.parseFrom(bArr4);
                    }
                    jz4Var.f402771m = xa0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
