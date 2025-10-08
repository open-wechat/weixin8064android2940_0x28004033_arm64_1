package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class eb extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f239602d;

    /* renamed from: e, reason: collision with root package name */
    public int f239603e;

    /* renamed from: f, reason: collision with root package name */
    public int f239604f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239605g = new boolean[5];

    static {
        new eb();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eb)) {
            return false;
        }
        eb ebVar = (eb) fVar;
        return oy0.f.a(this.BaseResponse, ebVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f239602d), Integer.valueOf(ebVar.f239602d)) && oy0.f.a(Integer.valueOf(this.f239603e), Integer.valueOf(ebVar.f239603e)) && oy0.f.a(Integer.valueOf(this.f239604f), Integer.valueOf(ebVar.f239604f));
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f239605g[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new eb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239605g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239602d);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239603e);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239604f);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239602d);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239603e);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f239604f) : iE;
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f239602d = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f239603e = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f239604f = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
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

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (eb) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f239605g[1] = true;
        return this;
    }
}
