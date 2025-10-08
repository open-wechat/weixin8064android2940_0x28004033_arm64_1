package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class s extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f202574d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f202575e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f202576f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f202577g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f202578h = false;

    /* renamed from: i, reason: collision with root package name */
    public long f202579i = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f202580m = 0;

    static {
        new s();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s parseFrom(byte[] bArr) {
        return (s) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s)) {
            return false;
        }
        s sVar = (s) fVar;
        return oy0.f.a(this.f202574d, sVar.f202574d) && oy0.f.a(Long.valueOf(this.f202575e), Long.valueOf(sVar.f202575e)) && oy0.f.a(Long.valueOf(this.f202576f), Long.valueOf(sVar.f202576f)) && oy0.f.a(Long.valueOf(this.f202577g), Long.valueOf(sVar.f202577g)) && oy0.f.a(Boolean.valueOf(this.f202578h), Boolean.valueOf(sVar.f202578h)) && oy0.f.a(Long.valueOf(this.f202579i), Long.valueOf(sVar.f202579i)) && oy0.f.a(Long.valueOf(this.f202580m), Long.valueOf(sVar.f202580m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202574d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f202575e);
            aVar.h(3, this.f202576f);
            aVar.h(4, this.f202577g);
            aVar.a(5, this.f202578h);
            aVar.h(6, this.f202579i);
            aVar.h(8, this.f202580m);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f202574d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f202575e) + gl5.a.h(3, this.f202576f) + gl5.a.h(4, this.f202577g) + gl5.a.a(5, this.f202578h) + gl5.a.h(6, this.f202579i) + gl5.a.h(8, this.f202580m);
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
                this.f202574d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f202575e = aVar3.i(iIntValue);
                return 0;
            case 3:
                this.f202576f = aVar3.i(iIntValue);
                return 0;
            case 4:
                this.f202577g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f202578h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f202579i = aVar3.i(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                this.f202580m = aVar3.i(iIntValue);
                return 0;
        }
    }
}
