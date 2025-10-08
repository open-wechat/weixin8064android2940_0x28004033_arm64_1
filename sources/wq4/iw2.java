package wq4;

/* loaded from: classes11.dex */
public class iw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401918d = 7;

    /* renamed from: e, reason: collision with root package name */
    public long f401919e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f401920f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f401921g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f401922h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f401923i = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f401924m = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iw2)) {
            return false;
        }
        iw2 iw2Var = (iw2) fVar;
        return oy0.f.a(Integer.valueOf(this.f401918d), Integer.valueOf(iw2Var.f401918d)) && oy0.f.a(Long.valueOf(this.f401919e), Long.valueOf(iw2Var.f401919e)) && oy0.f.a(Integer.valueOf(this.f401920f), Integer.valueOf(iw2Var.f401920f)) && oy0.f.a(this.f401921g, iw2Var.f401921g) && oy0.f.a(Integer.valueOf(this.f401922h), Integer.valueOf(iw2Var.f401922h)) && oy0.f.a(Integer.valueOf(this.f401923i), Integer.valueOf(iw2Var.f401923i)) && oy0.f.a(Boolean.valueOf(this.f401924m), Boolean.valueOf(iw2Var.f401924m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401918d);
            aVar.h(2, this.f401919e);
            aVar.e(3, this.f401920f);
            String str = this.f401921g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f401922h);
            aVar.e(6, this.f401923i);
            aVar.a(7, this.f401924m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401918d) + 0 + gl5.a.h(2, this.f401919e) + gl5.a.e(3, this.f401920f);
            String str2 = this.f401921g;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            return iE + gl5.a.e(5, this.f401922h) + gl5.a.e(6, this.f401923i) + gl5.a.a(7, this.f401924m);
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
        iw2 iw2Var = (iw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                iw2Var.f401918d = aVar3.g(iIntValue);
                return 0;
            case 2:
                iw2Var.f401919e = aVar3.i(iIntValue);
                return 0;
            case 3:
                iw2Var.f401920f = aVar3.g(iIntValue);
                return 0;
            case 4:
                iw2Var.f401921g = aVar3.k(iIntValue);
                return 0;
            case 5:
                iw2Var.f401922h = aVar3.g(iIntValue);
                return 0;
            case 6:
                iw2Var.f401923i = aVar3.g(iIntValue);
                return 0;
            case 7:
                iw2Var.f401924m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
