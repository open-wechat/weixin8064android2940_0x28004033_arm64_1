package wq4;

/* loaded from: classes10.dex */
public class fr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399333d;

    /* renamed from: e, reason: collision with root package name */
    public int f399334e;

    /* renamed from: f, reason: collision with root package name */
    public int f399335f;

    /* renamed from: g, reason: collision with root package name */
    public int f399336g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fr4)) {
            return false;
        }
        fr4 fr4Var = (fr4) fVar;
        return oy0.f.a(Integer.valueOf(this.f399333d), Integer.valueOf(fr4Var.f399333d)) && oy0.f.a(Integer.valueOf(this.f399334e), Integer.valueOf(fr4Var.f399334e)) && oy0.f.a(Integer.valueOf(this.f399335f), Integer.valueOf(fr4Var.f399335f)) && oy0.f.a(Integer.valueOf(this.f399336g), Integer.valueOf(fr4Var.f399336g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399333d);
            aVar.e(2, this.f399334e);
            aVar.e(4, this.f399335f);
            aVar.e(5, this.f399336g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f399333d) + 0 + gl5.a.e(2, this.f399334e) + gl5.a.e(4, this.f399335f) + gl5.a.e(5, this.f399336g);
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
        fr4 fr4Var = (fr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fr4Var.f399333d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fr4Var.f399334e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fr4Var.f399335f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fr4Var.f399336g = aVar3.g(iIntValue);
        return 0;
    }
}
