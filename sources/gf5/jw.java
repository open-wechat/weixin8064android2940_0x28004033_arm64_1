package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class jw extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f241419d;

    /* renamed from: e, reason: collision with root package name */
    public String f241420e;

    /* renamed from: f, reason: collision with root package name */
    public ow f241421f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241422g = new boolean[5];

    static {
        new jw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jw parseFrom(byte[] bArr) {
        return (jw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jw)) {
            return false;
        }
        jw jwVar = (jw) fVar;
        return oy0.f.a(this.BaseResponse, jwVar.BaseResponse) && oy0.f.a(this.f241419d, jwVar.f241419d) && oy0.f.a(this.f241420e, jwVar.f241420e) && oy0.f.a(this.f241421f, jwVar.f241421f);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f241422g[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241422g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f241419d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f241420e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            ow owVar = this.f241421f;
            if (owVar != null && zArr[4]) {
                aVar.i(4, owVar.computeSize());
                this.f241421f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            String str3 = this.f241419d;
            if (str3 != null && zArr[2]) {
                iJ += gl5.a.j(2, str3);
            }
            String str4 = this.f241420e;
            if (str4 != null && zArr[3]) {
                iJ += gl5.a.j(3, str4);
            }
            ow owVar2 = this.f241421f;
            return (owVar2 == null || !zArr[4]) ? iJ : iJ + gl5.a.i(4, owVar2.computeSize());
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
            this.f241419d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241420e = aVar3.k(iIntValue);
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
            ow owVar3 = new ow();
            if (bArr2 != null && bArr2.length > 0) {
                owVar3.parseFrom(bArr2);
            }
            this.f241421f = owVar3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f241422g[1] = true;
        return this;
    }
}
