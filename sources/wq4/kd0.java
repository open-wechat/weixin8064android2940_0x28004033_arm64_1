package wq4;

import org.json.JSONObject;

/* loaded from: classes12.dex */
public class kd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f403046d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f403047e;

    /* renamed from: f, reason: collision with root package name */
    public int f403048f;

    /* renamed from: g, reason: collision with root package name */
    public int f403049g;

    /* renamed from: h, reason: collision with root package name */
    public int f403050h;

    /* renamed from: i, reason: collision with root package name */
    public int f403051i;

    /* renamed from: m, reason: collision with root package name */
    public int f403052m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f403053n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f403054o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f403055p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f403056q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kd0)) {
            return false;
        }
        kd0 kd0Var = (kd0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f403046d), Boolean.valueOf(kd0Var.f403046d)) && oy0.f.a(Boolean.valueOf(this.f403047e), Boolean.valueOf(kd0Var.f403047e)) && oy0.f.a(Integer.valueOf(this.f403048f), Integer.valueOf(kd0Var.f403048f)) && oy0.f.a(Integer.valueOf(this.f403049g), Integer.valueOf(kd0Var.f403049g)) && oy0.f.a(Integer.valueOf(this.f403050h), Integer.valueOf(kd0Var.f403050h)) && oy0.f.a(Integer.valueOf(this.f403051i), Integer.valueOf(kd0Var.f403051i)) && oy0.f.a(Integer.valueOf(this.f403052m), Integer.valueOf(kd0Var.f403052m)) && oy0.f.a(Boolean.valueOf(this.f403053n), Boolean.valueOf(kd0Var.f403053n)) && oy0.f.a(Boolean.valueOf(this.f403054o), Boolean.valueOf(kd0Var.f403054o)) && oy0.f.a(Boolean.valueOf(this.f403055p), Boolean.valueOf(kd0Var.f403055p)) && oy0.f.a(Boolean.valueOf(this.f403056q), Boolean.valueOf(kd0Var.f403056q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f403046d);
            aVar.a(2, this.f403047e);
            aVar.e(3, this.f403048f);
            aVar.e(4, this.f403049g);
            aVar.e(5, this.f403050h);
            aVar.e(6, this.f403051i);
            aVar.e(7, this.f403052m);
            aVar.a(8, this.f403053n);
            aVar.a(9, this.f403054o);
            aVar.a(10, this.f403055p);
            aVar.a(11, this.f403056q);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f403046d) + 0 + gl5.a.a(2, this.f403047e) + gl5.a.e(3, this.f403048f) + gl5.a.e(4, this.f403049g) + gl5.a.e(5, this.f403050h) + gl5.a.e(6, this.f403051i) + gl5.a.e(7, this.f403052m) + gl5.a.a(8, this.f403053n) + gl5.a.a(9, this.f403054o) + gl5.a.a(10, this.f403055p) + gl5.a.a(11, this.f403056q);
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
        kd0 kd0Var = (kd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kd0Var.f403046d = aVar3.c(iIntValue);
                return 0;
            case 2:
                kd0Var.f403047e = aVar3.c(iIntValue);
                return 0;
            case 3:
                kd0Var.f403048f = aVar3.g(iIntValue);
                return 0;
            case 4:
                kd0Var.f403049g = aVar3.g(iIntValue);
                return 0;
            case 5:
                kd0Var.f403050h = aVar3.g(iIntValue);
                return 0;
            case 6:
                kd0Var.f403051i = aVar3.g(iIntValue);
                return 0;
            case 7:
                kd0Var.f403052m = aVar3.g(iIntValue);
                return 0;
            case 8:
                kd0Var.f403053n = aVar3.c(iIntValue);
                return 0;
            case 9:
                kd0Var.f403054o = aVar3.c(iIntValue);
                return 0;
            case 10:
                kd0Var.f403055p = aVar3.c(iIntValue);
                return 0;
            case 11:
                kd0Var.f403056q = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolValueOf = Boolean.valueOf(this.f403046d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "NeedPreloadFold", boolValueOf, false);
            eVar.d(jSONObject, "NeedPreload", Boolean.valueOf(this.f403047e), false);
            eVar.d(jSONObject, "PreloadTopNum", Integer.valueOf(this.f403048f), false);
            eVar.d(jSONObject, "PreloadInterval", Integer.valueOf(this.f403049g), false);
            eVar.d(jSONObject, "PreloadSyncGap", Integer.valueOf(this.f403050h), false);
            eVar.d(jSONObject, "PreloadPicGap", Integer.valueOf(this.f403051i), false);
            eVar.d(jSONObject, "PreloadPicLimit", Integer.valueOf(this.f403052m), false);
            eVar.d(jSONObject, "NeedPreloadAtForeground", Boolean.valueOf(this.f403053n), false);
            eVar.d(jSONObject, "NeedPreloadAtChatList", Boolean.valueOf(this.f403054o), false);
            eVar.d(jSONObject, "NeedPreloadAtAppMsgExpose", Boolean.valueOf(this.f403055p), false);
            eVar.d(jSONObject, "NeedCheckTabAtForegroundPreload", Boolean.valueOf(this.f403056q), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
