package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class r27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408670d;

    /* renamed from: e, reason: collision with root package name */
    public int f408671e;

    /* renamed from: f, reason: collision with root package name */
    public String f408672f;

    /* renamed from: g, reason: collision with root package name */
    public String f408673g;

    /* renamed from: h, reason: collision with root package name */
    public String f408674h;

    /* renamed from: i, reason: collision with root package name */
    public int f408675i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f408676m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f408677n = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r27)) {
            return false;
        }
        r27 r27Var = (r27) fVar;
        return oy0.f.a(Integer.valueOf(this.f408670d), Integer.valueOf(r27Var.f408670d)) && oy0.f.a(Integer.valueOf(this.f408671e), Integer.valueOf(r27Var.f408671e)) && oy0.f.a(this.f408672f, r27Var.f408672f) && oy0.f.a(this.f408673g, r27Var.f408673g) && oy0.f.a(this.f408674h, r27Var.f408674h) && oy0.f.a(Integer.valueOf(this.f408675i), Integer.valueOf(r27Var.f408675i)) && oy0.f.a(Boolean.valueOf(this.f408676m), Boolean.valueOf(r27Var.f408676m)) && oy0.f.a(Boolean.valueOf(this.f408677n), Boolean.valueOf(r27Var.f408677n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408670d);
            aVar.e(2, this.f408671e);
            String str = this.f408672f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f408673g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f408674h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f408675i);
            aVar.a(7, this.f408676m);
            aVar.a(8, this.f408677n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408670d) + 0 + gl5.a.e(2, this.f408671e);
            String str4 = this.f408672f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            String str5 = this.f408673g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f408674h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f408675i) + gl5.a.a(7, this.f408676m) + gl5.a.a(8, this.f408677n);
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
        r27 r27Var = (r27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r27Var.f408670d = aVar3.g(iIntValue);
                return 0;
            case 2:
                r27Var.f408671e = aVar3.g(iIntValue);
                return 0;
            case 3:
                r27Var.f408672f = aVar3.k(iIntValue);
                return 0;
            case 4:
                r27Var.f408673g = aVar3.k(iIntValue);
                return 0;
            case 5:
                r27Var.f408674h = aVar3.k(iIntValue);
                return 0;
            case 6:
                r27Var.f408675i = aVar3.g(iIntValue);
                return 0;
            case 7:
                r27Var.f408676m = aVar3.c(iIntValue);
                return 0;
            case 8:
                r27Var.f408677n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f408670d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "h5_version", numValueOf, false);
            eVar.d(jSONObject, "sub_type", Integer.valueOf(this.f408671e), false);
            eVar.d(jSONObject, "session_id", this.f408672f, false);
            eVar.d(jSONObject, "keyword_id", this.f408673g, false);
            eVar.d(jSONObject, "wording_id", this.f408674h, false);
            eVar.d(jSONObject, "sug_pos", Integer.valueOf(this.f408675i), false);
            eVar.d(jSONObject, "is_local_search", Boolean.valueOf(this.f408676m), false);
            eVar.d(jSONObject, "no_history_save", Boolean.valueOf(this.f408677n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
