package wq4;

/* loaded from: classes4.dex */
public class h85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400613d;

    /* renamed from: e, reason: collision with root package name */
    public String f400614e;

    /* renamed from: f, reason: collision with root package name */
    public String f400615f;

    /* renamed from: g, reason: collision with root package name */
    public long f400616g;

    /* renamed from: h, reason: collision with root package name */
    public long f400617h;

    /* renamed from: i, reason: collision with root package name */
    public int f400618i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h85)) {
            return false;
        }
        h85 h85Var = (h85) fVar;
        return oy0.f.a(this.f400613d, h85Var.f400613d) && oy0.f.a(this.f400614e, h85Var.f400614e) && oy0.f.a(this.f400615f, h85Var.f400615f) && oy0.f.a(Long.valueOf(this.f400616g), Long.valueOf(h85Var.f400616g)) && oy0.f.a(Long.valueOf(this.f400617h), Long.valueOf(h85Var.f400617h)) && oy0.f.a(Integer.valueOf(this.f400618i), Integer.valueOf(h85Var.f400618i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400613d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400614e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400615f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f400616g);
            aVar.h(5, this.f400617h);
            aVar.e(6, this.f400618i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f400613d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f400614e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f400615f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f400616g) + gl5.a.h(5, this.f400617h) + gl5.a.e(6, this.f400618i);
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
        h85 h85Var = (h85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                h85Var.f400613d = aVar3.k(iIntValue);
                return 0;
            case 2:
                h85Var.f400614e = aVar3.k(iIntValue);
                return 0;
            case 3:
                h85Var.f400615f = aVar3.k(iIntValue);
                return 0;
            case 4:
                h85Var.f400616g = aVar3.i(iIntValue);
                return 0;
            case 5:
                h85Var.f400617h = aVar3.i(iIntValue);
                return 0;
            case 6:
                h85Var.f400618i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
