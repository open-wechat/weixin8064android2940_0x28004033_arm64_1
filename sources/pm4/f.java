package pm4;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f328920d;

    /* renamed from: e, reason: collision with root package name */
    public String f328921e;

    /* renamed from: f, reason: collision with root package name */
    public long f328922f;

    /* renamed from: g, reason: collision with root package name */
    public long f328923g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(Integer.valueOf(this.f328920d), Integer.valueOf(fVar2.f328920d)) && oy0.f.a(this.f328921e, fVar2.f328921e) && oy0.f.a(Long.valueOf(this.f328922f), Long.valueOf(fVar2.f328922f)) && oy0.f.a(Long.valueOf(this.f328923g), Long.valueOf(fVar2.f328923g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f328920d);
            String str = this.f328921e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f328922f);
            aVar.h(4, this.f328923g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f328920d) + 0;
            String str2 = this.f328921e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.h(3, this.f328922f) + gl5.a.h(4, this.f328923g);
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fVar.f328920d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fVar.f328921e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fVar.f328922f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        fVar.f328923g = aVar3.i(iIntValue);
        return 0;
    }
}
