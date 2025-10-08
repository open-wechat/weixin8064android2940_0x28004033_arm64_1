package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class y40 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public w60 f246306d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f246307e;

    /* renamed from: f, reason: collision with root package name */
    public String f246308f;

    /* renamed from: g, reason: collision with root package name */
    public int f246309g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246310h = new boolean[6];

    static {
        new y40();
    }

    public w60 b() {
        return this.f246310h[2] ? this.f246306d : new w60();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y40)) {
            return false;
        }
        y40 y40Var = (y40) fVar;
        return oy0.f.a(this.BaseResponse, y40Var.BaseResponse) && oy0.f.a(this.f246306d, y40Var.f246306d) && oy0.f.a(Boolean.valueOf(this.f246307e), Boolean.valueOf(y40Var.f246307e)) && oy0.f.a(this.f246308f, y40Var.f246308f) && oy0.f.a(Integer.valueOf(this.f246309g), Integer.valueOf(y40Var.f246309g));
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f246310h[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f246310h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            w60 w60Var = this.f246306d;
            if (w60Var != null && zArr[2]) {
                aVar.i(2, w60Var.computeSize());
                this.f246306d.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246307e);
            }
            String str = this.f246308f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246309g);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            w60 w60Var2 = this.f246306d;
            if (w60Var2 != null && zArr[2]) {
                iJ += gl5.a.i(2, w60Var2.computeSize());
            }
            if (zArr[3]) {
                iJ += gl5.a.a(3, this.f246307e);
            }
            String str2 = this.f246308f;
            if (str2 != null && zArr[4]) {
                iJ += gl5.a.j(4, str2);
            }
            return zArr[5] ? iJ + gl5.a.e(5, this.f246309g) : iJ;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                wq4.kd kdVar3 = new wq4.kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                this.BaseResponse = kdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f246307e = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f246308f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f246309g = aVar3.g(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            w60 w60Var3 = new w60();
            if (bArr2 != null && bArr2.length > 0) {
                w60Var3.parseFrom(bArr2);
            }
            this.f246306d = w60Var3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (y40) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f246310h[1] = true;
        return this;
    }
}
