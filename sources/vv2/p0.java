package vv2;

/* loaded from: classes2.dex */
public class p0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f386669d;

    /* renamed from: e, reason: collision with root package name */
    public String f386670e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386671f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f386669d), Boolean.valueOf(p0Var.f386669d)) && oy0.f.a(this.f386670e, p0Var.f386670e) && oy0.f.a(Boolean.valueOf(this.f386671f), Boolean.valueOf(p0Var.f386671f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f386669d);
            String str = this.f386670e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f386671f);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f386669d) + 0;
            String str2 = this.f386670e;
            if (str2 != null) {
                iA += gl5.a.j(2, str2);
            }
            return iA + gl5.a.a(3, this.f386671f);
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
        p0 p0Var = (p0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p0Var.f386669d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            p0Var.f386670e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        p0Var.f386671f = aVar3.c(iIntValue);
        return 0;
    }
}
