package wq4;

/* loaded from: classes4.dex */
public class m6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f404686d;

    /* renamed from: e, reason: collision with root package name */
    public String f404687e;

    /* renamed from: f, reason: collision with root package name */
    public String f404688f;

    /* renamed from: g, reason: collision with root package name */
    public String f404689g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) fVar;
        return oy0.f.a(Boolean.valueOf(this.f404686d), Boolean.valueOf(m6Var.f404686d)) && oy0.f.a(this.f404687e, m6Var.f404687e) && oy0.f.a(this.f404688f, m6Var.f404688f) && oy0.f.a(this.f404689g, m6Var.f404689g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f404686d);
            String str = this.f404687e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404688f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f404689g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f404686d) + 0;
            String str4 = this.f404687e;
            if (str4 != null) {
                iA += gl5.a.j(2, str4);
            }
            String str5 = this.f404688f;
            if (str5 != null) {
                iA += gl5.a.j(3, str5);
            }
            String str6 = this.f404689g;
            return str6 != null ? iA + gl5.a.j(4, str6) : iA;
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
        m6 m6Var = (m6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m6Var.f404686d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m6Var.f404687e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            m6Var.f404688f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        m6Var.f404689g = aVar3.k(iIntValue);
        return 0;
    }
}
