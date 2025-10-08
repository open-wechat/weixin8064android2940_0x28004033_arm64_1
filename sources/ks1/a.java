package ks1;

/* loaded from: classes9.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f293859d;

    /* renamed from: e, reason: collision with root package name */
    public long f293860e;

    /* renamed from: f, reason: collision with root package name */
    public String f293861f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Long.valueOf(this.f293859d), Long.valueOf(aVar.f293859d)) && oy0.f.a(Long.valueOf(this.f293860e), Long.valueOf(aVar.f293860e)) && oy0.f.a(this.f293861f, aVar.f293861f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f293859d);
            aVar.h(2, this.f293860e);
            String str = this.f293861f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f293859d) + 0 + gl5.a.h(2, this.f293860e);
            String str2 = this.f293861f;
            return str2 != null ? iH + gl5.a.j(3, str2) : iH;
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aVar4.f293859d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            aVar4.f293860e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        aVar4.f293861f = aVar3.k(iIntValue);
        return 0;
    }
}
