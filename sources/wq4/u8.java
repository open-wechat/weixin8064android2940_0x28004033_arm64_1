package wq4;

/* loaded from: classes4.dex */
public class u8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411390d;

    /* renamed from: e, reason: collision with root package name */
    public long f411391e;

    /* renamed from: f, reason: collision with root package name */
    public int f411392f;

    /* renamed from: g, reason: collision with root package name */
    public String f411393g;

    /* renamed from: h, reason: collision with root package name */
    public int f411394h;

    /* renamed from: i, reason: collision with root package name */
    public int f411395i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u8)) {
            return false;
        }
        u8 u8Var = (u8) fVar;
        return oy0.f.a(this.f411390d, u8Var.f411390d) && oy0.f.a(Long.valueOf(this.f411391e), Long.valueOf(u8Var.f411391e)) && oy0.f.a(Integer.valueOf(this.f411392f), Integer.valueOf(u8Var.f411392f)) && oy0.f.a(this.f411393g, u8Var.f411393g) && oy0.f.a(Integer.valueOf(this.f411394h), Integer.valueOf(u8Var.f411394h)) && oy0.f.a(Integer.valueOf(this.f411395i), Integer.valueOf(u8Var.f411395i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411390d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f411391e);
            aVar.e(3, this.f411392f);
            String str2 = this.f411393g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f411394h);
            aVar.e(6, this.f411395i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f411390d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f411391e) + gl5.a.e(3, this.f411392f);
            String str4 = this.f411393g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            return iJ + gl5.a.e(5, this.f411394h) + gl5.a.e(6, this.f411395i);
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
        u8 u8Var = (u8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u8Var.f411390d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u8Var.f411391e = aVar3.i(iIntValue);
                return 0;
            case 3:
                u8Var.f411392f = aVar3.g(iIntValue);
                return 0;
            case 4:
                u8Var.f411393g = aVar3.k(iIntValue);
                return 0;
            case 5:
                u8Var.f411394h = aVar3.g(iIntValue);
                return 0;
            case 6:
                u8Var.f411395i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
