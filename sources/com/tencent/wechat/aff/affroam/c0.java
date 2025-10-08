package com.tencent.wechat.aff.affroam;

/* loaded from: classes11.dex */
public class c0 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final c0 f202407m = new c0();

    /* renamed from: d, reason: collision with root package name */
    public String f202408d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f202409e = "";

    /* renamed from: f, reason: collision with root package name */
    public boolean f202410f = false;

    /* renamed from: g, reason: collision with root package name */
    public long f202411g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f202412h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f202413i = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 parseFrom(byte[] bArr) {
        return (c0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) fVar;
        return oy0.f.a(this.f202408d, c0Var.f202408d) && oy0.f.a(this.f202409e, c0Var.f202409e) && oy0.f.a(Boolean.valueOf(this.f202410f), Boolean.valueOf(c0Var.f202410f)) && oy0.f.a(Long.valueOf(this.f202411g), Long.valueOf(c0Var.f202411g)) && oy0.f.a(Long.valueOf(this.f202412h), Long.valueOf(c0Var.f202412h)) && oy0.f.a(Long.valueOf(this.f202413i), Long.valueOf(c0Var.f202413i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202408d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f202409e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.a(3, this.f202410f);
            aVar.h(4, this.f202411g);
            aVar.h(5, this.f202412h);
            aVar.h(6, this.f202413i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f202408d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f202409e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.a(3, this.f202410f) + gl5.a.h(4, this.f202411g) + gl5.a.h(5, this.f202412h) + gl5.a.h(6, this.f202413i);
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
                this.f202408d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f202409e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f202410f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f202411g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f202412h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f202413i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
