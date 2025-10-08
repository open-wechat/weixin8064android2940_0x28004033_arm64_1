package wq4;

/* loaded from: classes10.dex */
public class fl4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399148d;

    /* renamed from: e, reason: collision with root package name */
    public String f399149e;

    /* renamed from: f, reason: collision with root package name */
    public String f399150f;

    /* renamed from: g, reason: collision with root package name */
    public String f399151g;

    /* renamed from: h, reason: collision with root package name */
    public String f399152h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fl4)) {
            return false;
        }
        fl4 fl4Var = (fl4) fVar;
        return oy0.f.a(Integer.valueOf(this.f399148d), Integer.valueOf(fl4Var.f399148d)) && oy0.f.a(this.f399149e, fl4Var.f399149e) && oy0.f.a(this.f399150f, fl4Var.f399150f) && oy0.f.a(this.f399151g, fl4Var.f399151g) && oy0.f.a(this.f399152h, fl4Var.f399152h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399148d);
            String str = this.f399149e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399150f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399151g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f399152h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399148d) + 0;
            String str5 = this.f399149e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f399150f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f399151g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f399152h;
            return str8 != null ? iE + gl5.a.j(5, str8) : iE;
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
        fl4 fl4Var = (fl4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fl4Var.f399148d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fl4Var.f399149e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fl4Var.f399150f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fl4Var.f399151g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fl4Var.f399152h = aVar3.k(iIntValue);
        return 0;
    }
}
