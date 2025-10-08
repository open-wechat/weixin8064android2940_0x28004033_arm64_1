package wq4;

/* loaded from: classes7.dex */
public class ym3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f415327d;

    /* renamed from: e */
    public String f415328e;

    /* renamed from: f */
    public boolean f415329f;

    /* renamed from: g */
    public long f415330g;

    /* renamed from: h */
    public String f415331h;

    /* renamed from: i */
    public String f415332i;

    /* renamed from: m */
    public int f415333m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ym3)) {
            return false;
        }
        ym3 ym3Var = (ym3) fVar;
        return oy0.f.a(Long.valueOf(this.f415327d), Long.valueOf(ym3Var.f415327d)) && oy0.f.a(this.f415328e, ym3Var.f415328e) && oy0.f.a(Boolean.valueOf(this.f415329f), Boolean.valueOf(ym3Var.f415329f)) && oy0.f.a(Long.valueOf(this.f415330g), Long.valueOf(ym3Var.f415330g)) && oy0.f.a(this.f415331h, ym3Var.f415331h) && oy0.f.a(this.f415332i, ym3Var.f415332i) && oy0.f.a(Integer.valueOf(this.f415333m), Integer.valueOf(ym3Var.f415333m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f415327d);
            String str = this.f415328e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f415329f);
            aVar.h(4, this.f415330g);
            String str2 = this.f415331h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f415332i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f415333m);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f415327d) + 0;
            String str4 = this.f415328e;
            if (str4 != null) {
                iH += gl5.a.j(2, str4);
            }
            int iA = iH + gl5.a.a(3, this.f415329f) + gl5.a.h(4, this.f415330g);
            String str5 = this.f415331h;
            if (str5 != null) {
                iA += gl5.a.j(5, str5);
            }
            String str6 = this.f415332i;
            if (str6 != null) {
                iA += gl5.a.j(6, str6);
            }
            return iA + gl5.a.e(7, this.f415333m);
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
        ym3 ym3Var = (ym3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ym3Var.f415327d = aVar3.i(iIntValue);
                return 0;
            case 2:
                ym3Var.f415328e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ym3Var.f415329f = aVar3.c(iIntValue);
                return 0;
            case 4:
                ym3Var.f415330g = aVar3.i(iIntValue);
                return 0;
            case 5:
                ym3Var.f415331h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ym3Var.f415332i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ym3Var.f415333m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
