package nt0;

/* loaded from: classes9.dex */
public class ua extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f314494d;

    /* renamed from: e, reason: collision with root package name */
    public String f314495e;

    /* renamed from: f, reason: collision with root package name */
    public long f314496f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ua)) {
            return false;
        }
        ua uaVar = (ua) fVar;
        return oy0.f.a(Integer.valueOf(this.f314494d), Integer.valueOf(uaVar.f314494d)) && oy0.f.a(this.f314495e, uaVar.f314495e) && oy0.f.a(Long.valueOf(this.f314496f), Long.valueOf(uaVar.f314496f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f314494d);
            String str = this.f314495e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f314496f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f314494d) + 0;
            String str2 = this.f314495e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.h(3, this.f314496f);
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
        ua uaVar = (ua) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uaVar.f314494d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uaVar.f314495e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        uaVar.f314496f = aVar3.i(iIntValue);
        return 0;
    }
}
