package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class m91 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404776d;

    /* renamed from: e, reason: collision with root package name */
    public long f404777e;

    /* renamed from: f, reason: collision with root package name */
    public String f404778f;

    /* renamed from: g, reason: collision with root package name */
    public int f404779g;

    /* renamed from: h, reason: collision with root package name */
    public long f404780h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m91)) {
            return false;
        }
        m91 m91Var = (m91) fVar;
        return oy0.f.a(this.f404776d, m91Var.f404776d) && oy0.f.a(Long.valueOf(this.f404777e), Long.valueOf(m91Var.f404777e)) && oy0.f.a(this.f404778f, m91Var.f404778f) && oy0.f.a(Integer.valueOf(this.f404779g), Integer.valueOf(m91Var.f404779g)) && oy0.f.a(Long.valueOf(this.f404780h), Long.valueOf(m91Var.f404780h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404776d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f404777e);
            String str2 = this.f404778f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f404779g);
            aVar.h(5, this.f404780h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f404776d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f404777e);
            String str4 = this.f404778f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f404779g) + gl5.a.h(5, this.f404780h);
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
        m91 m91Var = (m91) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m91Var.f404776d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m91Var.f404777e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            m91Var.f404778f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            m91Var.f404779g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        m91Var.f404780h = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f404776d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Nickname", str, false);
            eVar.d(jSONObject, "UpdateTime", Long.valueOf(this.f404777e), false);
            eVar.d(jSONObject, "HeadImgUrl", this.f404778f, false);
            eVar.d(jSONObject, "SpamFlag", Integer.valueOf(this.f404779g), false);
            eVar.d(jSONObject, "DeleteTime", Long.valueOf(this.f404780h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
