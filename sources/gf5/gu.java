package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class gu extends yf5 {

    /* renamed from: h, reason: collision with root package name */
    public static final gu f240451h = new gu();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240452d;

    /* renamed from: f, reason: collision with root package name */
    public int f240454f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f240453e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240455g = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gu)) {
            return false;
        }
        gu guVar = (gu) fVar;
        return oy0.f.a(this.BaseResponse, guVar.BaseResponse) && oy0.f.a(this.f240452d, guVar.f240452d) && oy0.f.a(this.f240453e, guVar.f240453e) && oy0.f.a(Integer.valueOf(this.f240454f), Integer.valueOf(guVar.f240454f));
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f240455g[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240453e;
        boolean[] zArr = this.f240455g;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f240452d;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            aVar.g(3, 8, linkedList);
            if (zArr[4]) {
                aVar.e(4, this.f240454f);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iB = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240452d;
            if (gVar2 != null && zArr[2]) {
                iB += gl5.a.b(2, gVar2);
            }
            int iG = iB + gl5.a.g(3, 8, linkedList);
            return zArr[4] ? iG + gl5.a.e(4, this.f240454f) : iG;
        }
        if (i16 == 2) {
            linkedList.clear();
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
            this.f240452d = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f240454f = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            mu muVar = new mu();
            if (bArr2 != null && bArr2.length > 0) {
                muVar.parseFrom(bArr2);
            }
            linkedList.add(muVar);
        }
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (gu) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f240455g[1] = true;
        return this;
    }
}
