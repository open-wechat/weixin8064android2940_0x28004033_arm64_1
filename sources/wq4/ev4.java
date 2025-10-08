package wq4;

/* loaded from: classes4.dex */
public class ev4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398530d;

    /* renamed from: e, reason: collision with root package name */
    public String f398531e;

    /* renamed from: f, reason: collision with root package name */
    public String f398532f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ev4)) {
            return false;
        }
        ev4 ev4Var = (ev4) fVar;
        return oy0.f.a(Integer.valueOf(this.f398530d), Integer.valueOf(ev4Var.f398530d)) && oy0.f.a(this.f398531e, ev4Var.f398531e) && oy0.f.a(this.f398532f, ev4Var.f398532f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398530d);
            String str = this.f398531e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398532f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398530d) + 0;
            String str3 = this.f398531e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f398532f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
        ev4 ev4Var = (ev4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ev4Var.f398530d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ev4Var.f398531e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ev4Var.f398532f = aVar3.k(iIntValue);
        return 0;
    }
}
