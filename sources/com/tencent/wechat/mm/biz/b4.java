package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class b4 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final b4 f203081h = new b4();

    /* renamed from: d, reason: collision with root package name */
    public String f203082d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203083e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203084f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203085g = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b4 parseFrom(byte[] bArr) {
        return (b4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b4)) {
            return false;
        }
        b4 b4Var = (b4) fVar;
        return oy0.f.a(this.f203082d, b4Var.f203082d) && oy0.f.a(this.f203083e, b4Var.f203083e) && oy0.f.a(this.f203084f, b4Var.f203084f) && oy0.f.a(this.f203085g, b4Var.f203085g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203082d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203083e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203084f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203085g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f203082d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f203083e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f203084f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f203085g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
            this.f203082d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203083e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203084f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f203085g = aVar3.k(iIntValue);
        return 0;
    }
}
