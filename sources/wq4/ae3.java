package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ae3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394696d;

    /* renamed from: e, reason: collision with root package name */
    public String f394697e;

    /* renamed from: f, reason: collision with root package name */
    public String f394698f;

    /* renamed from: g, reason: collision with root package name */
    public String f394699g;

    /* renamed from: h, reason: collision with root package name */
    public int f394700h;

    /* renamed from: i, reason: collision with root package name */
    public String f394701i;

    /* renamed from: m, reason: collision with root package name */
    public String f394702m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ae3)) {
            return false;
        }
        ae3 ae3Var = (ae3) fVar;
        return oy0.f.a(Integer.valueOf(this.f394696d), Integer.valueOf(ae3Var.f394696d)) && oy0.f.a(this.f394697e, ae3Var.f394697e) && oy0.f.a(this.f394698f, ae3Var.f394698f) && oy0.f.a(this.f394699g, ae3Var.f394699g) && oy0.f.a(Integer.valueOf(this.f394700h), Integer.valueOf(ae3Var.f394700h)) && oy0.f.a(this.f394701i, ae3Var.f394701i) && oy0.f.a(this.f394702m, ae3Var.f394702m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394696d);
            String str = this.f394697e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394698f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f394699g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f394700h);
            String str4 = this.f394701i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f394702m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394696d) + 0;
            String str6 = this.f394697e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f394698f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f394699g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            int iE2 = iE + gl5.a.e(5, this.f394700h);
            String str9 = this.f394701i;
            if (str9 != null) {
                iE2 += gl5.a.j(6, str9);
            }
            String str10 = this.f394702m;
            return str10 != null ? iE2 + gl5.a.j(7, str10) : iE2;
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
        ae3 ae3Var = (ae3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ae3Var.f394696d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ae3Var.f394697e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ae3Var.f394698f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ae3Var.f394699g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ae3Var.f394700h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ae3Var.f394701i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ae3Var.f394702m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f394696d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Scene", numValueOf, false);
            eVar.d(jSONObject, "SessionId", this.f394697e, false);
            eVar.d(jSONObject, "RequestId", this.f394698f, false);
            eVar.d(jSONObject, "SearchId", this.f394699g, false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f394700h), false);
            eVar.d(jSONObject, "Query", this.f394701i, false);
            eVar.d(jSONObject, "Content", this.f394702m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
