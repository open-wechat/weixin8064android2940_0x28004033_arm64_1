package wq4;

/* loaded from: classes4.dex */
public class h37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f400502d;

    /* renamed from: e */
    public String f400503e;

    /* renamed from: f */
    public String f400504f;

    /* renamed from: g */
    public String f400505g;

    /* renamed from: h */
    public int f400506h;

    /* renamed from: i */
    public int f400507i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h37)) {
            return false;
        }
        h37 h37Var = (h37) fVar;
        return oy0.f.a(Integer.valueOf(this.f400502d), Integer.valueOf(h37Var.f400502d)) && oy0.f.a(this.f400503e, h37Var.f400503e) && oy0.f.a(this.f400504f, h37Var.f400504f) && oy0.f.a(this.f400505g, h37Var.f400505g) && oy0.f.a(Integer.valueOf(this.f400506h), Integer.valueOf(h37Var.f400506h)) && oy0.f.a(Integer.valueOf(this.f400507i), Integer.valueOf(h37Var.f400507i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400502d);
            String str = this.f400503e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400504f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f400505g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f400506h);
            aVar.e(6, this.f400507i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400502d) + 0;
            String str4 = this.f400503e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f400504f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f400505g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            return iE + gl5.a.e(5, this.f400506h) + gl5.a.e(6, this.f400507i);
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
        h37 h37Var = (h37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                h37Var.f400502d = aVar3.g(iIntValue);
                return 0;
            case 2:
                h37Var.f400503e = aVar3.k(iIntValue);
                return 0;
            case 3:
                h37Var.f400504f = aVar3.k(iIntValue);
                return 0;
            case 4:
                h37Var.f400505g = aVar3.k(iIntValue);
                return 0;
            case 5:
                h37Var.f400506h = aVar3.g(iIntValue);
                return 0;
            case 6:
                h37Var.f400507i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
