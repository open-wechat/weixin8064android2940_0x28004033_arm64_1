package com.tencent.wechat.mm.biz;

/* loaded from: classes8.dex */
public class k2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f203277d = 0;

    /* renamed from: e */
    public String f203278e = "";

    /* renamed from: f */
    public String f203279f = "";

    /* renamed from: g */
    public int f203280g = 0;

    /* renamed from: h */
    public String f203281h = "";

    /* renamed from: i */
    public int f203282i = 0;

    static {
        new k2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public k2 parseFrom(byte[] bArr) {
        return (k2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) fVar;
        return oy0.f.a(Long.valueOf(this.f203277d), Long.valueOf(k2Var.f203277d)) && oy0.f.a(this.f203278e, k2Var.f203278e) && oy0.f.a(this.f203279f, k2Var.f203279f) && oy0.f.a(Integer.valueOf(this.f203280g), Integer.valueOf(k2Var.f203280g)) && oy0.f.a(this.f203281h, k2Var.f203281h) && oy0.f.a(Integer.valueOf(this.f203282i), Integer.valueOf(k2Var.f203282i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203277d);
            String str = this.f203278e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203279f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f203280g);
            String str3 = this.f203281h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f203282i);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f203277d) + 0;
            String str4 = this.f203278e;
            if (str4 != null) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f203279f;
            if (str5 != null) {
                iH += gl5.a.j(3, str5);
            }
            int iE = iH + gl5.a.e(4, this.f203280g);
            String str6 = this.f203281h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f203282i);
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
                this.f203277d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f203278e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203279f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203280g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203281h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203282i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
