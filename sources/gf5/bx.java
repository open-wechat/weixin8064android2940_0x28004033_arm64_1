package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes8.dex */
public class bx extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f238707d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238708e;

    /* renamed from: f, reason: collision with root package name */
    public ax f238709f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238710g = new boolean[5];

    static {
        new bx();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bx)) {
            return false;
        }
        bx bxVar = (bx) fVar;
        return oy0.f.a(this.BaseRequest, bxVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f238707d), Integer.valueOf(bxVar.f238707d)) && oy0.f.a(this.f238708e, bxVar.f238708e) && oy0.f.a(this.f238709f, bxVar.f238709f);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f238710g[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238710g;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238707d);
            }
            com.tencent.mm.protobuf.g gVar = this.f238708e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            ax axVar = this.f238709f;
            if (axVar != null && zArr[4]) {
                aVar.i(4, axVar.computeSize());
                this.f238709f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iB = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[2]) {
                iB += gl5.a.e(2, this.f238707d);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238708e;
            if (gVar2 != null && zArr[3]) {
                iB += gl5.a.b(3, gVar2);
            }
            ax axVar2 = this.f238709f;
            return (axVar2 == null || !zArr[4]) ? iB : iB + gl5.a.i(4, axVar2.computeSize());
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
                wq4.jd jdVar3 = new wq4.jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                this.BaseRequest = jdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238707d = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238708e = aVar3.d(iIntValue);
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
            ax axVar3 = new ax();
            if (bArr2 != null && bArr2.length > 0) {
                axVar3.parseFrom(bArr2);
            }
            this.f238709f = axVar3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (bx) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f238710g[1] = true;
        return this;
    }
}
