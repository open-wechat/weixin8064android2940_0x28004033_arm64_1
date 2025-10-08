package wq4;

/* loaded from: classes3.dex */
public class el extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398251d;

    /* renamed from: e, reason: collision with root package name */
    public String f398252e;

    /* renamed from: f, reason: collision with root package name */
    public String f398253f;

    /* renamed from: g, reason: collision with root package name */
    public long f398254g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof el)) {
            return false;
        }
        el elVar = (el) fVar;
        return oy0.f.a(this.f398251d, elVar.f398251d) && oy0.f.a(this.f398252e, elVar.f398252e) && oy0.f.a(this.f398253f, elVar.f398253f) && oy0.f.a(Long.valueOf(this.f398254g), Long.valueOf(elVar.f398254g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398251d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398252e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398253f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f398254g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f398251d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f398252e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f398253f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f398254g);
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
        el elVar = (el) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            elVar.f398251d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            elVar.f398252e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            elVar.f398253f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        elVar.f398254g = aVar3.i(iIntValue);
        return 0;
    }
}
