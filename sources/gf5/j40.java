package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class j40 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f241214d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241215e;

    /* renamed from: f, reason: collision with root package name */
    public h40 f241216f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241217g = new boolean[5];

    static {
        new j40();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j40)) {
            return false;
        }
        j40 j40Var = (j40) fVar;
        return oy0.f.a(this.BaseResponse, j40Var.BaseResponse) && oy0.f.a(this.f241214d, j40Var.f241214d) && oy0.f.a(this.f241215e, j40Var.f241215e) && oy0.f.a(this.f241216f, j40Var.f241216f);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f241217g[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241217g;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f241214d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f241215e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            h40 h40Var = this.f241216f;
            if (h40Var != null && zArr[4]) {
                aVar.i(4, h40Var.computeSize());
                this.f241216f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iB = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            String str2 = this.f241214d;
            if (str2 != null && zArr[2]) {
                iB += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241215e;
            if (gVar2 != null && zArr[3]) {
                iB += gl5.a.b(3, gVar2);
            }
            h40 h40Var2 = this.f241216f;
            return (h40Var2 == null || !zArr[4]) ? iB : iB + gl5.a.i(4, h40Var2.computeSize());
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
        if (iIntValue == 2) {
            this.f241214d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241215e = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            h40 h40Var3 = new h40();
            if (bArr2 != null && bArr2.length > 0) {
                h40Var3.parseFrom(bArr2);
            }
            this.f241216f = h40Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (j40) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f241217g[1] = true;
        return this;
    }
}
