package wq4;

/* loaded from: classes4.dex */
public class v95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412358d;

    /* renamed from: e, reason: collision with root package name */
    public long f412359e;

    /* renamed from: f, reason: collision with root package name */
    public int f412360f;

    /* renamed from: g, reason: collision with root package name */
    public String f412361g;

    /* renamed from: h, reason: collision with root package name */
    public String f412362h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v95)) {
            return false;
        }
        v95 v95Var = (v95) fVar;
        return oy0.f.a(this.f412358d, v95Var.f412358d) && oy0.f.a(Long.valueOf(this.f412359e), Long.valueOf(v95Var.f412359e)) && oy0.f.a(Integer.valueOf(this.f412360f), Integer.valueOf(v95Var.f412360f)) && oy0.f.a(this.f412361g, v95Var.f412361g) && oy0.f.a(this.f412362h, v95Var.f412362h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412358d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f412359e);
            aVar.e(3, this.f412360f);
            String str2 = this.f412361g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f412362h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f412358d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.h(2, this.f412359e) + gl5.a.e(3, this.f412360f);
            String str5 = this.f412361g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f412362h;
            return str6 != null ? iJ + gl5.a.j(5, str6) : iJ;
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
        v95 v95Var = (v95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v95Var.f412358d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            v95Var.f412359e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            v95Var.f412360f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            v95Var.f412361g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        v95Var.f412362h = aVar3.k(iIntValue);
        return 0;
    }
}
