package wq4;

/* loaded from: classes8.dex */
public class t7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410525d;

    /* renamed from: e, reason: collision with root package name */
    public String f410526e;

    /* renamed from: f, reason: collision with root package name */
    public String f410527f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t7)) {
            return false;
        }
        t7 t7Var = (t7) fVar;
        return oy0.f.a(this.f410525d, t7Var.f410525d) && oy0.f.a(this.f410526e, t7Var.f410526e) && oy0.f.a(this.f410527f, t7Var.f410527f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410525d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410526e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410527f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f410525d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f410526e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f410527f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        t7 t7Var = (t7) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t7Var.f410525d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            t7Var.f410526e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        t7Var.f410527f = aVar3.k(iIntValue);
        return 0;
    }
}
