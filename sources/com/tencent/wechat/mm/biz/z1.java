package com.tencent.wechat.mm.biz;

/* loaded from: classes2.dex */
public class z1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203673d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203674e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203675f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f203676g = 0;

    static {
        new z1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z1 parseFrom(byte[] bArr) {
        return (z1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) fVar;
        return oy0.f.a(this.f203673d, z1Var.f203673d) && oy0.f.a(this.f203674e, z1Var.f203674e) && oy0.f.a(this.f203675f, z1Var.f203675f) && oy0.f.a(Long.valueOf(this.f203676g), Long.valueOf(z1Var.f203676g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203673d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203674e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203675f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f203676g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f203673d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f203674e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f203675f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f203676g);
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
            this.f203673d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203674e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203675f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f203676g = aVar3.i(iIntValue);
        return 0;
    }
}
