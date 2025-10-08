package wq4;

/* loaded from: classes4.dex */
public class al6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394885d;

    /* renamed from: e, reason: collision with root package name */
    public String f394886e;

    /* renamed from: f, reason: collision with root package name */
    public int f394887f;

    /* renamed from: g, reason: collision with root package name */
    public String f394888g;

    /* renamed from: h, reason: collision with root package name */
    public String f394889h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof al6)) {
            return false;
        }
        al6 al6Var = (al6) fVar;
        return oy0.f.a(Integer.valueOf(this.f394885d), Integer.valueOf(al6Var.f394885d)) && oy0.f.a(this.f394886e, al6Var.f394886e) && oy0.f.a(Integer.valueOf(this.f394887f), Integer.valueOf(al6Var.f394887f)) && oy0.f.a(this.f394888g, al6Var.f394888g) && oy0.f.a(this.f394889h, al6Var.f394889h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394885d);
            String str = this.f394886e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f394887f);
            String str2 = this.f394888g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f394889h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394885d) + 0;
            String str4 = this.f394886e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            int iE2 = iE + gl5.a.e(3, this.f394887f);
            String str5 = this.f394888g;
            if (str5 != null) {
                iE2 += gl5.a.j(4, str5);
            }
            String str6 = this.f394889h;
            return str6 != null ? iE2 + gl5.a.j(6, str6) : iE2;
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
        al6 al6Var = (al6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            al6Var.f394885d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            al6Var.f394886e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            al6Var.f394887f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            al6Var.f394888g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        al6Var.f394889h = aVar3.k(iIntValue);
        return 0;
    }
}
