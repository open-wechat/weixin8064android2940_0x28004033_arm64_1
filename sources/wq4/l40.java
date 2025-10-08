package wq4;

/* loaded from: classes8.dex */
public class l40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403734d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403735e;

    /* renamed from: f, reason: collision with root package name */
    public int f403736f;

    /* renamed from: g, reason: collision with root package name */
    public String f403737g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f403738h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l40)) {
            return false;
        }
        l40 l40Var = (l40) fVar;
        return oy0.f.a(Integer.valueOf(this.f403734d), Integer.valueOf(l40Var.f403734d)) && oy0.f.a(this.f403735e, l40Var.f403735e) && oy0.f.a(Integer.valueOf(this.f403736f), Integer.valueOf(l40Var.f403736f)) && oy0.f.a(this.f403737g, l40Var.f403737g) && oy0.f.a(Boolean.valueOf(this.f403738h), Boolean.valueOf(l40Var.f403738h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403734d);
            com.tencent.mm.protobuf.g gVar = this.f403735e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f403736f);
            String str = this.f403737g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.a(5, this.f403738h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403734d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f403735e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            int iE2 = iE + gl5.a.e(3, this.f403736f);
            String str2 = this.f403737g;
            if (str2 != null) {
                iE2 += gl5.a.j(4, str2);
            }
            return iE2 + gl5.a.a(5, this.f403738h);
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
        l40 l40Var = (l40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l40Var.f403734d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l40Var.f403735e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            l40Var.f403736f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            l40Var.f403737g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        l40Var.f403738h = aVar3.c(iIntValue);
        return 0;
    }
}
