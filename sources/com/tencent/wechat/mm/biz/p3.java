package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class p3 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final p3 f203408i = new p3();

    /* renamed from: d, reason: collision with root package name */
    public String f203409d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203410e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203411f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203412g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f203413h = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p3 parseFrom(byte[] bArr) {
        return (p3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) fVar;
        return oy0.f.a(this.f203409d, p3Var.f203409d) && oy0.f.a(this.f203410e, p3Var.f203410e) && oy0.f.a(this.f203411f, p3Var.f203411f) && oy0.f.a(this.f203412g, p3Var.f203412g) && oy0.f.a(Integer.valueOf(this.f203413h), Integer.valueOf(p3Var.f203413h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203409d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203410e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203411f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203412g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f203413h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f203409d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f203410e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f203411f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f203412g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f203413h);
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
            this.f203409d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203410e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203411f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203412g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f203413h = aVar3.g(iIntValue);
        return 0;
    }
}
