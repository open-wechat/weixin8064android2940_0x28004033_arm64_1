package wq4;

/* loaded from: classes10.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399539d;

    /* renamed from: e, reason: collision with root package name */
    public String f399540e;

    /* renamed from: f, reason: collision with root package name */
    public String f399541f;

    /* renamed from: g, reason: collision with root package name */
    public String f399542g;

    /* renamed from: h, reason: collision with root package name */
    public String f399543h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(Integer.valueOf(this.f399539d), Integer.valueOf(g0Var.f399539d)) && oy0.f.a(this.f399540e, g0Var.f399540e) && oy0.f.a(this.f399541f, g0Var.f399541f) && oy0.f.a(this.f399542g, g0Var.f399542g) && oy0.f.a(this.f399543h, g0Var.f399543h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399539d);
            String str = this.f399540e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399541f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399542g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f399543h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399539d) + 0;
            String str5 = this.f399540e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f399541f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f399542g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f399543h;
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
        g0 g0Var = (g0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g0Var.f399539d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            g0Var.f399540e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            g0Var.f399541f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            g0Var.f399542g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        g0Var.f399543h = aVar3.k(iIntValue);
        return 0;
    }
}
