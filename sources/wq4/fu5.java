package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class fu5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399392d;

    /* renamed from: e, reason: collision with root package name */
    public String f399393e;

    /* renamed from: f, reason: collision with root package name */
    public String f399394f;

    /* renamed from: g, reason: collision with root package name */
    public int f399395g;

    /* renamed from: h, reason: collision with root package name */
    public int f399396h;

    /* renamed from: i, reason: collision with root package name */
    public String f399397i;

    /* renamed from: m, reason: collision with root package name */
    public String f399398m;

    /* renamed from: n, reason: collision with root package name */
    public String f399399n;

    /* renamed from: o, reason: collision with root package name */
    public String f399400o;

    /* renamed from: p, reason: collision with root package name */
    public String f399401p;

    /* renamed from: q, reason: collision with root package name */
    public int f399402q;

    /* renamed from: r, reason: collision with root package name */
    public int f399403r;

    /* renamed from: s, reason: collision with root package name */
    public int f399404s;

    /* renamed from: t, reason: collision with root package name */
    public int f399405t;

    /* renamed from: u, reason: collision with root package name */
    public int f399406u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fu5)) {
            return false;
        }
        fu5 fu5Var = (fu5) fVar;
        return oy0.f.a(this.f399392d, fu5Var.f399392d) && oy0.f.a(this.f399393e, fu5Var.f399393e) && oy0.f.a(this.f399394f, fu5Var.f399394f) && oy0.f.a(Integer.valueOf(this.f399395g), Integer.valueOf(fu5Var.f399395g)) && oy0.f.a(Integer.valueOf(this.f399396h), Integer.valueOf(fu5Var.f399396h)) && oy0.f.a(this.f399397i, fu5Var.f399397i) && oy0.f.a(this.f399398m, fu5Var.f399398m) && oy0.f.a(this.f399399n, fu5Var.f399399n) && oy0.f.a(this.f399400o, fu5Var.f399400o) && oy0.f.a(this.f399401p, fu5Var.f399401p) && oy0.f.a(Integer.valueOf(this.f399402q), Integer.valueOf(fu5Var.f399402q)) && oy0.f.a(Integer.valueOf(this.f399403r), Integer.valueOf(fu5Var.f399403r)) && oy0.f.a(Integer.valueOf(this.f399404s), Integer.valueOf(fu5Var.f399404s)) && oy0.f.a(Integer.valueOf(this.f399405t), Integer.valueOf(fu5Var.f399405t)) && oy0.f.a(Integer.valueOf(this.f399406u), Integer.valueOf(fu5Var.f399406u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399392d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399393e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399394f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f399395g);
            aVar.e(5, this.f399396h);
            String str4 = this.f399397i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f399398m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f399399n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f399400o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f399401p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            aVar.e(11, this.f399402q);
            aVar.e(12, this.f399403r);
            aVar.e(13, this.f399404s);
            aVar.e(14, this.f399405t);
            aVar.e(15, this.f399406u);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f399392d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f399393e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f399394f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            int iE = iJ + gl5.a.e(4, this.f399395g) + gl5.a.e(5, this.f399396h);
            String str12 = this.f399397i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f399398m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f399399n;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            String str15 = this.f399400o;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            String str16 = this.f399401p;
            if (str16 != null) {
                iE += gl5.a.j(10, str16);
            }
            return iE + gl5.a.e(11, this.f399402q) + gl5.a.e(12, this.f399403r) + gl5.a.e(13, this.f399404s) + gl5.a.e(14, this.f399405t) + gl5.a.e(15, this.f399406u);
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
        fu5 fu5Var = (fu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fu5Var.f399392d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fu5Var.f399393e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fu5Var.f399394f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fu5Var.f399395g = aVar3.g(iIntValue);
                return 0;
            case 5:
                fu5Var.f399396h = aVar3.g(iIntValue);
                return 0;
            case 6:
                fu5Var.f399397i = aVar3.k(iIntValue);
                return 0;
            case 7:
                fu5Var.f399398m = aVar3.k(iIntValue);
                return 0;
            case 8:
                fu5Var.f399399n = aVar3.k(iIntValue);
                return 0;
            case 9:
                fu5Var.f399400o = aVar3.k(iIntValue);
                return 0;
            case 10:
                fu5Var.f399401p = aVar3.k(iIntValue);
                return 0;
            case 11:
                fu5Var.f399402q = aVar3.g(iIntValue);
                return 0;
            case 12:
                fu5Var.f399403r = aVar3.g(iIntValue);
                return 0;
            case 13:
                fu5Var.f399404s = aVar3.g(iIntValue);
                return 0;
            case 14:
                fu5Var.f399405t = aVar3.g(iIntValue);
                return 0;
            case 15:
                fu5Var.f399406u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f399392d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "PickedWord", str, false);
            eVar.d(jSONObject, "PrefixText", this.f399393e, false);
            eVar.d(jSONObject, "SuffixText", this.f399394f, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f399395g), false);
            eVar.d(jSONObject, "MainIndex", Integer.valueOf(this.f399396h), false);
            eVar.d(jSONObject, "Url", this.f399397i, false);
            eVar.d(jSONObject, "Title", this.f399398m, false);
            eVar.d(jSONObject, "SubPickedWord", this.f399399n, false);
            eVar.d(jSONObject, "SubPrefixText", this.f399400o, false);
            eVar.d(jSONObject, "SubSuffixText", this.f399401p, false);
            eVar.d(jSONObject, "SubIndex", Integer.valueOf(this.f399402q), false);
            eVar.d(jSONObject, "TagNewLineBefore", Integer.valueOf(this.f399403r), false);
            eVar.d(jSONObject, "TagNewLineAfter", Integer.valueOf(this.f399404s), false);
            eVar.d(jSONObject, "TagNewLineBeforeSub", Integer.valueOf(this.f399405t), false);
            eVar.d(jSONObject, "TagNewLineAfterSub", Integer.valueOf(this.f399406u), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
