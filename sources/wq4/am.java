package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class am extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f394890d;

    /* renamed from: e */
    public String f394891e;

    /* renamed from: f */
    public String f394892f;

    /* renamed from: g */
    public int f394893g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof am)) {
            return false;
        }
        am amVar = (am) fVar;
        return oy0.f.a(this.f394890d, amVar.f394890d) && oy0.f.a(this.f394891e, amVar.f394891e) && oy0.f.a(this.f394892f, amVar.f394892f) && oy0.f.a(Integer.valueOf(this.f394893g), Integer.valueOf(amVar.f394893g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394890d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394891e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394892f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f394893g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f394890d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f394891e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f394892f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f394893g);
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
        am amVar = (am) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            amVar.f394890d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            amVar.f394891e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            amVar.f394892f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        amVar.f394893g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f394890d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Query", str, false);
            eVar.d(jSONObject, "ContextId", this.f394891e, false);
            eVar.d(jSONObject, "Url", this.f394892f, false);
            eVar.d(jSONObject, "Type", Integer.valueOf(this.f394893g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
