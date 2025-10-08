package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class m2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203321d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f203322e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203323f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203324g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f203325h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f203326i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f203327m = 0;

    static {
        new m2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m2 parseFrom(byte[] bArr) {
        return (m2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) fVar;
        return oy0.f.a(Integer.valueOf(this.f203321d), Integer.valueOf(m2Var.f203321d)) && oy0.f.a(this.f203322e, m2Var.f203322e) && oy0.f.a(this.f203323f, m2Var.f203323f) && oy0.f.a(this.f203324g, m2Var.f203324g) && oy0.f.a(Integer.valueOf(this.f203325h), Integer.valueOf(m2Var.f203325h)) && oy0.f.a(Integer.valueOf(this.f203326i), Integer.valueOf(m2Var.f203326i)) && oy0.f.a(Integer.valueOf(this.f203327m), Integer.valueOf(m2Var.f203327m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203321d);
            String str = this.f203322e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203323f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f203324g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f203325h);
            aVar.e(6, this.f203326i);
            aVar.e(7, this.f203327m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203321d) + 0;
            String str4 = this.f203322e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f203323f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f203324g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            return iE + gl5.a.e(5, this.f203325h) + gl5.a.e(6, this.f203326i) + gl5.a.e(7, this.f203327m);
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
                this.f203321d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203322e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203323f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203324g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203325h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203326i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203327m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
