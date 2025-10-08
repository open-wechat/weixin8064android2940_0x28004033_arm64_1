package wq4;

/* loaded from: classes7.dex */
public class zm3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f416197d;

    /* renamed from: e, reason: collision with root package name */
    public long f416198e;

    /* renamed from: f, reason: collision with root package name */
    public String f416199f;

    /* renamed from: g, reason: collision with root package name */
    public int f416200g;

    /* renamed from: h, reason: collision with root package name */
    public String f416201h;

    /* renamed from: i, reason: collision with root package name */
    public String f416202i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zm3)) {
            return false;
        }
        zm3 zm3Var = (zm3) fVar;
        return oy0.f.a(Long.valueOf(this.f416197d), Long.valueOf(zm3Var.f416197d)) && oy0.f.a(Long.valueOf(this.f416198e), Long.valueOf(zm3Var.f416198e)) && oy0.f.a(this.f416199f, zm3Var.f416199f) && oy0.f.a(Integer.valueOf(this.f416200g), Integer.valueOf(zm3Var.f416200g)) && oy0.f.a(this.f416201h, zm3Var.f416201h) && oy0.f.a(this.f416202i, zm3Var.f416202i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f416197d);
            aVar.h(2, this.f416198e);
            String str = this.f416199f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f416200g);
            String str2 = this.f416201h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f416202i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f416197d) + 0 + gl5.a.h(2, this.f416198e);
            String str4 = this.f416199f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            int iE = iH + gl5.a.e(4, this.f416200g);
            String str5 = this.f416201h;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f416202i;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        zm3 zm3Var = (zm3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zm3Var.f416197d = aVar3.i(iIntValue);
                return 0;
            case 2:
                zm3Var.f416198e = aVar3.i(iIntValue);
                return 0;
            case 3:
                zm3Var.f416199f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zm3Var.f416200g = aVar3.g(iIntValue);
                return 0;
            case 5:
                zm3Var.f416201h = aVar3.k(iIntValue);
                return 0;
            case 6:
                zm3Var.f416202i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
