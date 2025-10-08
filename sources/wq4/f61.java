package wq4;

/* loaded from: classes2.dex */
public class f61 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f398817d;

    /* renamed from: e, reason: collision with root package name */
    public String f398818e;

    /* renamed from: f, reason: collision with root package name */
    public String f398819f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f61)) {
            return false;
        }
        f61 f61Var = (f61) fVar;
        return oy0.f.a(Boolean.valueOf(this.f398817d), Boolean.valueOf(f61Var.f398817d)) && oy0.f.a(this.f398818e, f61Var.f398818e) && oy0.f.a(this.f398819f, f61Var.f398819f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f398817d);
            String str = this.f398818e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398819f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f398817d) + 0;
            String str3 = this.f398818e;
            if (str3 != null) {
                iA += gl5.a.j(2, str3);
            }
            String str4 = this.f398819f;
            return str4 != null ? iA + gl5.a.j(3, str4) : iA;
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
        f61 f61Var = (f61) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f61Var.f398817d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            f61Var.f398818e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        f61Var.f398819f = aVar3.k(iIntValue);
        return 0;
    }
}
