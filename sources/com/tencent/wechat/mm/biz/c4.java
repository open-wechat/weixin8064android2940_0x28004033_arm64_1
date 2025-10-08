package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class c4 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final c4 f203102g = new c4();

    /* renamed from: d, reason: collision with root package name */
    public String f203103d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203104e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203105f = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c4 parseFrom(byte[] bArr) {
        return (c4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) fVar;
        return oy0.f.a(this.f203103d, c4Var.f203103d) && oy0.f.a(this.f203104e, c4Var.f203104e) && oy0.f.a(this.f203105f, c4Var.f203105f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203103d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203104e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203105f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f203103d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f203104e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f203105f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
            this.f203103d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203104e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203105f = aVar3.k(iIntValue);
        return 0;
    }
}
