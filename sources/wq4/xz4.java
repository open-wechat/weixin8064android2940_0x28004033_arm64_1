package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xz4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414762d;

    /* renamed from: e, reason: collision with root package name */
    public String f414763e;

    /* renamed from: f, reason: collision with root package name */
    public String f414764f;

    /* renamed from: g, reason: collision with root package name */
    public String f414765g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f414766h;

    static {
        new xz4();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xz4)) {
            return false;
        }
        xz4 xz4Var = (xz4) fVar;
        return oy0.f.a(this.BaseResponse, xz4Var.BaseResponse) && oy0.f.a(this.f414762d, xz4Var.f414762d) && oy0.f.a(this.f414763e, xz4Var.f414763e) && oy0.f.a(this.f414764f, xz4Var.f414764f) && oy0.f.a(this.f414765g, xz4Var.f414765g) && oy0.f.a(this.f414766h, xz4Var.f414766h);
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xz4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f414762d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414763e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414764f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414765g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            nh5 nh5Var = this.f414766h;
            if (nh5Var != null) {
                aVar.i(6, nh5Var.computeSize());
                this.f414766h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f414762d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f414763e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f414764f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f414765g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            nh5 nh5Var2 = this.f414766h;
            return nh5Var2 != null ? i17 + gl5.a.i(6, nh5Var2.computeSize()) : i17;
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
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                this.f414762d = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f414763e = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f414764f = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f414765g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    this.f414766h = nh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (xz4) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
