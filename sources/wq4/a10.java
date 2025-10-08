package wq4;

/* loaded from: classes7.dex */
public class a10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f394355d;

    /* renamed from: e, reason: collision with root package name */
    public int f394356e;

    /* renamed from: f, reason: collision with root package name */
    public String f394357f;

    /* renamed from: g, reason: collision with root package name */
    public String f394358g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a10)) {
            return false;
        }
        a10 a10Var = (a10) fVar;
        return oy0.f.a(Long.valueOf(this.f394355d), Long.valueOf(a10Var.f394355d)) && oy0.f.a(Integer.valueOf(this.f394356e), Integer.valueOf(a10Var.f394356e)) && oy0.f.a(this.f394357f, a10Var.f394357f) && oy0.f.a(this.f394358g, a10Var.f394358g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f394355d);
            aVar.e(2, this.f394356e);
            String str = this.f394357f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f394358g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f394355d) + 0 + gl5.a.e(2, this.f394356e);
            String str3 = this.f394357f;
            if (str3 != null) {
                iH += gl5.a.j(3, str3);
            }
            String str4 = this.f394358g;
            return str4 != null ? iH + gl5.a.j(4, str4) : iH;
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
        a10 a10Var = (a10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a10Var.f394355d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a10Var.f394356e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a10Var.f394357f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        a10Var.f394358g = aVar3.k(iIntValue);
        return 0;
    }
}
