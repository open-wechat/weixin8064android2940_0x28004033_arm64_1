package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class vi0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public yi0 f412543d;

    /* renamed from: e, reason: collision with root package name */
    public si0 f412544e;

    /* renamed from: f, reason: collision with root package name */
    public ti0 f412545f;

    /* renamed from: g, reason: collision with root package name */
    public String f412546g;

    /* renamed from: h, reason: collision with root package name */
    public int f412547h;

    /* renamed from: i, reason: collision with root package name */
    public int f412548i;

    /* renamed from: m, reason: collision with root package name */
    public String f412549m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f412550n;

    static {
        new vi0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vi0)) {
            return false;
        }
        vi0 vi0Var = (vi0) fVar;
        return oy0.f.a(this.BaseResponse, vi0Var.BaseResponse) && oy0.f.a(this.f412543d, vi0Var.f412543d) && oy0.f.a(this.f412544e, vi0Var.f412544e) && oy0.f.a(this.f412545f, vi0Var.f412545f) && oy0.f.a(this.f412546g, vi0Var.f412546g) && oy0.f.a(Integer.valueOf(this.f412547h), Integer.valueOf(vi0Var.f412547h)) && oy0.f.a(Integer.valueOf(this.f412548i), Integer.valueOf(vi0Var.f412548i)) && oy0.f.a(this.f412549m, vi0Var.f412549m) && oy0.f.a(Boolean.valueOf(this.f412550n), Boolean.valueOf(vi0Var.f412550n));
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vi0();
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
            yi0 yi0Var = this.f412543d;
            if (yi0Var != null) {
                aVar.i(2, yi0Var.computeSize());
                this.f412543d.writeFields(aVar);
            }
            si0 si0Var = this.f412544e;
            if (si0Var != null) {
                aVar.i(3, si0Var.computeSize());
                this.f412544e.writeFields(aVar);
            }
            ti0 ti0Var = this.f412545f;
            if (ti0Var != null) {
                aVar.i(4, ti0Var.computeSize());
                this.f412545f.writeFields(aVar);
            }
            String str = this.f412546g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f412547h);
            aVar.e(7, this.f412548i);
            String str2 = this.f412549m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.a(9, this.f412550n);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            yi0 yi0Var2 = this.f412543d;
            if (yi0Var2 != null) {
                i17 += gl5.a.i(2, yi0Var2.computeSize());
            }
            si0 si0Var2 = this.f412544e;
            if (si0Var2 != null) {
                i17 += gl5.a.i(3, si0Var2.computeSize());
            }
            ti0 ti0Var2 = this.f412545f;
            if (ti0Var2 != null) {
                i17 += gl5.a.i(4, ti0Var2.computeSize());
            }
            String str3 = this.f412546g;
            if (str3 != null) {
                i17 += gl5.a.j(5, str3);
            }
            int iE = i17 + gl5.a.e(6, this.f412547h) + gl5.a.e(7, this.f412548i);
            String str4 = this.f412549m;
            if (str4 != null) {
                iE += gl5.a.j(8, str4);
            }
            return iE + gl5.a.a(9, this.f412550n);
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
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    yi0 yi0Var3 = new yi0();
                    if (bArr2 != null && bArr2.length > 0) {
                        yi0Var3.parseFrom(bArr2);
                    }
                    this.f412543d = yi0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    si0 si0Var3 = new si0();
                    if (bArr3 != null && bArr3.length > 0) {
                        si0Var3.parseFrom(bArr3);
                    }
                    this.f412544e = si0Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ti0 ti0Var3 = new ti0();
                    if (bArr4 != null && bArr4.length > 0) {
                        ti0Var3.parseFrom(bArr4);
                    }
                    this.f412545f = ti0Var3;
                }
                return 0;
            case 5:
                this.f412546g = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f412547h = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f412548i = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f412549m = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f412550n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (vi0) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
