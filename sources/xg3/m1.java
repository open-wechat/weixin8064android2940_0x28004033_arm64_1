package xg3;

/* loaded from: classes4.dex */
public class m1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f423487d;

    /* renamed from: e, reason: collision with root package name */
    public String f423488e;

    /* renamed from: f, reason: collision with root package name */
    public String f423489f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) fVar;
        return oy0.f.a(Long.valueOf(this.f423487d), Long.valueOf(m1Var.f423487d)) && oy0.f.a(this.f423488e, m1Var.f423488e) && oy0.f.a(this.f423489f, m1Var.f423489f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f423487d);
            String str = this.f423488e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f423489f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f423487d) + 0;
            String str3 = this.f423488e;
            if (str3 != null) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f423489f;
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
        m1 m1Var = (m1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m1Var.f423487d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m1Var.f423488e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        m1Var.f423489f = aVar3.k(iIntValue);
        return 0;
    }
}
