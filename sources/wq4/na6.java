package wq4;

import org.json.JSONObject;

/* loaded from: classes10.dex */
public class na6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405543d;

    /* renamed from: e, reason: collision with root package name */
    public long f405544e;

    /* renamed from: f, reason: collision with root package name */
    public long f405545f;

    /* renamed from: g, reason: collision with root package name */
    public long f405546g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof na6)) {
            return false;
        }
        na6 na6Var = (na6) fVar;
        return oy0.f.a(this.f405543d, na6Var.f405543d) && oy0.f.a(Long.valueOf(this.f405544e), Long.valueOf(na6Var.f405544e)) && oy0.f.a(Long.valueOf(this.f405545f), Long.valueOf(na6Var.f405545f)) && oy0.f.a(Long.valueOf(this.f405546g), Long.valueOf(na6Var.f405546g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405543d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f405544e);
            aVar.h(3, this.f405545f);
            aVar.h(4, this.f405546g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f405543d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f405544e) + gl5.a.h(3, this.f405545f) + gl5.a.h(4, this.f405546g);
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
        na6 na6Var = (na6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            na6Var.f405543d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            na6Var.f405544e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            na6Var.f405545f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        na6Var.f405546g = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405543d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "mediaId", str, false);
            eVar.d(jSONObject, "preloadOffset", Long.valueOf(this.f405544e), false);
            eVar.d(jSONObject, "preloadPercent", Long.valueOf(this.f405545f), false);
            eVar.d(jSONObject, "videoSize", Long.valueOf(this.f405546g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
