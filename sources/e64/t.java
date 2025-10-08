package e64;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f219338d;

    /* renamed from: e */
    public int f219339e;

    /* renamed from: f */
    public boolean f219340f;

    /* renamed from: g */
    public int f219341g;

    /* renamed from: h */
    public String f219342h;

    /* renamed from: i */
    public String f219343i;

    /* renamed from: m */
    public boolean f219344m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(Integer.valueOf(this.f219338d), Integer.valueOf(tVar.f219338d)) && oy0.f.a(Integer.valueOf(this.f219339e), Integer.valueOf(tVar.f219339e)) && oy0.f.a(Boolean.valueOf(this.f219340f), Boolean.valueOf(tVar.f219340f)) && oy0.f.a(Integer.valueOf(this.f219341g), Integer.valueOf(tVar.f219341g)) && oy0.f.a(this.f219342h, tVar.f219342h) && oy0.f.a(this.f219343i, tVar.f219343i) && oy0.f.a(Boolean.valueOf(this.f219344m), Boolean.valueOf(tVar.f219344m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219338d);
            aVar.e(2, this.f219339e);
            aVar.a(3, this.f219340f);
            aVar.e(4, this.f219341g);
            String str = this.f219342h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f219343i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.a(7, this.f219344m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219338d) + 0 + gl5.a.e(2, this.f219339e) + gl5.a.a(3, this.f219340f) + gl5.a.e(4, this.f219341g);
            String str3 = this.f219342h;
            if (str3 != null) {
                iE += gl5.a.j(5, str3);
            }
            String str4 = this.f219343i;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            return iE + gl5.a.a(7, this.f219344m);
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
        t tVar = (t) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tVar.f219338d = aVar3.g(iIntValue);
                return 0;
            case 2:
                tVar.f219339e = aVar3.g(iIntValue);
                return 0;
            case 3:
                tVar.f219340f = aVar3.c(iIntValue);
                return 0;
            case 4:
                tVar.f219341g = aVar3.g(iIntValue);
                return 0;
            case 5:
                tVar.f219342h = aVar3.k(iIntValue);
                return 0;
            case 6:
                tVar.f219343i = aVar3.k(iIntValue);
                return 0;
            case 7:
                tVar.f219344m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219338d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "scaleType", numValueOf, false);
            eVar.d(jSONObject, "pullDownScene", Integer.valueOf(this.f219339e), false);
            eVar.d(jSONObject, "isPreviewVideo", Boolean.valueOf(this.f219340f), false);
            eVar.d(jSONObject, "statusCreateTime", Integer.valueOf(this.f219341g), false);
            eVar.d(jSONObject, "textStatusId", this.f219342h, false);
            eVar.d(jSONObject, "userName", this.f219343i, false);
            eVar.d(jSONObject, "isContextResumedOnInitPullDownView", Boolean.valueOf(this.f219344m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
