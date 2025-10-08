package vv2;

/* loaded from: classes2.dex */
public class r extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f386707d;

    /* renamed from: e, reason: collision with root package name */
    public int f386708e;

    /* renamed from: f, reason: collision with root package name */
    public long f386709f;

    /* renamed from: g, reason: collision with root package name */
    public String f386710g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f386711h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(Long.valueOf(this.f386707d), Long.valueOf(rVar.f386707d)) && oy0.f.a(Integer.valueOf(this.f386708e), Integer.valueOf(rVar.f386708e)) && oy0.f.a(Long.valueOf(this.f386709f), Long.valueOf(rVar.f386709f)) && oy0.f.a(this.f386710g, rVar.f386710g) && oy0.f.a(Boolean.valueOf(this.f386711h), Boolean.valueOf(rVar.f386711h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f386707d);
            aVar.e(2, this.f386708e);
            aVar.h(3, this.f386709f);
            String str = this.f386710g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.a(5, this.f386711h);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f386707d) + 0 + gl5.a.e(2, this.f386708e) + gl5.a.h(3, this.f386709f);
            String str2 = this.f386710g;
            if (str2 != null) {
                iH += gl5.a.j(4, str2);
            }
            return iH + gl5.a.a(5, this.f386711h);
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
        r rVar = (r) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rVar.f386707d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rVar.f386708e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rVar.f386709f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            rVar.f386710g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        rVar.f386711h = aVar3.c(iIntValue);
        return 0;
    }
}
