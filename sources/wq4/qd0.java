package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class qd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408204d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f408205e;

    /* renamed from: f, reason: collision with root package name */
    public int f408206f;

    /* renamed from: g, reason: collision with root package name */
    public int f408207g;

    /* renamed from: h, reason: collision with root package name */
    public int f408208h;

    /* renamed from: i, reason: collision with root package name */
    public String f408209i;

    /* renamed from: m, reason: collision with root package name */
    public int f408210m = 180;

    /* renamed from: n, reason: collision with root package name */
    public long f408211n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qd0)) {
            return false;
        }
        qd0 qd0Var = (qd0) fVar;
        return oy0.f.a(Integer.valueOf(this.f408204d), Integer.valueOf(qd0Var.f408204d)) && oy0.f.a(Boolean.valueOf(this.f408205e), Boolean.valueOf(qd0Var.f408205e)) && oy0.f.a(Integer.valueOf(this.f408206f), Integer.valueOf(qd0Var.f408206f)) && oy0.f.a(Integer.valueOf(this.f408207g), Integer.valueOf(qd0Var.f408207g)) && oy0.f.a(Integer.valueOf(this.f408208h), Integer.valueOf(qd0Var.f408208h)) && oy0.f.a(this.f408209i, qd0Var.f408209i) && oy0.f.a(Integer.valueOf(this.f408210m), Integer.valueOf(qd0Var.f408210m)) && oy0.f.a(Long.valueOf(this.f408211n), Long.valueOf(qd0Var.f408211n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408204d);
            aVar.a(2, this.f408205e);
            aVar.e(3, this.f408206f);
            aVar.e(4, this.f408207g);
            aVar.e(5, this.f408208h);
            String str = this.f408209i;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f408210m);
            aVar.h(8, this.f408211n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408204d) + 0 + gl5.a.a(2, this.f408205e) + gl5.a.e(3, this.f408206f) + gl5.a.e(4, this.f408207g) + gl5.a.e(5, this.f408208h);
            String str2 = this.f408209i;
            if (str2 != null) {
                iE += gl5.a.j(6, str2);
            }
            return iE + gl5.a.e(7, this.f408210m) + gl5.a.h(8, this.f408211n);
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
        qd0 qd0Var = (qd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qd0Var.f408204d = aVar3.g(iIntValue);
                return 0;
            case 2:
                qd0Var.f408205e = aVar3.c(iIntValue);
                return 0;
            case 3:
                qd0Var.f408206f = aVar3.g(iIntValue);
                return 0;
            case 4:
                qd0Var.f408207g = aVar3.g(iIntValue);
                return 0;
            case 5:
                qd0Var.f408208h = aVar3.g(iIntValue);
                return 0;
            case 6:
                qd0Var.f408209i = aVar3.k(iIntValue);
                return 0;
            case 7:
                qd0Var.f408210m = aVar3.g(iIntValue);
                return 0;
            case 8:
                qd0Var.f408211n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f408204d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "control_flag", numValueOf, false);
            eVar.d(jSONObject, "is_control_group", Boolean.valueOf(this.f408205e), false);
            eVar.d(jSONObject, "control_group_flag", Integer.valueOf(this.f408206f), false);
            eVar.d(jSONObject, "show_card_flag", Integer.valueOf(this.f408207g), false);
            eVar.d(jSONObject, "lift_read_area_size", Integer.valueOf(this.f408208h), false);
            eVar.d(jSONObject, "history_box_wording", this.f408209i, false);
            eVar.d(jSONObject, "outbox_keep_pos_time", Integer.valueOf(this.f408210m), false);
            eVar.d(jSONObject, "resort_scene_bit_switch", Long.valueOf(this.f408211n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
