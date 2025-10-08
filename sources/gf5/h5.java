package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class h5 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240559e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f240560f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f240558d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240561g = new boolean[5];

    static {
        new h5();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) fVar;
        return oy0.f.a(this.BaseResponse, h5Var.BaseResponse) && oy0.f.a(this.f240558d, h5Var.f240558d) && oy0.f.a(this.f240559e, h5Var.f240559e) && oy0.f.a(Boolean.valueOf(this.f240560f), Boolean.valueOf(h5Var.f240560f));
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f240561g[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240558d;
        boolean[] zArr = this.f240561g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f240559e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.a(4, this.f240560f);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f240559e;
            if (gVar2 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar2);
            }
            return zArr[4] ? iG + gl5.a.a(4, this.f240560f) : iG;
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
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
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
                this.f240559e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f240560f = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            m4 m4Var = new m4();
            if (bArr2 != null && bArr2.length > 0) {
                m4Var.parseFrom(bArr2);
            }
            linkedList.add(m4Var);
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (h5) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f240561g[1] = true;
        return this;
    }
}
