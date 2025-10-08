package wq4;

/* loaded from: classes4.dex */
public class v74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f412320d;

    /* renamed from: e, reason: collision with root package name */
    public float f412321e;

    /* renamed from: f, reason: collision with root package name */
    public float f412322f;

    /* renamed from: g, reason: collision with root package name */
    public float f412323g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v74)) {
            return false;
        }
        v74 v74Var = (v74) fVar;
        return oy0.f.a(Float.valueOf(this.f412320d), Float.valueOf(v74Var.f412320d)) && oy0.f.a(Float.valueOf(this.f412321e), Float.valueOf(v74Var.f412321e)) && oy0.f.a(Float.valueOf(this.f412322f), Float.valueOf(v74Var.f412322f)) && oy0.f.a(Float.valueOf(this.f412323g), Float.valueOf(v74Var.f412323g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f412320d);
            aVar.d(2, this.f412321e);
            aVar.d(3, this.f412322f);
            aVar.d(4, this.f412323g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f412320d) + 0 + gl5.a.d(2, this.f412321e) + gl5.a.d(3, this.f412322f) + gl5.a.d(4, this.f412323g);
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
        v74 v74Var = (v74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v74Var.f412320d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            v74Var.f412321e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            v74Var.f412322f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        v74Var.f412323g = aVar3.f(iIntValue);
        return 0;
    }
}
