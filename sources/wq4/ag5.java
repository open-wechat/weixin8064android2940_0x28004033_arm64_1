package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ag5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394761d;

    /* renamed from: e, reason: collision with root package name */
    public String f394762e;

    /* renamed from: f, reason: collision with root package name */
    public String f394763f;

    /* renamed from: g, reason: collision with root package name */
    public String f394764g;

    /* renamed from: h, reason: collision with root package name */
    public String f394765h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ag5)) {
            return false;
        }
        ag5 ag5Var = (ag5) fVar;
        return oy0.f.a(this.f394761d, ag5Var.f394761d) && oy0.f.a(this.f394762e, ag5Var.f394762e) && oy0.f.a(this.f394763f, ag5Var.f394763f) && oy0.f.a(this.f394764g, ag5Var.f394764g) && oy0.f.a(this.f394765h, ag5Var.f394765h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394761d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394762e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394763f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f394764g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f394765h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f394761d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f394762e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f394763f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f394764g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f394765h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        ag5 ag5Var = (ag5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ag5Var.f394761d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ag5Var.f394762e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ag5Var.f394763f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ag5Var.f394764g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ag5Var.f394765h = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f394761d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "DocId", str, false);
            eVar.d(jSONObject, "Title", this.f394762e, false);
            eVar.d(jSONObject, "Desc", this.f394763f, false);
            eVar.d(jSONObject, "IconUrl", this.f394764g, false);
            eVar.d(jSONObject, "Source", this.f394765h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
