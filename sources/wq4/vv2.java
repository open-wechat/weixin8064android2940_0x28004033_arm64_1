package wq4;

/* loaded from: classes2.dex */
public class vv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f412894d;

    /* renamed from: e, reason: collision with root package name */
    public int f412895e;

    /* renamed from: f, reason: collision with root package name */
    public double f412896f;

    /* renamed from: g, reason: collision with root package name */
    public String f412897g;

    /* renamed from: h, reason: collision with root package name */
    public String f412898h;

    /* renamed from: i, reason: collision with root package name */
    public String f412899i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vv2)) {
            return false;
        }
        vv2 vv2Var = (vv2) fVar;
        return oy0.f.a(Long.valueOf(this.f412894d), Long.valueOf(vv2Var.f412894d)) && oy0.f.a(Integer.valueOf(this.f412895e), Integer.valueOf(vv2Var.f412895e)) && oy0.f.a(Double.valueOf(this.f412896f), Double.valueOf(vv2Var.f412896f)) && oy0.f.a(this.f412897g, vv2Var.f412897g) && oy0.f.a(this.f412898h, vv2Var.f412898h) && oy0.f.a(this.f412899i, vv2Var.f412899i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412894d);
            aVar.e(2, this.f412895e);
            aVar.c(3, this.f412896f);
            String str = this.f412897g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f412898h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f412899i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f412894d) + 0 + gl5.a.e(2, this.f412895e) + gl5.a.c(3, this.f412896f);
            String str4 = this.f412897g;
            if (str4 != null) {
                iH += gl5.a.j(4, str4);
            }
            String str5 = this.f412898h;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            String str6 = this.f412899i;
            return str6 != null ? iH + gl5.a.j(6, str6) : iH;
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
        vv2 vv2Var = (vv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vv2Var.f412894d = aVar3.i(iIntValue);
                return 0;
            case 2:
                vv2Var.f412895e = aVar3.g(iIntValue);
                return 0;
            case 3:
                vv2Var.f412896f = aVar3.e(iIntValue);
                return 0;
            case 4:
                vv2Var.f412897g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vv2Var.f412898h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vv2Var.f412899i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
