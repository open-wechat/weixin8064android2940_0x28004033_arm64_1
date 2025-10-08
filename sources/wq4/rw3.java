package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class rw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409362d;

    /* renamed from: e, reason: collision with root package name */
    public String f409363e;

    /* renamed from: f, reason: collision with root package name */
    public String f409364f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rw3)) {
            return false;
        }
        rw3 rw3Var = (rw3) fVar;
        return oy0.f.a(this.f409362d, rw3Var.f409362d) && oy0.f.a(this.f409363e, rw3Var.f409363e) && oy0.f.a(this.f409364f, rw3Var.f409364f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409362d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409363e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409364f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f409362d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f409363e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f409364f;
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
        rw3 rw3Var = (rw3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rw3Var.f409362d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rw3Var.f409363e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        rw3Var.f409364f = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f409362d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "LinkedinName", str, false);
            eVar.d(jSONObject, "LinkedinMemberID", this.f409363e, false);
            eVar.d(jSONObject, "LinkedinPublicUrl", this.f409364f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
