package wq4;

/* loaded from: classes4.dex */
public class qc4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408198d;

    /* renamed from: e, reason: collision with root package name */
    public String f408199e;

    /* renamed from: f, reason: collision with root package name */
    public int f408200f;

    /* renamed from: g, reason: collision with root package name */
    public int f408201g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qc4)) {
            return false;
        }
        qc4 qc4Var = (qc4) fVar;
        return oy0.f.a(this.f408198d, qc4Var.f408198d) && oy0.f.a(this.f408199e, qc4Var.f408199e) && oy0.f.a(Integer.valueOf(this.f408200f), Integer.valueOf(qc4Var.f408200f)) && oy0.f.a(Integer.valueOf(this.f408201g), Integer.valueOf(qc4Var.f408201g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408198d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408199e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f408200f);
            aVar.e(4, this.f408201g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f408198d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f408199e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f408200f) + gl5.a.e(4, this.f408201g);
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
        qc4 qc4Var = (qc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qc4Var.f408198d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            qc4Var.f408199e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            qc4Var.f408200f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        qc4Var.f408201g = aVar3.g(iIntValue);
        return 0;
    }
}
