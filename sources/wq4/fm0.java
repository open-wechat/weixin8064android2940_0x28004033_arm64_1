package wq4;

/* loaded from: classes3.dex */
public class fm0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399162d;

    /* renamed from: e, reason: collision with root package name */
    public String f399163e;

    /* renamed from: f, reason: collision with root package name */
    public int f399164f;

    /* renamed from: g, reason: collision with root package name */
    public int f399165g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fm0)) {
            return false;
        }
        fm0 fm0Var = (fm0) fVar;
        return oy0.f.a(Integer.valueOf(this.f399162d), Integer.valueOf(fm0Var.f399162d)) && oy0.f.a(this.f399163e, fm0Var.f399163e) && oy0.f.a(Integer.valueOf(this.f399164f), Integer.valueOf(fm0Var.f399164f)) && oy0.f.a(Integer.valueOf(this.f399165g), Integer.valueOf(fm0Var.f399165g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399162d);
            String str = this.f399163e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399164f);
            aVar.e(4, this.f399165g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399162d) + 0;
            String str2 = this.f399163e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f399164f) + gl5.a.e(4, this.f399165g);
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
        fm0 fm0Var = (fm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fm0Var.f399162d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fm0Var.f399163e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fm0Var.f399164f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        fm0Var.f399165g = aVar3.g(iIntValue);
        return 0;
    }
}
