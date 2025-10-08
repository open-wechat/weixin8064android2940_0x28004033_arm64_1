package e64;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219380d;

    /* renamed from: e, reason: collision with root package name */
    public String f219381e;

    /* renamed from: f, reason: collision with root package name */
    public String f219382f;

    /* renamed from: g, reason: collision with root package name */
    public int f219383g;

    /* renamed from: h, reason: collision with root package name */
    public int f219384h;

    /* renamed from: i, reason: collision with root package name */
    public String f219385i;

    /* renamed from: m, reason: collision with root package name */
    public String f219386m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) fVar;
        return oy0.f.a(this.f219380d, x1Var.f219380d) && oy0.f.a(this.f219381e, x1Var.f219381e) && oy0.f.a(this.f219382f, x1Var.f219382f) && oy0.f.a(Integer.valueOf(this.f219383g), Integer.valueOf(x1Var.f219383g)) && oy0.f.a(Integer.valueOf(this.f219384h), Integer.valueOf(x1Var.f219384h)) && oy0.f.a(this.f219385i, x1Var.f219385i) && oy0.f.a(this.f219386m, x1Var.f219386m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219380d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219381e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219382f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f219383g);
            aVar.e(5, this.f219384h);
            String str4 = this.f219385i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f219386m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f219380d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f219381e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f219382f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f219383g) + gl5.a.e(5, this.f219384h);
            String str9 = this.f219385i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f219386m;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        x1 x1Var = (x1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x1Var.f219380d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x1Var.f219381e = aVar3.k(iIntValue);
                return 0;
            case 3:
                x1Var.f219382f = aVar3.k(iIntValue);
                return 0;
            case 4:
                x1Var.f219383g = aVar3.g(iIntValue);
                return 0;
            case 5:
                x1Var.f219384h = aVar3.g(iIntValue);
                return 0;
            case 6:
                x1Var.f219385i = aVar3.k(iIntValue);
                return 0;
            case 7:
                x1Var.f219386m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219380d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, ConstantsKinda.INTENT_LITEAPP_APPID, str, false);
            eVar.d(jSONObject, ConstantsKinda.INTENT_LITEAPP_PATH, this.f219381e, false);
            eVar.d(jSONObject, d4.COL_USERNAME, this.f219382f, false);
            eVar.d(jSONObject, "version_type", Integer.valueOf(this.f219383g), false);
            eVar.d(jSONObject, "version_num", Integer.valueOf(this.f219384h), false);
            eVar.d(jSONObject, "icon_url", this.f219385i, false);
            eVar.d(jSONObject, ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, this.f219386m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
