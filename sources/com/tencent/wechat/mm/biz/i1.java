package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class i1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203241d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203242e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f203243f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203244g = "";

    static {
        new i1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i1 parseFrom(byte[] bArr) {
        return (i1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203241d), Integer.valueOf(i1Var.f203241d)) && oy0.f.a(Integer.valueOf(this.f203242e), Integer.valueOf(i1Var.f203242e)) && oy0.f.a(this.f203243f, i1Var.f203243f) && oy0.f.a(this.f203244g, i1Var.f203244g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203241d);
            aVar.e(2, this.f203242e);
            String str = this.f203243f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f203244g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203241d) + 0 + gl5.a.e(2, this.f203242e);
            String str3 = this.f203243f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f203244g;
            return str4 != null ? iE + gl5.a.j(4, str4) : iE;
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
            this.f203241d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203242e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203243f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f203244g = aVar3.k(iIntValue);
        return 0;
    }
}
