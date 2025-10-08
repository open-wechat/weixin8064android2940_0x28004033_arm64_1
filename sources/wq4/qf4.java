package wq4;

/* loaded from: classes7.dex */
public class qf4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408239d;

    /* renamed from: e, reason: collision with root package name */
    public String f408240e;

    /* renamed from: f, reason: collision with root package name */
    public String f408241f;

    /* renamed from: g, reason: collision with root package name */
    public long f408242g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qf4)) {
            return false;
        }
        qf4 qf4Var = (qf4) fVar;
        return oy0.f.a(this.f408239d, qf4Var.f408239d) && oy0.f.a(this.f408240e, qf4Var.f408240e) && oy0.f.a(this.f408241f, qf4Var.f408241f) && oy0.f.a(Long.valueOf(this.f408242g), Long.valueOf(qf4Var.f408242g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408239d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408240e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f408241f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f408242g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f408239d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f408240e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f408241f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f408242g);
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
        qf4 qf4Var = (qf4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qf4Var.f408239d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            qf4Var.f408240e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            qf4Var.f408241f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        qf4Var.f408242g = aVar3.i(iIntValue);
        return 0;
    }
}
