package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class s0 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final s0 f203472i = new s0();

    /* renamed from: d, reason: collision with root package name */
    public int f203473d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203474e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f203475f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203476g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203477h = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s0 parseFrom(byte[] bArr) {
        return (s0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) fVar;
        return oy0.f.a(Integer.valueOf(this.f203473d), Integer.valueOf(s0Var.f203473d)) && oy0.f.a(Integer.valueOf(this.f203474e), Integer.valueOf(s0Var.f203474e)) && oy0.f.a(Long.valueOf(this.f203475f), Long.valueOf(s0Var.f203475f)) && oy0.f.a(this.f203476g, s0Var.f203476g) && oy0.f.a(this.f203477h, s0Var.f203477h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203473d);
            aVar.e(2, this.f203474e);
            aVar.h(3, this.f203475f);
            String str = this.f203476g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f203477h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203473d) + 0 + gl5.a.e(2, this.f203474e) + gl5.a.h(3, this.f203475f);
            String str3 = this.f203476g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f203477h;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
            this.f203473d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203474e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203475f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203476g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f203477h = aVar3.k(iIntValue);
        return 0;
    }
}
