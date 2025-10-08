package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class pn3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407528d;

    /* renamed from: e, reason: collision with root package name */
    public String f407529e;

    /* renamed from: f, reason: collision with root package name */
    public int f407530f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pn3)) {
            return false;
        }
        pn3 pn3Var = (pn3) fVar;
        return oy0.f.a(this.f407528d, pn3Var.f407528d) && oy0.f.a(this.f407529e, pn3Var.f407529e) && oy0.f.a(Integer.valueOf(this.f407530f), Integer.valueOf(pn3Var.f407530f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407528d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407529e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f407530f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f407528d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f407529e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f407530f);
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
        pn3 pn3Var = (pn3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pn3Var.f407528d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pn3Var.f407529e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        pn3Var.f407530f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f407528d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Origin", str, false);
            eVar.d(jSONObject, "Substitute", this.f407529e, false);
            eVar.d(jSONObject, "Priority", Integer.valueOf(this.f407530f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
