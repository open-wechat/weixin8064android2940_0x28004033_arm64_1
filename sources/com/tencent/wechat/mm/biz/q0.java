package com.tencent.wechat.mm.biz;

/* loaded from: classes12.dex */
public class q0 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final q0 f203414g = new q0();

    /* renamed from: d, reason: collision with root package name */
    public String f203415d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203416e = "";

    /* renamed from: f, reason: collision with root package name */
    public p0 f203417f = p0.ModeHide;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) fVar;
        return oy0.f.a(this.f203415d, q0Var.f203415d) && oy0.f.a(this.f203416e, q0Var.f203416e) && oy0.f.a(this.f203417f, q0Var.f203417f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203415d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203416e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f203417f.f203380d);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f203415d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f203416e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f203417f.f203380d);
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
            this.f203415d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203416e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        int iG = aVar3.g(iIntValue);
        this.f203417f = iG != 0 ? iG != 1 ? iG != 2 ? null : p0.ModeLiving : p0.ModeLiveEnd : p0.ModeHide;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (q0) super.parseFrom(bArr);
    }
}
