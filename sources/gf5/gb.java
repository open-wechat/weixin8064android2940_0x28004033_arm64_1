package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class gb extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f240288d;

    /* renamed from: e, reason: collision with root package name */
    public ls f240289e;

    /* renamed from: f, reason: collision with root package name */
    public int f240290f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240291g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240292h = new boolean[6];

    static {
        new gb();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gb)) {
            return false;
        }
        gb gbVar = (gb) fVar;
        return oy0.f.a(this.BaseResponse, gbVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f240288d), Integer.valueOf(gbVar.f240288d)) && oy0.f.a(this.f240289e, gbVar.f240289e) && oy0.f.a(Integer.valueOf(this.f240290f), Integer.valueOf(gbVar.f240290f)) && oy0.f.a(this.f240291g, gbVar.f240291g);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f240292h[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240292h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240288d);
            }
            ls lsVar = this.f240289e;
            if (lsVar != null && zArr[3]) {
                aVar.i(3, lsVar.computeSize());
                this.f240289e.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240290f);
            }
            com.tencent.mm.protobuf.g gVar = this.f240291g;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240288d);
            }
            ls lsVar2 = this.f240289e;
            if (lsVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, lsVar2.computeSize());
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f240290f);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240291g;
            return (gVar2 == null || !zArr[5]) ? iE : iE + gl5.a.b(5, gVar2);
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
            this.f240288d = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f240290f = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f240291g = aVar3.d(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ls lsVar3 = new ls();
            if (bArr2 != null && bArr2.length > 0) {
                lsVar3.parseFrom(bArr2);
            }
            this.f240289e = lsVar3;
        }
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (gb) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f240292h[1] = true;
        return this;
    }
}
