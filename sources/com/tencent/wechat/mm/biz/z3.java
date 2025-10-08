package com.tencent.wechat.mm.biz;

/* loaded from: classes8.dex */
public class z3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f203679d = 0;

    /* renamed from: e */
    public int f203680e = 0;

    /* renamed from: f */
    public int f203681f = 0;

    /* renamed from: g */
    public int f203682g = 0;

    /* renamed from: h */
    public int f203683h = 0;

    /* renamed from: i */
    public int f203684i = 0;

    /* renamed from: m */
    public int f203685m = 0;

    /* renamed from: n */
    public int f203686n = 0;

    /* renamed from: o */
    public int f203687o = 0;

    static {
        new z3();
    }

    public int b() {
        return this.f203686n;
    }

    public int c() {
        return this.f203687o;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) fVar;
        return oy0.f.a(Integer.valueOf(this.f203679d), Integer.valueOf(z3Var.f203679d)) && oy0.f.a(Integer.valueOf(this.f203680e), Integer.valueOf(z3Var.f203680e)) && oy0.f.a(Integer.valueOf(this.f203681f), Integer.valueOf(z3Var.f203681f)) && oy0.f.a(Integer.valueOf(this.f203682g), Integer.valueOf(z3Var.f203682g)) && oy0.f.a(Integer.valueOf(this.f203683h), Integer.valueOf(z3Var.f203683h)) && oy0.f.a(Integer.valueOf(this.f203684i), Integer.valueOf(z3Var.f203684i)) && oy0.f.a(Integer.valueOf(this.f203685m), Integer.valueOf(z3Var.f203685m)) && oy0.f.a(Integer.valueOf(this.f203686n), Integer.valueOf(z3Var.f203686n)) && oy0.f.a(Integer.valueOf(this.f203687o), Integer.valueOf(z3Var.f203687o));
    }

    public int d() {
        return this.f203684i;
    }

    public int e() {
        return this.f203680e;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: f */
    public z3 parseFrom(byte[] bArr) {
        return (z3) super.parseFrom(bArr);
    }

    public int getCommentCount() {
        return this.f203682g;
    }

    public int getFollowTime() {
        return this.f203679d;
    }

    public int getLikeCount() {
        return this.f203681f;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203679d);
            aVar.e(2, this.f203680e);
            aVar.e(3, this.f203681f);
            aVar.e(4, this.f203682g);
            aVar.e(5, this.f203683h);
            aVar.e(6, this.f203684i);
            aVar.e(7, this.f203685m);
            aVar.e(8, this.f203686n);
            aVar.e(9, this.f203687o);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203679d) + 0 + gl5.a.e(2, this.f203680e) + gl5.a.e(3, this.f203681f) + gl5.a.e(4, this.f203682g) + gl5.a.e(5, this.f203683h) + gl5.a.e(6, this.f203684i) + gl5.a.e(7, this.f203685m) + gl5.a.e(8, this.f203686n) + gl5.a.e(9, this.f203687o);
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
                this.f203679d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203680e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203681f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203682g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203683h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203684i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203685m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203686n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203687o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
