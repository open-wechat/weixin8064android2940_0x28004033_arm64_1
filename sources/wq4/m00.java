package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f404565d;

    /* renamed from: e */
    public int f404566e;

    /* renamed from: f */
    public int f404567f;

    /* renamed from: g */
    public boolean f404568g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m00)) {
            return false;
        }
        m00 m00Var = (m00) fVar;
        return oy0.f.a(Integer.valueOf(this.f404565d), Integer.valueOf(m00Var.f404565d)) && oy0.f.a(Integer.valueOf(this.f404566e), Integer.valueOf(m00Var.f404566e)) && oy0.f.a(Integer.valueOf(this.f404567f), Integer.valueOf(m00Var.f404567f)) && oy0.f.a(Boolean.valueOf(this.f404568g), Boolean.valueOf(m00Var.f404568g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404565d);
            aVar.e(2, this.f404566e);
            aVar.e(3, this.f404567f);
            aVar.a(4, this.f404568g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f404565d) + 0 + gl5.a.e(2, this.f404566e) + gl5.a.e(3, this.f404567f) + gl5.a.a(4, this.f404568g);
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
        m00 m00Var = (m00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m00Var.f404565d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m00Var.f404566e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            m00Var.f404567f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        m00Var.f404568g = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f404565d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BizSwitch", numValueOf, false);
            eVar.d(jSONObject, "WeappSwitch", Integer.valueOf(this.f404566e), false);
            eVar.d(jSONObject, "FinderSwitch", Integer.valueOf(this.f404567f), false);
            eVar.d(jSONObject, "ChildModeSwitch", Boolean.valueOf(this.f404568g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
