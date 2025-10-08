package wq4;

import org.json.JSONObject;

/* loaded from: classes12.dex */
public class be0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395481d;

    /* renamed from: e, reason: collision with root package name */
    public int f395482e;

    /* renamed from: f, reason: collision with root package name */
    public String f395483f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f395484g;

    /* renamed from: h, reason: collision with root package name */
    public int f395485h;

    /* renamed from: i, reason: collision with root package name */
    public int f395486i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f395487m;

    /* renamed from: n, reason: collision with root package name */
    public int f395488n;

    /* renamed from: o, reason: collision with root package name */
    public int f395489o;

    /* renamed from: p, reason: collision with root package name */
    public int f395490p;

    /* renamed from: q, reason: collision with root package name */
    public int f395491q;

    /* renamed from: r, reason: collision with root package name */
    public int f395492r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof be0)) {
            return false;
        }
        be0 be0Var = (be0) fVar;
        return oy0.f.a(Integer.valueOf(this.f395481d), Integer.valueOf(be0Var.f395481d)) && oy0.f.a(Integer.valueOf(this.f395482e), Integer.valueOf(be0Var.f395482e)) && oy0.f.a(this.f395483f, be0Var.f395483f) && oy0.f.a(Boolean.valueOf(this.f395484g), Boolean.valueOf(be0Var.f395484g)) && oy0.f.a(Integer.valueOf(this.f395485h), Integer.valueOf(be0Var.f395485h)) && oy0.f.a(Integer.valueOf(this.f395486i), Integer.valueOf(be0Var.f395486i)) && oy0.f.a(Boolean.valueOf(this.f395487m), Boolean.valueOf(be0Var.f395487m)) && oy0.f.a(Integer.valueOf(this.f395488n), Integer.valueOf(be0Var.f395488n)) && oy0.f.a(Integer.valueOf(this.f395489o), Integer.valueOf(be0Var.f395489o)) && oy0.f.a(Integer.valueOf(this.f395490p), Integer.valueOf(be0Var.f395490p)) && oy0.f.a(Integer.valueOf(this.f395491q), Integer.valueOf(be0Var.f395491q)) && oy0.f.a(Integer.valueOf(this.f395492r), Integer.valueOf(be0Var.f395492r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395481d);
            aVar.e(2, this.f395482e);
            String str = this.f395483f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f395484g);
            aVar.e(5, this.f395485h);
            aVar.e(6, this.f395486i);
            aVar.a(7, this.f395487m);
            aVar.e(8, this.f395488n);
            aVar.e(10, this.f395489o);
            aVar.e(11, this.f395490p);
            aVar.e(12, this.f395491q);
            aVar.e(13, this.f395492r);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395481d) + 0 + gl5.a.e(2, this.f395482e);
            String str2 = this.f395483f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.a(4, this.f395484g) + gl5.a.e(5, this.f395485h) + gl5.a.e(6, this.f395486i) + gl5.a.a(7, this.f395487m) + gl5.a.e(8, this.f395488n) + gl5.a.e(10, this.f395489o) + gl5.a.e(11, this.f395490p) + gl5.a.e(12, this.f395491q) + gl5.a.e(13, this.f395492r);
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
        be0 be0Var = (be0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                be0Var.f395481d = aVar3.g(iIntValue);
                return 0;
            case 2:
                be0Var.f395482e = aVar3.g(iIntValue);
                return 0;
            case 3:
                be0Var.f395483f = aVar3.k(iIntValue);
                return 0;
            case 4:
                be0Var.f395484g = aVar3.c(iIntValue);
                return 0;
            case 5:
                be0Var.f395485h = aVar3.g(iIntValue);
                return 0;
            case 6:
                be0Var.f395486i = aVar3.g(iIntValue);
                return 0;
            case 7:
                be0Var.f395487m = aVar3.c(iIntValue);
                return 0;
            case 8:
                be0Var.f395488n = aVar3.g(iIntValue);
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                be0Var.f395489o = aVar3.g(iIntValue);
                return 0;
            case 11:
                be0Var.f395490p = aVar3.g(iIntValue);
                return 0;
            case 12:
                be0Var.f395491q = aVar3.g(iIntValue);
                return 0;
            case 13:
                be0Var.f395492r = aVar3.g(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f395481d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ui_version", numValueOf, false);
            eVar.d(jSONObject, "subscribe_count_lower_limit", Integer.valueOf(this.f395482e), false);
            eVar.d(jSONObject, "comment_page_query", this.f395483f, false);
            eVar.d(jSONObject, "open_subscribe", Boolean.valueOf(this.f395484g), false);
            eVar.d(jSONObject, "request_frequency_time", Integer.valueOf(this.f395485h), false);
            eVar.d(jSONObject, "notify_request_frequency_time", Integer.valueOf(this.f395486i), false);
            eVar.d(jSONObject, "live_autoplay", Boolean.valueOf(this.f395487m), false);
            eVar.d(jSONObject, "request_mass_msg_count", Integer.valueOf(this.f395488n), false);
            eVar.d(jSONObject, "notify_msg_request_frequency_time", Integer.valueOf(this.f395489o), false);
            eVar.d(jSONObject, "main_tab_request_frequency_time", Integer.valueOf(this.f395490p), false);
            eVar.d(jSONObject, "poi_report_frequency_time", Integer.valueOf(this.f395491q), false);
            eVar.d(jSONObject, "reliable_notify_request_frequency_time", Integer.valueOf(this.f395492r), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
