package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class e2 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final e2 f203137m = new e2();

    /* renamed from: d, reason: collision with root package name */
    public int f203138d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203139e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203140f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203141g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203142h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203143i = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e2 parseFrom(byte[] bArr) {
        return (e2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) fVar;
        return oy0.f.a(Integer.valueOf(this.f203138d), Integer.valueOf(e2Var.f203138d)) && oy0.f.a(Integer.valueOf(this.f203139e), Integer.valueOf(e2Var.f203139e)) && oy0.f.a(Integer.valueOf(this.f203140f), Integer.valueOf(e2Var.f203140f)) && oy0.f.a(this.f203141g, e2Var.f203141g) && oy0.f.a(this.f203142h, e2Var.f203142h) && oy0.f.a(this.f203143i, e2Var.f203143i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203138d);
            aVar.e(2, this.f203139e);
            aVar.e(3, this.f203140f);
            String str = this.f203141g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f203142h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f203143i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203138d) + 0 + gl5.a.e(2, this.f203139e) + gl5.a.e(3, this.f203140f);
            String str4 = this.f203141g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            String str5 = this.f203142h;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f203143i;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
                this.f203138d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203139e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203140f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203141g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203142h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203143i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
