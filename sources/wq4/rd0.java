package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class rd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f408967d;

    /* renamed from: e, reason: collision with root package name */
    public int f408968e;

    /* renamed from: f, reason: collision with root package name */
    public int f408969f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f408970g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f408971h;

    /* renamed from: i, reason: collision with root package name */
    public int f408972i;

    /* renamed from: m, reason: collision with root package name */
    public int f408973m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rd0)) {
            return false;
        }
        rd0 rd0Var = (rd0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f408967d), Boolean.valueOf(rd0Var.f408967d)) && oy0.f.a(Integer.valueOf(this.f408968e), Integer.valueOf(rd0Var.f408968e)) && oy0.f.a(Integer.valueOf(this.f408969f), Integer.valueOf(rd0Var.f408969f)) && oy0.f.a(Boolean.valueOf(this.f408970g), Boolean.valueOf(rd0Var.f408970g)) && oy0.f.a(Boolean.valueOf(this.f408971h), Boolean.valueOf(rd0Var.f408971h)) && oy0.f.a(Integer.valueOf(this.f408972i), Integer.valueOf(rd0Var.f408972i)) && oy0.f.a(Integer.valueOf(this.f408973m), Integer.valueOf(rd0Var.f408973m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f408967d);
            aVar.e(2, this.f408968e);
            aVar.e(3, this.f408969f);
            aVar.a(4, this.f408970g);
            aVar.a(5, this.f408971h);
            aVar.e(6, this.f408972i);
            aVar.e(7, this.f408973m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f408967d) + 0 + gl5.a.e(2, this.f408968e) + gl5.a.e(3, this.f408969f) + gl5.a.a(4, this.f408970g) + gl5.a.a(5, this.f408971h) + gl5.a.e(6, this.f408972i) + gl5.a.e(7, this.f408973m);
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
        rd0 rd0Var = (rd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rd0Var.f408967d = aVar3.c(iIntValue);
                return 0;
            case 2:
                rd0Var.f408968e = aVar3.g(iIntValue);
                return 0;
            case 3:
                rd0Var.f408969f = aVar3.g(iIntValue);
                return 0;
            case 4:
                rd0Var.f408970g = aVar3.c(iIntValue);
                return 0;
            case 5:
                rd0Var.f408971h = aVar3.c(iIntValue);
                return 0;
            case 6:
                rd0Var.f408972i = aVar3.g(iIntValue);
                return 0;
            case 7:
                rd0Var.f408973m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolValueOf = Boolean.valueOf(this.f408967d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "RetrieveInvalidExposureCard", boolValueOf, false);
            eVar.d(jSONObject, "ValidExposureAreaRatio", Integer.valueOf(this.f408968e), false);
            eVar.d(jSONObject, "ValidExposurePeriod", Integer.valueOf(this.f408969f), false);
            eVar.d(jSONObject, "RedDotSample", Boolean.valueOf(this.f408970g), false);
            eVar.d(jSONObject, "RecMsgReportSample", Boolean.valueOf(this.f408971h), false);
            eVar.d(jSONObject, "RecMsgReportMaxCount", Integer.valueOf(this.f408972i), false);
            eVar.d(jSONObject, "RecommendReasonMode", Integer.valueOf(this.f408973m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
