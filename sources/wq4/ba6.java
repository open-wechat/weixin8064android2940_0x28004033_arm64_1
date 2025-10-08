package wq4;

import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ba6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395397d;

    /* renamed from: e, reason: collision with root package name */
    public String f395398e;

    /* renamed from: f, reason: collision with root package name */
    public int f395399f;

    /* renamed from: g, reason: collision with root package name */
    public String f395400g;

    /* renamed from: h, reason: collision with root package name */
    public String f395401h;

    /* renamed from: i, reason: collision with root package name */
    public int f395402i;

    /* renamed from: m, reason: collision with root package name */
    public String f395403m;

    /* renamed from: n, reason: collision with root package name */
    public int f395404n;

    /* renamed from: o, reason: collision with root package name */
    public String f395405o;

    /* renamed from: p, reason: collision with root package name */
    public String f395406p;

    /* renamed from: q, reason: collision with root package name */
    public int f395407q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ba6)) {
            return false;
        }
        ba6 ba6Var = (ba6) fVar;
        return oy0.f.a(this.f395397d, ba6Var.f395397d) && oy0.f.a(this.f395398e, ba6Var.f395398e) && oy0.f.a(Integer.valueOf(this.f395399f), Integer.valueOf(ba6Var.f395399f)) && oy0.f.a(this.f395400g, ba6Var.f395400g) && oy0.f.a(this.f395401h, ba6Var.f395401h) && oy0.f.a(Integer.valueOf(this.f395402i), Integer.valueOf(ba6Var.f395402i)) && oy0.f.a(this.f395403m, ba6Var.f395403m) && oy0.f.a(Integer.valueOf(this.f395404n), Integer.valueOf(ba6Var.f395404n)) && oy0.f.a(this.f395405o, ba6Var.f395405o) && oy0.f.a(this.f395406p, ba6Var.f395406p) && oy0.f.a(Integer.valueOf(this.f395407q), Integer.valueOf(ba6Var.f395407q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395397d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395398e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f395399f);
            String str3 = this.f395400g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f395401h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f395402i);
            String str5 = this.f395403m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f395404n);
            String str6 = this.f395405o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f395406p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f395407q);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f395397d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f395398e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f395399f);
            String str10 = this.f395400g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f395401h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            int iE2 = iE + gl5.a.e(6, this.f395402i);
            String str12 = this.f395403m;
            if (str12 != null) {
                iE2 += gl5.a.j(7, str12);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f395404n);
            String str13 = this.f395405o;
            if (str13 != null) {
                iE3 += gl5.a.j(9, str13);
            }
            String str14 = this.f395406p;
            if (str14 != null) {
                iE3 += gl5.a.j(10, str14);
            }
            return iE3 + gl5.a.e(11, this.f395407q);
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
        ba6 ba6Var = (ba6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ba6Var.f395397d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ba6Var.f395398e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ba6Var.f395399f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ba6Var.f395400g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ba6Var.f395401h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ba6Var.f395402i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ba6Var.f395403m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ba6Var.f395404n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ba6Var.f395405o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ba6Var.f395406p = aVar3.k(iIntValue);
                return 0;
            case 11:
                ba6Var.f395407q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f395397d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "DocId", str, false);
            eVar.d(jSONObject, "CommentId", this.f395398e, false);
            eVar.d(jSONObject, "OpType", Integer.valueOf(this.f395399f), false);
            eVar.d(jSONObject, "RequestId", this.f395400g, false);
            eVar.d(jSONObject, "Content", this.f395401h, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f395402i), false);
            eVar.d(jSONObject, "SearchId", this.f395403m, false);
            eVar.d(jSONObject, "SubScene", Integer.valueOf(this.f395404n), false);
            eVar.d(jSONObject, "Vid", this.f395405o, false);
            eVar.d(jSONObject, "ByPass", this.f395406p, false);
            eVar.d(jSONObject, "Source", Integer.valueOf(this.f395407q), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
