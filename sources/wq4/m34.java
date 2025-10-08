package wq4;

/* loaded from: classes7.dex */
public class m34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f404631d;

    /* renamed from: e, reason: collision with root package name */
    public long f404632e;

    /* renamed from: f, reason: collision with root package name */
    public String f404633f;

    /* renamed from: g, reason: collision with root package name */
    public String f404634g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m34)) {
            return false;
        }
        m34 m34Var = (m34) fVar;
        return oy0.f.a(Long.valueOf(this.f404631d), Long.valueOf(m34Var.f404631d)) && oy0.f.a(Long.valueOf(this.f404632e), Long.valueOf(m34Var.f404632e)) && oy0.f.a(this.f404633f, m34Var.f404633f) && oy0.f.a(this.f404634g, m34Var.f404634g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f404631d);
            aVar.h(2, this.f404632e);
            String str = this.f404633f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f404634g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f404631d) + 0 + gl5.a.h(2, this.f404632e);
            String str3 = this.f404633f;
            if (str3 != null) {
                iH += gl5.a.j(3, str3);
            }
            String str4 = this.f404634g;
            return str4 != null ? iH + gl5.a.j(4, str4) : iH;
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
        m34 m34Var = (m34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m34Var.f404631d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m34Var.f404632e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            m34Var.f404633f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        m34Var.f404634g = aVar3.k(iIntValue);
        return 0;
    }
}
