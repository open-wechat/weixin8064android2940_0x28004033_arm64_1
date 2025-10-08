package com.tencent.wechat.aff.affroam;

/* loaded from: classes4.dex */
public class r extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f202563d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f202564e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f202565f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f202566g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f202567h = false;

    static {
        new r();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(this.f202563d, rVar.f202563d) && oy0.f.a(this.f202564e, rVar.f202564e) && oy0.f.a(Long.valueOf(this.f202565f), Long.valueOf(rVar.f202565f)) && oy0.f.a(Long.valueOf(this.f202566g), Long.valueOf(rVar.f202566g)) && oy0.f.a(Boolean.valueOf(this.f202567h), Boolean.valueOf(rVar.f202567h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202563d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f202564e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f202565f);
            aVar.h(4, this.f202566g);
            aVar.a(5, this.f202567h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f202563d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f202564e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.h(3, this.f202565f) + gl5.a.h(4, this.f202566g) + gl5.a.a(5, this.f202567h);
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
            this.f202563d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202564e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f202565f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f202566g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f202567h = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (r) super.parseFrom(bArr);
    }
}
