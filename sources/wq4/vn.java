package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class vn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412666d;

    /* renamed from: e, reason: collision with root package name */
    public String f412667e;

    /* renamed from: f, reason: collision with root package name */
    public String f412668f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vn)) {
            return false;
        }
        vn vnVar = (vn) fVar;
        return oy0.f.a(this.f412666d, vnVar.f412666d) && oy0.f.a(this.f412667e, vnVar.f412667e) && oy0.f.a(this.f412668f, vnVar.f412668f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412666d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412667e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f412668f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f412666d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f412667e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f412668f;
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
        vn vnVar = (vn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vnVar.f412666d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vnVar.f412667e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        vnVar.f412668f = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f412666d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "IconUrl", str, false);
            eVar.d(jSONObject, "Descrption", this.f412667e, false);
            eVar.d(jSONObject, "DescFormat", this.f412668f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
