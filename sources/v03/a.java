package v03;

import com.tencent.mm.protobuf.f;

/* loaded from: classes8.dex */
public class a extends f {

    /* renamed from: d, reason: collision with root package name */
    public String f377723d;

    /* renamed from: e, reason: collision with root package name */
    public String f377724e;

    /* renamed from: f, reason: collision with root package name */
    public String f377725f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f377726g;

    /* renamed from: h, reason: collision with root package name */
    public double f377727h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f377728i;

    /* renamed from: m, reason: collision with root package name */
    public String f377729m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f377723d, aVar.f377723d) && oy0.f.a(this.f377724e, aVar.f377724e) && oy0.f.a(this.f377725f, aVar.f377725f) && oy0.f.a(Boolean.valueOf(this.f377726g), Boolean.valueOf(aVar.f377726g)) && oy0.f.a(Double.valueOf(this.f377727h), Double.valueOf(aVar.f377727h)) && oy0.f.a(Boolean.valueOf(this.f377728i), Boolean.valueOf(aVar.f377728i)) && oy0.f.a(this.f377729m, aVar.f377729m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f377723d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f377724e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f377725f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f377726g);
            aVar.c(5, this.f377727h);
            aVar.a(6, this.f377728i);
            String str4 = this.f377729m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f377723d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f377724e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f377725f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iA = iJ + gl5.a.a(4, this.f377726g) + gl5.a.c(5, this.f377727h) + gl5.a.a(6, this.f377728i);
            String str8 = this.f377729m;
            return str8 != null ? iA + gl5.a.j(7, str8) : iA;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                aVar4.f377723d = aVar3.k(iIntValue);
                return 0;
            case 2:
                aVar4.f377724e = aVar3.k(iIntValue);
                return 0;
            case 3:
                aVar4.f377725f = aVar3.k(iIntValue);
                return 0;
            case 4:
                aVar4.f377726g = aVar3.c(iIntValue);
                return 0;
            case 5:
                aVar4.f377727h = aVar3.e(iIntValue);
                return 0;
            case 6:
                aVar4.f377728i = aVar3.c(iIntValue);
                return 0;
            case 7:
                aVar4.f377729m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
