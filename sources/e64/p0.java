package e64;

import gl.d4;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class p0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f219286d;

    /* renamed from: e */
    public String f219287e;

    /* renamed from: f */
    public String f219288f;

    /* renamed from: g */
    public String f219289g;

    /* renamed from: h */
    public int f219290h;

    /* renamed from: i */
    public int f219291i;

    /* renamed from: m */
    public int f219292m;

    /* renamed from: n */
    public int f219293n;

    /* renamed from: o */
    public int f219294o;

    /* renamed from: p */
    public int f219295p;

    /* renamed from: q */
    public String f219296q;

    /* renamed from: r */
    public long f219297r;

    /* renamed from: s */
    public long f219298s;

    /* renamed from: t */
    public long f219299t;

    /* renamed from: u */
    public int f219300u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) fVar;
        return oy0.f.a(this.f219286d, p0Var.f219286d) && oy0.f.a(this.f219287e, p0Var.f219287e) && oy0.f.a(this.f219288f, p0Var.f219288f) && oy0.f.a(this.f219289g, p0Var.f219289g) && oy0.f.a(Integer.valueOf(this.f219290h), Integer.valueOf(p0Var.f219290h)) && oy0.f.a(Integer.valueOf(this.f219291i), Integer.valueOf(p0Var.f219291i)) && oy0.f.a(Integer.valueOf(this.f219292m), Integer.valueOf(p0Var.f219292m)) && oy0.f.a(Integer.valueOf(this.f219293n), Integer.valueOf(p0Var.f219293n)) && oy0.f.a(Integer.valueOf(this.f219294o), Integer.valueOf(p0Var.f219294o)) && oy0.f.a(Integer.valueOf(this.f219295p), Integer.valueOf(p0Var.f219295p)) && oy0.f.a(this.f219296q, p0Var.f219296q) && oy0.f.a(Long.valueOf(this.f219297r), Long.valueOf(p0Var.f219297r)) && oy0.f.a(Long.valueOf(this.f219298s), Long.valueOf(p0Var.f219298s)) && oy0.f.a(Long.valueOf(this.f219299t), Long.valueOf(p0Var.f219299t)) && oy0.f.a(Integer.valueOf(this.f219300u), Integer.valueOf(p0Var.f219300u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219286d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219287e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219288f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f219289g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f219290h);
            aVar.e(6, this.f219291i);
            aVar.e(7, this.f219292m);
            aVar.e(8, this.f219293n);
            aVar.e(9, this.f219294o);
            aVar.e(10, this.f219295p);
            String str5 = this.f219296q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            aVar.h(12, this.f219297r);
            aVar.h(13, this.f219298s);
            aVar.h(14, this.f219299t);
            aVar.e(15, this.f219300u);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f219286d;
            int iJ = str6 != null ? gl5.a.j(1, str6) + 0 : 0;
            String str7 = this.f219287e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f219288f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f219289g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f219290h) + gl5.a.e(6, this.f219291i) + gl5.a.e(7, this.f219292m) + gl5.a.e(8, this.f219293n) + gl5.a.e(9, this.f219294o) + gl5.a.e(10, this.f219295p);
            String str10 = this.f219296q;
            if (str10 != null) {
                iE += gl5.a.j(11, str10);
            }
            return iE + gl5.a.h(12, this.f219297r) + gl5.a.h(13, this.f219298s) + gl5.a.h(14, this.f219299t) + gl5.a.e(15, this.f219300u);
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
        p0 p0Var = (p0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p0Var.f219286d = aVar3.k(iIntValue);
                return 0;
            case 2:
                p0Var.f219287e = aVar3.k(iIntValue);
                return 0;
            case 3:
                p0Var.f219288f = aVar3.k(iIntValue);
                return 0;
            case 4:
                p0Var.f219289g = aVar3.k(iIntValue);
                return 0;
            case 5:
                p0Var.f219290h = aVar3.g(iIntValue);
                return 0;
            case 6:
                p0Var.f219291i = aVar3.g(iIntValue);
                return 0;
            case 7:
                p0Var.f219292m = aVar3.g(iIntValue);
                return 0;
            case 8:
                p0Var.f219293n = aVar3.g(iIntValue);
                return 0;
            case 9:
                p0Var.f219294o = aVar3.g(iIntValue);
                return 0;
            case 10:
                p0Var.f219295p = aVar3.g(iIntValue);
                return 0;
            case 11:
                p0Var.f219296q = aVar3.k(iIntValue);
                return 0;
            case 12:
                p0Var.f219297r = aVar3.i(iIntValue);
                return 0;
            case 13:
                p0Var.f219298s = aVar3.i(iIntValue);
                return 0;
            case 14:
                p0Var.f219299t = aVar3.i(iIntValue);
                return 0;
            case 15:
                p0Var.f219300u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219286d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "sessionId", str, false);
            eVar.d(jSONObject, d4.COL_USERNAME, this.f219287e, false);
            eVar.d(jSONObject, "sourceExtraInfo", this.f219288f, false);
            eVar.d(jSONObject, "currLikeIcon", this.f219289g, false);
            eVar.d(jSONObject, "currSameFriCnt", Integer.valueOf(this.f219290h), false);
            eVar.d(jSONObject, "currChattingCnt", Integer.valueOf(this.f219291i), false);
            eVar.d(jSONObject, "currScene", Integer.valueOf(this.f219292m), false);
            eVar.d(jSONObject, "newMsgNum", Integer.valueOf(this.f219293n), false);
            eVar.d(jSONObject, "listPos", Integer.valueOf(this.f219294o), false);
            eVar.d(jSONObject, "isInPullDownMode", Integer.valueOf(this.f219295p), false);
            eVar.d(jSONObject, "sourceFeedId", this.f219296q, false);
            eVar.d(jSONObject, "broadcastDuration", Long.valueOf(this.f219297r), false);
            eVar.d(jSONObject, "broadcastCycle", Long.valueOf(this.f219298s), false);
            eVar.d(jSONObject, "sameFriendPageSource", Long.valueOf(this.f219299t), false);
            eVar.d(jSONObject, "hasExpandFoldButton", Integer.valueOf(this.f219300u), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
