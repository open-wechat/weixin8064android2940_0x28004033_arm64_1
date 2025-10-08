package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fy5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f399500d;

    /* renamed from: e */
    public String f399501e;

    /* renamed from: f */
    public long f399502f;

    /* renamed from: g */
    public int f399503g;

    /* renamed from: h */
    public int f399504h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fy5)) {
            return false;
        }
        fy5 fy5Var = (fy5) fVar;
        return oy0.f.a(Integer.valueOf(this.f399500d), Integer.valueOf(fy5Var.f399500d)) && oy0.f.a(this.f399501e, fy5Var.f399501e) && oy0.f.a(Long.valueOf(this.f399502f), Long.valueOf(fy5Var.f399502f)) && oy0.f.a(Integer.valueOf(this.f399503g), Integer.valueOf(fy5Var.f399503g)) && oy0.f.a(Integer.valueOf(this.f399504h), Integer.valueOf(fy5Var.f399504h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399500d);
            String str = this.f399501e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f399502f);
            aVar.e(4, this.f399503g);
            aVar.e(5, this.f399504h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399500d) + 0;
            String str2 = this.f399501e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.h(3, this.f399502f) + gl5.a.e(4, this.f399503g) + gl5.a.e(5, this.f399504h);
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
        fy5 fy5Var = (fy5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fy5Var.f399500d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fy5Var.f399501e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fy5Var.f399502f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fy5Var.f399503g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fy5Var.f399504h = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f399500d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "SnsFlag", numValueOf, false);
            eVar.d(jSONObject, "SnsBGImgID", this.f399501e, false);
            eVar.d(jSONObject, "SnsBGObjectID", Long.valueOf(this.f399502f), false);
            eVar.d(jSONObject, "SnsFlagEx", Integer.valueOf(this.f399503g), false);
            eVar.d(jSONObject, "SnsPrivacyRecent", Integer.valueOf(this.f399504h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
