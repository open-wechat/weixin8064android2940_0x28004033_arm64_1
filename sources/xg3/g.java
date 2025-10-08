package xg3;

/* loaded from: classes4.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f423439d;

    /* renamed from: e, reason: collision with root package name */
    public String f423440e;

    /* renamed from: f, reason: collision with root package name */
    public int f423441f;

    /* renamed from: g, reason: collision with root package name */
    public int f423442g;

    /* renamed from: h, reason: collision with root package name */
    public long f423443h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(Integer.valueOf(this.f423439d), Integer.valueOf(gVar.f423439d)) && oy0.f.a(this.f423440e, gVar.f423440e) && oy0.f.a(Integer.valueOf(this.f423441f), Integer.valueOf(gVar.f423441f)) && oy0.f.a(Integer.valueOf(this.f423442g), Integer.valueOf(gVar.f423442g)) && oy0.f.a(Long.valueOf(this.f423443h), Long.valueOf(gVar.f423443h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f423439d);
            String str = this.f423440e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f423441f);
            aVar.e(4, this.f423442g);
            aVar.h(5, this.f423443h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f423439d) + 0;
            String str2 = this.f423440e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f423441f) + gl5.a.e(4, this.f423442g) + gl5.a.h(5, this.f423443h);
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
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gVar.f423439d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gVar.f423440e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gVar.f423441f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            gVar.f423442g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        gVar.f423443h = aVar3.i(iIntValue);
        return 0;
    }
}
