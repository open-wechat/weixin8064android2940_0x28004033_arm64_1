package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class mt3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405138d;

    /* renamed from: e, reason: collision with root package name */
    public String f405139e;

    /* renamed from: f, reason: collision with root package name */
    public String f405140f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mt3)) {
            return false;
        }
        mt3 mt3Var = (mt3) fVar;
        return oy0.f.a(this.f405138d, mt3Var.f405138d) && oy0.f.a(this.f405139e, mt3Var.f405139e) && oy0.f.a(this.f405140f, mt3Var.f405140f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405138d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405139e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405140f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f405138d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f405139e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f405140f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        mt3 mt3Var = (mt3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mt3Var.f405138d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mt3Var.f405139e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        mt3Var.f405140f = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405138d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Appid", str, false);
            eVar.d(jSONObject, "Page", this.f405139e, false);
            eVar.d(jSONObject, "Query", this.f405140f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
