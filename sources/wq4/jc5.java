package wq4;

/* loaded from: classes2.dex */
public class jc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402270d;

    /* renamed from: e, reason: collision with root package name */
    public int f402271e;

    /* renamed from: f, reason: collision with root package name */
    public int f402272f;

    /* renamed from: g, reason: collision with root package name */
    public int f402273g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402274h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jc5)) {
            return false;
        }
        jc5 jc5Var = (jc5) fVar;
        return oy0.f.a(this.f402270d, jc5Var.f402270d) && oy0.f.a(Integer.valueOf(this.f402271e), Integer.valueOf(jc5Var.f402271e)) && oy0.f.a(Integer.valueOf(this.f402272f), Integer.valueOf(jc5Var.f402272f)) && oy0.f.a(Integer.valueOf(this.f402273g), Integer.valueOf(jc5Var.f402273g)) && oy0.f.a(this.f402274h, jc5Var.f402274h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402270d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f402271e);
            aVar.e(3, this.f402272f);
            aVar.e(4, this.f402273g);
            com.tencent.mm.protobuf.g gVar = this.f402274h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f402270d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f402271e) + gl5.a.e(3, this.f402272f) + gl5.a.e(4, this.f402273g);
            com.tencent.mm.protobuf.g gVar2 = this.f402274h;
            return gVar2 != null ? iJ + gl5.a.b(5, gVar2) : iJ;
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
        jc5 jc5Var = (jc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jc5Var.f402270d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            jc5Var.f402271e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jc5Var.f402272f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            jc5Var.f402273g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        jc5Var.f402274h = aVar3.d(iIntValue);
        return 0;
    }
}
