package wq4;

/* loaded from: classes10.dex */
public class ak6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394853d;

    /* renamed from: e, reason: collision with root package name */
    public String f394854e;

    /* renamed from: f, reason: collision with root package name */
    public String f394855f;

    /* renamed from: g, reason: collision with root package name */
    public String f394856g;

    /* renamed from: h, reason: collision with root package name */
    public int f394857h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ak6)) {
            return false;
        }
        ak6 ak6Var = (ak6) fVar;
        return oy0.f.a(Integer.valueOf(this.f394853d), Integer.valueOf(ak6Var.f394853d)) && oy0.f.a(this.f394854e, ak6Var.f394854e) && oy0.f.a(this.f394855f, ak6Var.f394855f) && oy0.f.a(this.f394856g, ak6Var.f394856g) && oy0.f.a(Integer.valueOf(this.f394857h), Integer.valueOf(ak6Var.f394857h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394853d);
            String str = this.f394854e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394855f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f394856g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f394857h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394853d) + 0;
            String str4 = this.f394854e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f394855f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f394856g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            return iE + gl5.a.e(5, this.f394857h);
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
        ak6 ak6Var = (ak6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ak6Var.f394853d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ak6Var.f394854e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ak6Var.f394855f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ak6Var.f394856g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ak6Var.f394857h = aVar3.g(iIntValue);
        return 0;
    }
}
