package wq4;

/* loaded from: classes7.dex */
public class im extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401714d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f401715e;

    /* renamed from: f, reason: collision with root package name */
    public vj.o f401716f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof im)) {
            return false;
        }
        im imVar = (im) fVar;
        return oy0.f.a(this.f401714d, imVar.f401714d) && oy0.f.a(this.f401715e, imVar.f401715e) && oy0.f.a(this.f401716f, imVar.f401716f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401714d;
            if (str != null) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401714d;
            if (str2 != null) {
                return 0 + gl5.a.j(1, str2);
            }
            return 0;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        im imVar = (im) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        imVar.f401714d = aVar3.k(iIntValue);
        return 0;
    }
}
