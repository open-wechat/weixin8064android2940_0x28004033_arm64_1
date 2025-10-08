package wq4;

/* loaded from: classes10.dex */
public class ia5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401430d;

    /* renamed from: e, reason: collision with root package name */
    public String f401431e;

    /* renamed from: f, reason: collision with root package name */
    public String f401432f;

    /* renamed from: g, reason: collision with root package name */
    public String f401433g;

    /* renamed from: h, reason: collision with root package name */
    public String f401434h;

    /* renamed from: i, reason: collision with root package name */
    public int f401435i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f401436m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ia5)) {
            return false;
        }
        ia5 ia5Var = (ia5) fVar;
        return oy0.f.a(Integer.valueOf(this.f401430d), Integer.valueOf(ia5Var.f401430d)) && oy0.f.a(this.f401431e, ia5Var.f401431e) && oy0.f.a(this.f401432f, ia5Var.f401432f) && oy0.f.a(this.f401433g, ia5Var.f401433g) && oy0.f.a(this.f401434h, ia5Var.f401434h) && oy0.f.a(Integer.valueOf(this.f401435i), Integer.valueOf(ia5Var.f401435i)) && oy0.f.a(Boolean.valueOf(this.f401436m), Boolean.valueOf(ia5Var.f401436m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401430d);
            String str = this.f401431e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401432f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401433g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401434h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f401435i);
            aVar.a(7, this.f401436m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401430d) + 0;
            String str5 = this.f401431e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f401432f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f401433g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f401434h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.e(6, this.f401435i) + gl5.a.a(7, this.f401436m);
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
        ia5 ia5Var = (ia5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ia5Var.f401430d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ia5Var.f401431e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ia5Var.f401432f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ia5Var.f401433g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ia5Var.f401434h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ia5Var.f401435i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ia5Var.f401436m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
