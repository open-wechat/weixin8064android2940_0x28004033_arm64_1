package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gi4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399948d;

    /* renamed from: e, reason: collision with root package name */
    public String f399949e;

    /* renamed from: f, reason: collision with root package name */
    public int f399950f;

    /* renamed from: g, reason: collision with root package name */
    public int f399951g;

    /* renamed from: h, reason: collision with root package name */
    public int f399952h;

    /* renamed from: i, reason: collision with root package name */
    public int f399953i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gi4)) {
            return false;
        }
        gi4 gi4Var = (gi4) fVar;
        return oy0.f.a(this.f399948d, gi4Var.f399948d) && oy0.f.a(this.f399949e, gi4Var.f399949e) && oy0.f.a(Integer.valueOf(this.f399950f), Integer.valueOf(gi4Var.f399950f)) && oy0.f.a(Integer.valueOf(this.f399951g), Integer.valueOf(gi4Var.f399951g)) && oy0.f.a(Integer.valueOf(this.f399952h), Integer.valueOf(gi4Var.f399952h)) && oy0.f.a(Integer.valueOf(this.f399953i), Integer.valueOf(gi4Var.f399953i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399948d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399949e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f399950f);
            aVar.e(4, this.f399951g);
            aVar.e(5, this.f399952h);
            aVar.e(7, this.f399953i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f399948d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f399949e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f399950f) + gl5.a.e(4, this.f399951g) + gl5.a.e(5, this.f399952h) + gl5.a.e(7, this.f399953i);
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
        gi4 gi4Var = (gi4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gi4Var.f399948d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gi4Var.f399949e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gi4Var.f399950f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            gi4Var.f399951g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            gi4Var.f399952h = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 7) {
            return -1;
        }
        gi4Var.f399953i = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f399948d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "PortList", str, false);
            eVar.d(jSONObject, "TimeoutList", this.f399949e, false);
            eVar.d(jSONObject, "MinNoopInterval", Integer.valueOf(this.f399950f), false);
            eVar.d(jSONObject, "MaxNoopInterval", Integer.valueOf(this.f399951g), false);
            eVar.d(jSONObject, "TypingInterval", Integer.valueOf(this.f399952h), false);
            eVar.d(jSONObject, "NoopIntervalTime", Integer.valueOf(this.f399953i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
