package wq4;

/* loaded from: classes8.dex */
public class fk0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f399128d;

    /* renamed from: e */
    public String f399129e;

    /* renamed from: f */
    public long f399130f;

    /* renamed from: g */
    public long f399131g;

    /* renamed from: h */
    public long f399132h;

    /* renamed from: i */
    public int f399133i;

    /* renamed from: m */
    public long f399134m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fk0)) {
            return false;
        }
        fk0 fk0Var = (fk0) fVar;
        return oy0.f.a(Integer.valueOf(this.f399128d), Integer.valueOf(fk0Var.f399128d)) && oy0.f.a(this.f399129e, fk0Var.f399129e) && oy0.f.a(Long.valueOf(this.f399130f), Long.valueOf(fk0Var.f399130f)) && oy0.f.a(Long.valueOf(this.f399131g), Long.valueOf(fk0Var.f399131g)) && oy0.f.a(Long.valueOf(this.f399132h), Long.valueOf(fk0Var.f399132h)) && oy0.f.a(Integer.valueOf(this.f399133i), Integer.valueOf(fk0Var.f399133i)) && oy0.f.a(Long.valueOf(this.f399134m), Long.valueOf(fk0Var.f399134m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399128d);
            String str = this.f399129e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f399130f);
            aVar.h(4, this.f399131g);
            aVar.h(5, this.f399132h);
            aVar.e(6, this.f399133i);
            aVar.h(7, this.f399134m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399128d) + 0;
            String str2 = this.f399129e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.h(3, this.f399130f) + gl5.a.h(4, this.f399131g) + gl5.a.h(5, this.f399132h) + gl5.a.e(6, this.f399133i) + gl5.a.h(7, this.f399134m);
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
        fk0 fk0Var = (fk0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fk0Var.f399128d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fk0Var.f399129e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fk0Var.f399130f = aVar3.i(iIntValue);
                return 0;
            case 4:
                fk0Var.f399131g = aVar3.i(iIntValue);
                return 0;
            case 5:
                fk0Var.f399132h = aVar3.i(iIntValue);
                return 0;
            case 6:
                fk0Var.f399133i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fk0Var.f399134m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
