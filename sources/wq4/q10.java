package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class q10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407905d;

    /* renamed from: e, reason: collision with root package name */
    public String f407906e;

    /* renamed from: f, reason: collision with root package name */
    public long f407907f;

    /* renamed from: g, reason: collision with root package name */
    public long f407908g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f407909h;

    /* renamed from: i, reason: collision with root package name */
    public long f407910i;

    /* renamed from: m, reason: collision with root package name */
    public long f407911m;

    /* renamed from: n, reason: collision with root package name */
    public long f407912n;

    /* renamed from: o, reason: collision with root package name */
    public long f407913o;

    /* renamed from: p, reason: collision with root package name */
    public int f407914p;

    /* renamed from: q, reason: collision with root package name */
    public long f407915q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q10)) {
            return false;
        }
        q10 q10Var = (q10) fVar;
        return oy0.f.a(Integer.valueOf(this.f407905d), Integer.valueOf(q10Var.f407905d)) && oy0.f.a(this.f407906e, q10Var.f407906e) && oy0.f.a(Long.valueOf(this.f407907f), Long.valueOf(q10Var.f407907f)) && oy0.f.a(Long.valueOf(this.f407908g), Long.valueOf(q10Var.f407908g)) && oy0.f.a(Boolean.valueOf(this.f407909h), Boolean.valueOf(q10Var.f407909h)) && oy0.f.a(Long.valueOf(this.f407910i), Long.valueOf(q10Var.f407910i)) && oy0.f.a(Long.valueOf(this.f407911m), Long.valueOf(q10Var.f407911m)) && oy0.f.a(Long.valueOf(this.f407912n), Long.valueOf(q10Var.f407912n)) && oy0.f.a(Long.valueOf(this.f407913o), Long.valueOf(q10Var.f407913o)) && oy0.f.a(Integer.valueOf(this.f407914p), Integer.valueOf(q10Var.f407914p)) && oy0.f.a(Long.valueOf(this.f407915q), Long.valueOf(q10Var.f407915q));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.q10.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407905d);
            String str = this.f407906e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f407907f);
            aVar.h(4, this.f407908g);
            aVar.a(5, this.f407909h);
            aVar.h(6, this.f407910i);
            aVar.h(7, this.f407911m);
            aVar.h(8, this.f407912n);
            aVar.h(9, this.f407913o);
            aVar.e(100, this.f407914p);
            aVar.h(101, this.f407915q);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407905d) + 0;
            String str2 = this.f407906e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.h(3, this.f407907f) + gl5.a.h(4, this.f407908g) + gl5.a.a(5, this.f407909h) + gl5.a.h(6, this.f407910i) + gl5.a.h(7, this.f407911m) + gl5.a.h(8, this.f407912n) + gl5.a.h(9, this.f407913o) + gl5.a.e(100, this.f407914p) + gl5.a.h(101, this.f407915q);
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
        q10 q10Var = (q10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            q10Var.f407914p = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 101) {
            q10Var.f407915q = aVar3.i(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                q10Var.f407905d = aVar3.g(iIntValue);
                return 0;
            case 2:
                q10Var.f407906e = aVar3.k(iIntValue);
                return 0;
            case 3:
                q10Var.f407907f = aVar3.i(iIntValue);
                return 0;
            case 4:
                q10Var.f407908g = aVar3.i(iIntValue);
                return 0;
            case 5:
                q10Var.f407909h = aVar3.c(iIntValue);
                return 0;
            case 6:
                q10Var.f407910i = aVar3.i(iIntValue);
                return 0;
            case 7:
                q10Var.f407911m = aVar3.i(iIntValue);
                return 0;
            case 8:
                q10Var.f407912n = aVar3.i(iIntValue);
                return 0;
            case 9:
                q10Var.f407913o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f407905d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "expose_count", numValueOf, true);
            eVar.d(jSONObject, "oob", this.f407906e, true);
            eVar.d(jSONObject, "first_expose_time", Long.valueOf(this.f407907f), true);
            eVar.d(jSONObject, "rece_time", Long.valueOf(this.f407908g), true);
            eVar.d(jSONObject, "had_sync_cold_time", Boolean.valueOf(this.f407909h), true);
            eVar.d(jSONObject, "last_expose_time_stamp", Long.valueOf(this.f407910i), true);
            eVar.d(jSONObject, "last_report_time_stamp", Long.valueOf(this.f407911m), true);
            eVar.d(jSONObject, "expose_interval", Long.valueOf(this.f407912n), true);
            eVar.d(jSONObject, "last_expose_interval", Long.valueOf(this.f407913o), true);
            eVar.d(jSONObject, "had_sync_for_cold_time", Integer.valueOf(this.f407914p), true);
            eVar.d(jSONObject, "last_expose_time", Long.valueOf(this.f407915q), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
