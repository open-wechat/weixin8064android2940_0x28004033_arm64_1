package wq4;

/* loaded from: classes2.dex */
public class dt2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f397619d;

    /* renamed from: e, reason: collision with root package name */
    public String f397620e;

    /* renamed from: f, reason: collision with root package name */
    public String f397621f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dt2)) {
            return false;
        }
        dt2 dt2Var = (dt2) fVar;
        return oy0.f.a(Boolean.valueOf(this.f397619d), Boolean.valueOf(dt2Var.f397619d)) && oy0.f.a(this.f397620e, dt2Var.f397620e) && oy0.f.a(this.f397621f, dt2Var.f397621f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f397619d);
            String str = this.f397620e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397621f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f397619d) + 0;
            String str3 = this.f397620e;
            if (str3 != null) {
                iA += gl5.a.j(2, str3);
            }
            String str4 = this.f397621f;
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
        dt2 dt2Var = (dt2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dt2Var.f397619d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dt2Var.f397620e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        dt2Var.f397621f = aVar3.k(iIntValue);
        return 0;
    }
}
