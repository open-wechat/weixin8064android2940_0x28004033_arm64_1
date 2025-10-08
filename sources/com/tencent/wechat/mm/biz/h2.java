package com.tencent.wechat.mm.biz;

/* loaded from: classes2.dex */
public class h2 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final h2 f203208h = new h2();

    /* renamed from: d, reason: collision with root package name */
    public int f203209d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f203210e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f203211f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f203212g = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) fVar;
        return oy0.f.a(Integer.valueOf(this.f203209d), Integer.valueOf(h2Var.f203209d)) && oy0.f.a(this.f203210e, h2Var.f203210e) && oy0.f.a(Integer.valueOf(this.f203211f), Integer.valueOf(h2Var.f203211f)) && oy0.f.a(Integer.valueOf(this.f203212g), Integer.valueOf(h2Var.f203212g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203209d);
            String str = this.f203210e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f203211f);
            aVar.e(4, this.f203212g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203209d) + 0;
            String str2 = this.f203210e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f203211f) + gl5.a.e(4, this.f203212g);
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
            this.f203209d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203210e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203211f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f203212g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (h2) super.parseFrom(bArr);
    }
}
