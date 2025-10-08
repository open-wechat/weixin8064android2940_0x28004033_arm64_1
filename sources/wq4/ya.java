package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ya extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f415023d;

    /* renamed from: e */
    public String f415024e;

    /* renamed from: f */
    public int f415025f;

    /* renamed from: g */
    public ri6 f415026g;

    /* renamed from: h */
    public String f415027h;

    /* renamed from: i */
    public yi5 f415028i;

    /* renamed from: m */
    public String f415029m;

    /* renamed from: n */
    public String f415030n;

    /* renamed from: o */
    public String f415031o;

    /* renamed from: p */
    public String f415032p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ya)) {
            return false;
        }
        ya yaVar = (ya) fVar;
        return oy0.f.a(this.f415023d, yaVar.f415023d) && oy0.f.a(this.f415024e, yaVar.f415024e) && oy0.f.a(Integer.valueOf(this.f415025f), Integer.valueOf(yaVar.f415025f)) && oy0.f.a(this.f415026g, yaVar.f415026g) && oy0.f.a(this.f415027h, yaVar.f415027h) && oy0.f.a(this.f415028i, yaVar.f415028i) && oy0.f.a(this.f415029m, yaVar.f415029m) && oy0.f.a(this.f415030n, yaVar.f415030n) && oy0.f.a(this.f415031o, yaVar.f415031o) && oy0.f.a(this.f415032p, yaVar.f415032p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415023d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415024e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415025f);
            ri6 ri6Var = this.f415026g;
            if (ri6Var != null) {
                aVar.i(4, ri6Var.computeSize());
                this.f415026g.writeFields(aVar);
            }
            String str3 = this.f415027h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            yi5 yi5Var = this.f415028i;
            if (yi5Var != null) {
                aVar.i(6, yi5Var.computeSize());
                this.f415028i.writeFields(aVar);
            }
            String str4 = this.f415029m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f415030n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f415031o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f415032p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f415023d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f415024e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f415025f);
            ri6 ri6Var2 = this.f415026g;
            if (ri6Var2 != null) {
                iE += gl5.a.i(4, ri6Var2.computeSize());
            }
            String str10 = this.f415027h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            yi5 yi5Var2 = this.f415028i;
            if (yi5Var2 != null) {
                iE += gl5.a.i(6, yi5Var2.computeSize());
            }
            String str11 = this.f415029m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f415030n;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f415031o;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f415032p;
            return str14 != null ? iE + gl5.a.j(10, str14) : iE;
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
        ya yaVar = (ya) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yaVar.f415023d = aVar3.k(iIntValue);
                return 0;
            case 2:
                yaVar.f415024e = aVar3.k(iIntValue);
                return 0;
            case 3:
                yaVar.f415025f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ri6 ri6Var3 = new ri6();
                    if (bArr != null && bArr.length > 0) {
                        ri6Var3.parseFrom(bArr);
                    }
                    yaVar.f415026g = ri6Var3;
                }
                return 0;
            case 5:
                yaVar.f415027h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    yi5 yi5Var3 = new yi5();
                    if (bArr2 != null && bArr2.length > 0) {
                        yi5Var3.parseFrom(bArr2);
                    }
                    yaVar.f415028i = yi5Var3;
                }
                return 0;
            case 7:
                yaVar.f415029m = aVar3.k(iIntValue);
                return 0;
            case 8:
                yaVar.f415030n = aVar3.k(iIntValue);
                return 0;
            case 9:
                yaVar.f415031o = aVar3.k(iIntValue);
                return 0;
            case 10:
                yaVar.f415032p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f415023d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "scope", str, false);
            eVar.d(jSONObject, "scopeDesc", this.f415024e, false);
            eVar.d(jSONObject, "state", Integer.valueOf(this.f415025f), false);
            eVar.d(jSONObject, "userAvatarInfo", this.f415026g, false);
            eVar.d(jSONObject, "scope_sub_desc", this.f415027h, false);
            eVar.d(jSONObject, "risk_popup_info", this.f415028i, false);
            eVar.d(jSONObject, "auth_wording", this.f415029m, false);
            eVar.d(jSONObject, "bottom_desc", this.f415030n, false);
            eVar.d(jSONObject, "scope_sec_desc", this.f415031o, false);
            eVar.d(jSONObject, "item_title", this.f415032p, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
