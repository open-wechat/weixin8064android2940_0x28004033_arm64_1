package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ym0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f415324d;

    /* renamed from: e */
    public String f415325e;

    /* renamed from: f */
    public boolean f415326f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ym0)) {
            return false;
        }
        ym0 ym0Var = (ym0) fVar;
        return oy0.f.a(this.f415324d, ym0Var.f415324d) && oy0.f.a(this.f415325e, ym0Var.f415325e) && oy0.f.a(Boolean.valueOf(this.f415326f), Boolean.valueOf(ym0Var.f415326f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415324d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415325e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.a(3, this.f415326f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f415324d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f415325e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.a(3, this.f415326f);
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
        ym0 ym0Var = (ym0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ym0Var.f415324d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ym0Var.f415325e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ym0Var.f415326f = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f415324d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, gl.d4.COL_ID, str, false);
            eVar.d(jSONObject, "wording", this.f415325e, false);
            eVar.d(jSONObject, "isUseToConfirm", Boolean.valueOf(this.f415326f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
