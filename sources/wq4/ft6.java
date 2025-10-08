package wq4;

/* loaded from: classes7.dex */
public class ft6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399372d;

    /* renamed from: e, reason: collision with root package name */
    public String f399373e;

    /* renamed from: f, reason: collision with root package name */
    public long f399374f;

    /* renamed from: g, reason: collision with root package name */
    public long f399375g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ft6)) {
            return false;
        }
        ft6 ft6Var = (ft6) fVar;
        return oy0.f.a(this.f399372d, ft6Var.f399372d) && oy0.f.a(this.f399373e, ft6Var.f399373e) && oy0.f.a(Long.valueOf(this.f399374f), Long.valueOf(ft6Var.f399374f)) && oy0.f.a(Long.valueOf(this.f399375g), Long.valueOf(ft6Var.f399375g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399372d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399373e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f399374f);
            aVar.h(4, this.f399375g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f399372d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f399373e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.h(3, this.f399374f) + gl5.a.h(4, this.f399375g);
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
        ft6 ft6Var = (ft6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ft6Var.f399372d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ft6Var.f399373e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ft6Var.f399374f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ft6Var.f399375g = aVar3.i(iIntValue);
        return 0;
    }
}
