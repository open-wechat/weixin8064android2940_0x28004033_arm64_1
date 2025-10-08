package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class if6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401554d;

    /* renamed from: e, reason: collision with root package name */
    public String f401555e;

    /* renamed from: f, reason: collision with root package name */
    public String f401556f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof if6)) {
            return false;
        }
        if6 if6Var = (if6) fVar;
        return oy0.f.a(Integer.valueOf(this.f401554d), Integer.valueOf(if6Var.f401554d)) && oy0.f.a(this.f401555e, if6Var.f401555e) && oy0.f.a(this.f401556f, if6Var.f401556f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401554d);
            String str = this.f401555e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401556f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401554d) + 0;
            String str3 = this.f401555e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f401556f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
        if6 if6Var = (if6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            if6Var.f401554d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            if6Var.f401555e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        if6Var.f401556f = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f401554d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "status", numValueOf, false);
            eVar.d(jSONObject, "tousername", this.f401555e, false);
            eVar.d(jSONObject, "privacy_agreement_url", this.f401556f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
