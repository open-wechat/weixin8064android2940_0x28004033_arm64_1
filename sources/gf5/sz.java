package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class sz extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public rz f244436d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f244437e;

    /* renamed from: f, reason: collision with root package name */
    public String f244438f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244439g = new boolean[5];

    static {
        new sz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sz parseFrom(byte[] bArr) {
        return (sz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sz)) {
            return false;
        }
        sz szVar = (sz) fVar;
        return oy0.f.a(this.BaseResponse, szVar.BaseResponse) && oy0.f.a(this.f244436d, szVar.f244436d) && oy0.f.a(Boolean.valueOf(this.f244437e), Boolean.valueOf(szVar.f244437e)) && oy0.f.a(this.f244438f, szVar.f244438f);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f244439g[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244439g;
        int iA = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            rz rzVar = this.f244436d;
            if (rzVar != null && zArr[2]) {
                aVar.i(2, rzVar.computeSize());
                this.f244436d.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.a(3, this.f244437e);
            }
            String str = this.f244438f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iA = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            rz rzVar2 = this.f244436d;
            if (rzVar2 != null && zArr[2]) {
                iA += gl5.a.i(2, rzVar2.computeSize());
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f244437e);
            }
            String str2 = this.f244438f;
            return (str2 == null || !zArr[4]) ? iA : iA + gl5.a.j(4, str2);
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
                this.f244437e = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f244438f = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            rz rzVar3 = new rz();
            if (bArr2 != null && bArr2.length > 0) {
                rzVar3.parseFrom(bArr2);
            }
            this.f244436d = rzVar3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f244439g[1] = true;
        return this;
    }
}
