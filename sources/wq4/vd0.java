package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class vd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412414d;

    /* renamed from: e, reason: collision with root package name */
    public int f412415e;

    /* renamed from: f, reason: collision with root package name */
    public int f412416f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f412417g;

    /* renamed from: h, reason: collision with root package name */
    public int f412418h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vd0)) {
            return false;
        }
        vd0 vd0Var = (vd0) fVar;
        return oy0.f.a(Integer.valueOf(this.f412414d), Integer.valueOf(vd0Var.f412414d)) && oy0.f.a(Integer.valueOf(this.f412415e), Integer.valueOf(vd0Var.f412415e)) && oy0.f.a(Integer.valueOf(this.f412416f), Integer.valueOf(vd0Var.f412416f)) && oy0.f.a(Boolean.valueOf(this.f412417g), Boolean.valueOf(vd0Var.f412417g)) && oy0.f.a(Integer.valueOf(this.f412418h), Integer.valueOf(vd0Var.f412418h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412414d);
            aVar.e(2, this.f412415e);
            aVar.e(3, this.f412416f);
            aVar.a(4, this.f412417g);
            aVar.e(5, this.f412418h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f412414d) + 0 + gl5.a.e(2, this.f412415e) + gl5.a.e(3, this.f412416f) + gl5.a.a(4, this.f412417g) + gl5.a.e(5, this.f412418h);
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
        vd0 vd0Var = (vd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vd0Var.f412414d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vd0Var.f412415e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vd0Var.f412416f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            vd0Var.f412417g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        vd0Var.f412418h = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f412414d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "switch_option", numValueOf, false);
            eVar.d(jSONObject, "refresh_freq", Integer.valueOf(this.f412415e), false);
            eVar.d(jSONObject, "timing_of_preload", Integer.valueOf(this.f412416f), false);
            eVar.d(jSONObject, "show_replace_button", Boolean.valueOf(this.f412417g), false);
            eVar.d(jSONObject, "time_gap_of_loading_first", Integer.valueOf(this.f412418h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
