package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409595d;

    /* renamed from: e, reason: collision with root package name */
    public String f409596e;

    /* renamed from: f, reason: collision with root package name */
    public ln3 f409597f;

    /* renamed from: g, reason: collision with root package name */
    public String f409598g;

    /* renamed from: h, reason: collision with root package name */
    public String f409599h;

    /* renamed from: i, reason: collision with root package name */
    public op f409600i;

    /* renamed from: m, reason: collision with root package name */
    public fl4 f409601m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f409602n;

    /* renamed from: o, reason: collision with root package name */
    public gn3 f409603o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s45)) {
            return false;
        }
        s45 s45Var = (s45) fVar;
        return oy0.f.a(this.BaseResponse, s45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409595d), Integer.valueOf(s45Var.f409595d)) && oy0.f.a(this.f409596e, s45Var.f409596e) && oy0.f.a(this.f409597f, s45Var.f409597f) && oy0.f.a(this.f409598g, s45Var.f409598g) && oy0.f.a(this.f409599h, s45Var.f409599h) && oy0.f.a(this.f409600i, s45Var.f409600i) && oy0.f.a(this.f409601m, s45Var.f409601m) && oy0.f.a(Boolean.valueOf(this.f409602n), Boolean.valueOf(s45Var.f409602n)) && oy0.f.a(this.f409603o, s45Var.f409603o);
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
            aVar.e(2, this.f409595d);
            String str = this.f409596e;
            if (str != null) {
                aVar.j(3, str);
            }
            ln3 ln3Var = this.f409597f;
            if (ln3Var != null) {
                aVar.i(4, ln3Var.computeSize());
                this.f409597f.writeFields(aVar);
            }
            String str2 = this.f409598g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f409599h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            op opVar = this.f409600i;
            if (opVar != null) {
                aVar.i(7, opVar.computeSize());
                this.f409600i.writeFields(aVar);
            }
            fl4 fl4Var = this.f409601m;
            if (fl4Var != null) {
                aVar.i(8, fl4Var.computeSize());
                this.f409601m.writeFields(aVar);
            }
            aVar.a(9, this.f409602n);
            gn3 gn3Var = this.f409603o;
            if (gn3Var != null) {
                aVar.i(10, gn3Var.computeSize());
                this.f409603o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409595d);
            String str4 = this.f409596e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            ln3 ln3Var2 = this.f409597f;
            if (ln3Var2 != null) {
                i17 += gl5.a.i(4, ln3Var2.computeSize());
            }
            String str5 = this.f409598g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            String str6 = this.f409599h;
            if (str6 != null) {
                i17 += gl5.a.j(6, str6);
            }
            op opVar2 = this.f409600i;
            if (opVar2 != null) {
                i17 += gl5.a.i(7, opVar2.computeSize());
            }
            fl4 fl4Var2 = this.f409601m;
            if (fl4Var2 != null) {
                i17 += gl5.a.i(8, fl4Var2.computeSize());
            }
            int iA = i17 + gl5.a.a(9, this.f409602n);
            gn3 gn3Var2 = this.f409603o;
            return gn3Var2 != null ? iA + gl5.a.i(10, gn3Var2.computeSize()) : iA;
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
        s45 s45Var = (s45) objArr[1];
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
                    s45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                s45Var.f409595d = aVar3.g(iIntValue);
                return 0;
            case 3:
                s45Var.f409596e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ln3 ln3Var3 = new ln3();
                    if (bArr2 != null && bArr2.length > 0) {
                        ln3Var3.parseFrom(bArr2);
                    }
                    s45Var.f409597f = ln3Var3;
                }
                return 0;
            case 5:
                s45Var.f409598g = aVar3.k(iIntValue);
                return 0;
            case 6:
                s45Var.f409599h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    op opVar3 = new op();
                    if (bArr3 != null && bArr3.length > 0) {
                        opVar3.parseFrom(bArr3);
                    }
                    s45Var.f409600i = opVar3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    fl4 fl4Var3 = new fl4();
                    if (bArr4 != null && bArr4.length > 0) {
                        fl4Var3.parseFrom(bArr4);
                    }
                    s45Var.f409601m = fl4Var3;
                }
                return 0;
            case 9:
                s45Var.f409602n = aVar3.c(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    gn3 gn3Var3 = new gn3();
                    if (bArr5 != null && bArr5.length > 0) {
                        gn3Var3.parseFrom(bArr5);
                    }
                    s45Var.f409603o = gn3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
