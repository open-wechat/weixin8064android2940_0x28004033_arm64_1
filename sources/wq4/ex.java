package wq4;

/* loaded from: classes4.dex */
public class ex extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398563d;

    /* renamed from: e, reason: collision with root package name */
    public String f398564e;

    /* renamed from: f, reason: collision with root package name */
    public String f398565f;

    /* renamed from: g, reason: collision with root package name */
    public int f398566g;

    /* renamed from: h, reason: collision with root package name */
    public int f398567h;

    /* renamed from: i, reason: collision with root package name */
    public String f398568i;

    /* renamed from: m, reason: collision with root package name */
    public int f398569m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ex)) {
            return false;
        }
        ex exVar = (ex) fVar;
        return oy0.f.a(this.f398563d, exVar.f398563d) && oy0.f.a(this.f398564e, exVar.f398564e) && oy0.f.a(this.f398565f, exVar.f398565f) && oy0.f.a(Integer.valueOf(this.f398566g), Integer.valueOf(exVar.f398566g)) && oy0.f.a(Integer.valueOf(this.f398567h), Integer.valueOf(exVar.f398567h)) && oy0.f.a(this.f398568i, exVar.f398568i) && oy0.f.a(Integer.valueOf(this.f398569m), Integer.valueOf(exVar.f398569m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398563d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398564e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398565f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f398566g);
            aVar.e(5, this.f398567h);
            String str4 = this.f398568i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f398569m);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398563d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398564e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f398565f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f398566g) + gl5.a.e(5, this.f398567h);
            String str8 = this.f398568i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            return iE + gl5.a.e(7, this.f398569m);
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
        ex exVar = (ex) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                exVar.f398563d = aVar3.k(iIntValue);
                return 0;
            case 2:
                exVar.f398564e = aVar3.k(iIntValue);
                return 0;
            case 3:
                exVar.f398565f = aVar3.k(iIntValue);
                return 0;
            case 4:
                exVar.f398566g = aVar3.g(iIntValue);
                return 0;
            case 5:
                exVar.f398567h = aVar3.g(iIntValue);
                return 0;
            case 6:
                exVar.f398568i = aVar3.k(iIntValue);
                return 0;
            case 7:
                exVar.f398569m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
