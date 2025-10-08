package com.tencent.wechat.mm.brand_service;

/* loaded from: classes10.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203701d = "";

    /* renamed from: e, reason: collision with root package name */
    public boolean f203702e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f203703f = false;

    /* renamed from: g, reason: collision with root package name */
    public String f203704g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f203705h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f203706i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f203707m = 0;

    /* renamed from: n, reason: collision with root package name */
    public boolean f203708n = false;

    /* renamed from: o, reason: collision with root package name */
    public String f203709o = "";

    /* renamed from: p, reason: collision with root package name */
    public long f203710p = 0;

    static {
        new c();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c parseFrom(byte[] bArr) {
        return (c) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f203701d, cVar.f203701d) && oy0.f.a(Boolean.valueOf(this.f203702e), Boolean.valueOf(cVar.f203702e)) && oy0.f.a(Boolean.valueOf(this.f203703f), Boolean.valueOf(cVar.f203703f)) && oy0.f.a(this.f203704g, cVar.f203704g) && oy0.f.a(Long.valueOf(this.f203705h), Long.valueOf(cVar.f203705h)) && oy0.f.a(Integer.valueOf(this.f203706i), Integer.valueOf(cVar.f203706i)) && oy0.f.a(Integer.valueOf(this.f203707m), Integer.valueOf(cVar.f203707m)) && oy0.f.a(Boolean.valueOf(this.f203708n), Boolean.valueOf(cVar.f203708n)) && oy0.f.a(this.f203709o, cVar.f203709o) && oy0.f.a(Long.valueOf(this.f203710p), Long.valueOf(cVar.f203710p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203701d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f203702e);
            aVar.a(3, this.f203703f);
            String str2 = this.f203704g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f203705h);
            aVar.e(6, this.f203706i);
            aVar.e(7, this.f203707m);
            aVar.a(8, this.f203708n);
            String str3 = this.f203709o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.h(10, this.f203710p);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f203701d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.a(2, this.f203702e) + gl5.a.a(3, this.f203703f);
            String str5 = this.f203704g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            int iH = iJ + gl5.a.h(5, this.f203705h) + gl5.a.e(6, this.f203706i) + gl5.a.e(7, this.f203707m) + gl5.a.a(8, this.f203708n);
            String str6 = this.f203709o;
            if (str6 != null) {
                iH += gl5.a.j(9, str6);
            }
            return iH + gl5.a.h(10, this.f203710p);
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
                this.f203701d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203702e = aVar3.c(iIntValue);
                return 0;
            case 3:
                this.f203703f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f203704g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203705h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f203706i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203707m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203708n = aVar3.c(iIntValue);
                return 0;
            case 9:
                this.f203709o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203710p = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
