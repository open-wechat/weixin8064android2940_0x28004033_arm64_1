package wq4;

/* loaded from: classes3.dex */
public class t05 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410361d;

    /* renamed from: e, reason: collision with root package name */
    public String f410362e;

    /* renamed from: f, reason: collision with root package name */
    public int f410363f;

    /* renamed from: g, reason: collision with root package name */
    public String f410364g;

    /* renamed from: h, reason: collision with root package name */
    public String f410365h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t05)) {
            return false;
        }
        t05 t05Var = (t05) fVar;
        return oy0.f.a(this.f410361d, t05Var.f410361d) && oy0.f.a(this.f410362e, t05Var.f410362e) && oy0.f.a(Integer.valueOf(this.f410363f), Integer.valueOf(t05Var.f410363f)) && oy0.f.a(this.f410364g, t05Var.f410364g) && oy0.f.a(this.f410365h, t05Var.f410365h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410361d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410362e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f410363f);
            String str3 = this.f410364g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410365h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f410361d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f410362e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f410363f);
            String str7 = this.f410364g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f410365h;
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
        t05 t05Var = (t05) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t05Var.f410361d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            t05Var.f410362e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            t05Var.f410363f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            t05Var.f410364g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        t05Var.f410365h = aVar3.k(iIntValue);
        return 0;
    }
}
