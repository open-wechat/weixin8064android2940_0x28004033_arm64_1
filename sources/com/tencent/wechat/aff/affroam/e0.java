package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class e0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f202426d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f202427e = false;

    /* renamed from: f, reason: collision with root package name */
    public String f202428f = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f202429g = false;

    /* renamed from: h, reason: collision with root package name */
    public int f202430h = 0;

    static {
        new e0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) fVar;
        return oy0.f.a(Integer.valueOf(this.f202426d), Integer.valueOf(e0Var.f202426d)) && oy0.f.a(Boolean.valueOf(this.f202427e), Boolean.valueOf(e0Var.f202427e)) && oy0.f.a(this.f202428f, e0Var.f202428f) && oy0.f.a(Boolean.valueOf(this.f202429g), Boolean.valueOf(e0Var.f202429g)) && oy0.f.a(Integer.valueOf(this.f202430h), Integer.valueOf(e0Var.f202430h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f202426d);
            aVar.a(2, this.f202427e);
            String str = this.f202428f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f202429g);
            aVar.e(5, this.f202430h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f202426d) + 0 + gl5.a.a(2, this.f202427e);
            String str2 = this.f202428f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.a(4, this.f202429g) + gl5.a.e(5, this.f202430h);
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
            this.f202426d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202427e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f202428f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f202429g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f202430h = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (e0) super.parseFrom(bArr);
    }
}
