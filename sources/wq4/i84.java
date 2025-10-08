package wq4;

/* loaded from: classes9.dex */
public class i84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f401407d;

    /* renamed from: e, reason: collision with root package name */
    public String f401408e;

    /* renamed from: f, reason: collision with root package name */
    public String f401409f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i84)) {
            return false;
        }
        i84 i84Var = (i84) fVar;
        return oy0.f.a(Long.valueOf(this.f401407d), Long.valueOf(i84Var.f401407d)) && oy0.f.a(this.f401408e, i84Var.f401408e) && oy0.f.a(this.f401409f, i84Var.f401409f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f401407d);
            String str = this.f401408e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401409f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f401407d) + 0;
            String str3 = this.f401408e;
            if (str3 != null) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f401409f;
            return str4 != null ? iH + gl5.a.j(3, str4) : iH;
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
        i84 i84Var = (i84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i84Var.f401407d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i84Var.f401408e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        i84Var.f401409f = aVar3.k(iIntValue);
        return 0;
    }
}
