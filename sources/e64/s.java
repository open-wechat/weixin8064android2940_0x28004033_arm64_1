package e64;

import com.google.android.gms.dynamite.ProviderConstants;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class s extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f219326d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f219327e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f219328f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s)) {
            return false;
        }
        s sVar = (s) fVar;
        return oy0.f.a(Long.valueOf(this.f219326d), Long.valueOf(sVar.f219326d)) && oy0.f.a(Boolean.valueOf(this.f219327e), Boolean.valueOf(sVar.f219327e)) && oy0.f.a(Boolean.valueOf(this.f219328f), Boolean.valueOf(sVar.f219328f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f219326d);
            aVar.a(2, this.f219327e);
            aVar.a(3, this.f219328f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f219326d) + 0 + gl5.a.a(2, this.f219327e) + gl5.a.a(3, this.f219328f);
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
        s sVar = (s) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sVar.f219326d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sVar.f219327e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        sVar.f219328f = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f219326d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, ProviderConstants.API_COLNAME_FEATURE_VERSION, lValueOf, false);
            eVar.d(jSONObject, "hb_is_empty", Boolean.valueOf(this.f219327e), false);
            eVar.d(jSONObject, "self_recv_hb", Boolean.valueOf(this.f219328f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
