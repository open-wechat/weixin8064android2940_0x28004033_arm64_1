package wq4;

/* loaded from: classes10.dex */
public class v40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412221d;

    /* renamed from: e, reason: collision with root package name */
    public String f412222e;

    /* renamed from: f, reason: collision with root package name */
    public String f412223f;

    /* renamed from: g, reason: collision with root package name */
    public int f412224g;

    /* renamed from: h, reason: collision with root package name */
    public String f412225h;

    /* renamed from: i, reason: collision with root package name */
    public String f412226i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v40)) {
            return false;
        }
        v40 v40Var = (v40) fVar;
        return oy0.f.a(Integer.valueOf(this.f412221d), Integer.valueOf(v40Var.f412221d)) && oy0.f.a(this.f412222e, v40Var.f412222e) && oy0.f.a(this.f412223f, v40Var.f412223f) && oy0.f.a(Integer.valueOf(this.f412224g), Integer.valueOf(v40Var.f412224g)) && oy0.f.a(this.f412225h, v40Var.f412225h) && oy0.f.a(this.f412226i, v40Var.f412226i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412221d);
            String str = this.f412222e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412223f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f412224g);
            String str3 = this.f412225h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f412226i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412221d) + 0;
            String str5 = this.f412222e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f412223f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            int iE2 = iE + gl5.a.e(4, this.f412224g);
            String str7 = this.f412225h;
            if (str7 != null) {
                iE2 += gl5.a.j(5, str7);
            }
            String str8 = this.f412226i;
            return str8 != null ? iE2 + gl5.a.j(6, str8) : iE2;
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
        v40 v40Var = (v40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                v40Var.f412221d = aVar3.g(iIntValue);
                return 0;
            case 2:
                v40Var.f412222e = aVar3.k(iIntValue);
                return 0;
            case 3:
                v40Var.f412223f = aVar3.k(iIntValue);
                return 0;
            case 4:
                v40Var.f412224g = aVar3.g(iIntValue);
                return 0;
            case 5:
                v40Var.f412225h = aVar3.k(iIntValue);
                return 0;
            case 6:
                v40Var.f412226i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
