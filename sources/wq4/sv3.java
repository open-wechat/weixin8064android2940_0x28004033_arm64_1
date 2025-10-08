package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class sv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public float f410222d;

    /* renamed from: e */
    public float f410223e;

    /* renamed from: f */
    public int f410224f;

    /* renamed from: g */
    public String f410225g;

    /* renamed from: h */
    public String f410226h;

    /* renamed from: i */
    public int f410227i;

    /* renamed from: m */
    public String f410228m;

    /* renamed from: n */
    public int f410229n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sv3)) {
            return false;
        }
        sv3 sv3Var = (sv3) fVar;
        return oy0.f.a(Float.valueOf(this.f410222d), Float.valueOf(sv3Var.f410222d)) && oy0.f.a(Float.valueOf(this.f410223e), Float.valueOf(sv3Var.f410223e)) && oy0.f.a(Integer.valueOf(this.f410224f), Integer.valueOf(sv3Var.f410224f)) && oy0.f.a(this.f410225g, sv3Var.f410225g) && oy0.f.a(this.f410226h, sv3Var.f410226h) && oy0.f.a(Integer.valueOf(this.f410227i), Integer.valueOf(sv3Var.f410227i)) && oy0.f.a(this.f410228m, sv3Var.f410228m) && oy0.f.a(Integer.valueOf(this.f410229n), Integer.valueOf(sv3Var.f410229n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f410222d);
            aVar.d(2, this.f410223e);
            aVar.e(3, this.f410224f);
            String str = this.f410225g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f410226h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f410227i);
            String str3 = this.f410228m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f410229n);
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f410222d) + 0 + gl5.a.d(2, this.f410223e) + gl5.a.e(3, this.f410224f);
            String str4 = this.f410225g;
            if (str4 != null) {
                iD += gl5.a.j(4, str4);
            }
            String str5 = this.f410226h;
            if (str5 != null) {
                iD += gl5.a.j(5, str5);
            }
            int iE = iD + gl5.a.e(6, this.f410227i);
            String str6 = this.f410228m;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            return iE + gl5.a.e(8, this.f410229n);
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
        sv3 sv3Var = (sv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sv3Var.f410222d = aVar3.f(iIntValue);
                return 0;
            case 2:
                sv3Var.f410223e = aVar3.f(iIntValue);
                return 0;
            case 3:
                sv3Var.f410224f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sv3Var.f410225g = aVar3.k(iIntValue);
                return 0;
            case 5:
                sv3Var.f410226h = aVar3.k(iIntValue);
                return 0;
            case 6:
                sv3Var.f410227i = aVar3.g(iIntValue);
                return 0;
            case 7:
                sv3Var.f410228m = aVar3.k(iIntValue);
                return 0;
            case 8:
                sv3Var.f410229n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Float fValueOf = Float.valueOf(this.f410222d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Longitude", fValueOf, false);
            eVar.d(jSONObject, "Latitude", Float.valueOf(this.f410223e), false);
            eVar.d(jSONObject, "Precision", Integer.valueOf(this.f410224f), false);
            eVar.d(jSONObject, "MacAddr", this.f410225g, false);
            eVar.d(jSONObject, "CellId", this.f410226h, false);
            eVar.d(jSONObject, "GPSSource", Integer.valueOf(this.f410227i), false);
            eVar.d(jSONObject, "Address", this.f410228m, false);
            eVar.d(jSONObject, "AddrFlag", Integer.valueOf(this.f410229n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
