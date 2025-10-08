package wq4;

/* loaded from: classes4.dex */
public class w66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f413192d;

    /* renamed from: e */
    public int f413193e;

    /* renamed from: f */
    public String f413194f;

    /* renamed from: g */
    public long f413195g;

    /* renamed from: h */
    public int f413196h;

    /* renamed from: i */
    public int f413197i;

    /* renamed from: m */
    public int f413198m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w66)) {
            return false;
        }
        w66 w66Var = (w66) fVar;
        return oy0.f.a(Long.valueOf(this.f413192d), Long.valueOf(w66Var.f413192d)) && oy0.f.a(Integer.valueOf(this.f413193e), Integer.valueOf(w66Var.f413193e)) && oy0.f.a(this.f413194f, w66Var.f413194f) && oy0.f.a(Long.valueOf(this.f413195g), Long.valueOf(w66Var.f413195g)) && oy0.f.a(Integer.valueOf(this.f413196h), Integer.valueOf(w66Var.f413196h)) && oy0.f.a(Integer.valueOf(this.f413197i), Integer.valueOf(w66Var.f413197i)) && oy0.f.a(Integer.valueOf(this.f413198m), Integer.valueOf(w66Var.f413198m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f413192d);
            aVar.e(2, this.f413193e);
            String str = this.f413194f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f413195g);
            aVar.e(5, this.f413196h);
            aVar.e(6, this.f413197i);
            aVar.e(7, this.f413198m);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f413192d) + 0 + gl5.a.e(2, this.f413193e);
            String str2 = this.f413194f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            return iH + gl5.a.h(4, this.f413195g) + gl5.a.e(5, this.f413196h) + gl5.a.e(6, this.f413197i) + gl5.a.e(7, this.f413198m);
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
        w66 w66Var = (w66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w66Var.f413192d = aVar3.i(iIntValue);
                return 0;
            case 2:
                w66Var.f413193e = aVar3.g(iIntValue);
                return 0;
            case 3:
                w66Var.f413194f = aVar3.k(iIntValue);
                return 0;
            case 4:
                w66Var.f413195g = aVar3.i(iIntValue);
                return 0;
            case 5:
                w66Var.f413196h = aVar3.g(iIntValue);
                return 0;
            case 6:
                w66Var.f413197i = aVar3.g(iIntValue);
                return 0;
            case 7:
                w66Var.f413198m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
