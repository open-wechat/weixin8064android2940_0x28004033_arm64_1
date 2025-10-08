package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ge5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399844d;

    /* renamed from: e, reason: collision with root package name */
    public String f399845e;

    /* renamed from: f, reason: collision with root package name */
    public String f399846f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f399847g = false;

    /* renamed from: h, reason: collision with root package name */
    public int f399848h;

    /* renamed from: i, reason: collision with root package name */
    public int f399849i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ge5)) {
            return false;
        }
        ge5 ge5Var = (ge5) fVar;
        return oy0.f.a(Integer.valueOf(this.f399844d), Integer.valueOf(ge5Var.f399844d)) && oy0.f.a(this.f399845e, ge5Var.f399845e) && oy0.f.a(this.f399846f, ge5Var.f399846f) && oy0.f.a(Boolean.valueOf(this.f399847g), Boolean.valueOf(ge5Var.f399847g)) && oy0.f.a(Integer.valueOf(this.f399848h), Integer.valueOf(ge5Var.f399848h)) && oy0.f.a(Integer.valueOf(this.f399849i), Integer.valueOf(ge5Var.f399849i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399844d);
            String str = this.f399845e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399846f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f399847g);
            aVar.e(5, this.f399848h);
            aVar.e(6, this.f399849i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399844d) + 0;
            String str3 = this.f399845e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f399846f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.a(4, this.f399847g) + gl5.a.e(5, this.f399848h) + gl5.a.e(6, this.f399849i);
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
        ge5 ge5Var = (ge5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ge5Var.f399844d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ge5Var.f399845e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ge5Var.f399846f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ge5Var.f399847g = aVar3.c(iIntValue);
                return 0;
            case 5:
                ge5Var.f399848h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ge5Var.f399849i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f399844d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "item_type", numValueOf, false);
            eVar.d(jSONObject, oa.b.ITEM_ID, this.f399845e, false);
            eVar.d(jSONObject, "event_id", this.f399846f, false);
            eVar.d(jSONObject, "need_report", Boolean.valueOf(this.f399847g), false);
            eVar.d(jSONObject, "interval_ms", Integer.valueOf(this.f399848h), false);
            eVar.d(jSONObject, "middle_action_type", Integer.valueOf(this.f399849i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
