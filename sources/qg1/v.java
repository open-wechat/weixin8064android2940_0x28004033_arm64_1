package qg1;

/* loaded from: classes8.dex */
public class v extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f336863d;

    /* renamed from: e, reason: collision with root package name */
    public long f336864e;

    /* renamed from: f, reason: collision with root package name */
    public long f336865f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v)) {
            return false;
        }
        v vVar = (v) fVar;
        return oy0.f.a(Long.valueOf(this.f336863d), Long.valueOf(vVar.f336863d)) && oy0.f.a(Long.valueOf(this.f336864e), Long.valueOf(vVar.f336864e)) && oy0.f.a(Long.valueOf(this.f336865f), Long.valueOf(vVar.f336865f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f336863d);
            aVar.h(2, this.f336864e);
            aVar.h(3, this.f336865f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f336863d) + 0 + gl5.a.h(2, this.f336864e) + gl5.a.h(3, this.f336865f);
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
        v vVar = (v) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vVar.f336863d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vVar.f336864e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        vVar.f336865f = aVar3.i(iIntValue);
        return 0;
    }
}
