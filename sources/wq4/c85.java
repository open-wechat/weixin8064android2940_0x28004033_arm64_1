package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class c85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396226d;

    /* renamed from: e, reason: collision with root package name */
    public String f396227e;

    /* renamed from: f, reason: collision with root package name */
    public int f396228f;

    /* renamed from: g, reason: collision with root package name */
    public int f396229g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f396230h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c85)) {
            return false;
        }
        c85 c85Var = (c85) fVar;
        return oy0.f.a(this.f396226d, c85Var.f396226d) && oy0.f.a(this.f396227e, c85Var.f396227e) && oy0.f.a(Integer.valueOf(this.f396228f), Integer.valueOf(c85Var.f396228f)) && oy0.f.a(Integer.valueOf(this.f396229g), Integer.valueOf(c85Var.f396229g)) && oy0.f.a(this.f396230h, c85Var.f396230h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396226d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396227e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f396228f);
            aVar.e(4, this.f396229g);
            String str3 = this.f396230h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396226d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f396227e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f396228f) + gl5.a.e(4, this.f396229g);
            String str6 = this.f396230h;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        c85 c85Var = (c85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c85Var.f396226d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            c85Var.f396227e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c85Var.f396228f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            c85Var.f396229g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        c85Var.f396230h = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f396226d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Summary", str, false);
            eVar.d(jSONObject, "RedPointMsgId", this.f396227e, false);
            eVar.d(jSONObject, "RedPointInvalidTime", Integer.valueOf(this.f396228f), false);
            eVar.d(jSONObject, "NoCache", Integer.valueOf(this.f396229g), false);
            eVar.d(jSONObject, "CallBackStr", this.f396230h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
