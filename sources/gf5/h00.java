package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class h00 extends yf5 {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f240489d;

    /* renamed from: e */
    public dz f240490e;

    /* renamed from: f */
    public String f240491f;

    /* renamed from: g */
    public long f240492g;

    /* renamed from: h */
    public final boolean[] f240493h = new boolean[6];

    static {
        new h00();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h00)) {
            return false;
        }
        h00 h00Var = (h00) fVar;
        return oy0.f.a(this.BaseResponse, h00Var.BaseResponse) && oy0.f.a(this.f240489d, h00Var.f240489d) && oy0.f.a(this.f240490e, h00Var.f240490e) && oy0.f.a(this.f240491f, h00Var.f240491f) && oy0.f.a(Long.valueOf(this.f240492g), Long.valueOf(h00Var.f240492g));
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f240493h[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240493h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f240489d;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            dz dzVar = this.f240490e;
            if (dzVar != null && zArr[3]) {
                aVar.i(3, dzVar.computeSize());
                this.f240490e.writeFields(aVar);
            }
            String str = this.f240491f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.h(5, this.f240492g);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240489d;
            if (gVar2 != null && zArr[2]) {
                iJ += gl5.a.b(2, gVar2);
            }
            dz dzVar2 = this.f240490e;
            if (dzVar2 != null && zArr[3]) {
                iJ += gl5.a.i(3, dzVar2.computeSize());
            }
            String str2 = this.f240491f;
            if (str2 != null && zArr[4]) {
                iJ += gl5.a.j(4, str2);
            }
            return zArr[5] ? iJ + gl5.a.h(5, this.f240492g) : iJ;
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
            this.f240489d = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f240491f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f240492g = aVar3.i(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            dz dzVar3 = new dz();
            if (bArr2 != null && bArr2.length > 0) {
                dzVar3.parseFrom(bArr2);
            }
            this.f240490e = dzVar3;
        }
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (h00) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f240493h[1] = true;
        return this;
    }
}
