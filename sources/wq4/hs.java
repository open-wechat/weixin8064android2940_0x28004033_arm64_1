package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f400993d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof hs) && oy0.f.a(Long.valueOf(this.f400993d), Long.valueOf(((hs) fVar).f400993d));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).h(1, this.f400993d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f400993d) + 0;
        }
        if (i16 == 2) {
            hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        hs hsVar = (hs) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        hsVar.f400993d = aVar2.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "hearing_aid_mode", Long.valueOf(this.f400993d), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
