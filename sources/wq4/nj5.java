package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class nj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f405697d;

    /* renamed from: e */
    public String f405698e;

    /* renamed from: f */
    public String f405699f;

    /* renamed from: g */
    public String f405700g;

    /* renamed from: h */
    public int f405701h;

    /* renamed from: i */
    public String f405702i;

    /* renamed from: m */
    public String f405703m;

    /* renamed from: n */
    public String f405704n;

    /* renamed from: o */
    public int f405705o;

    /* renamed from: p */
    public int f405706p;

    /* renamed from: q */
    public int f405707q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nj5)) {
            return false;
        }
        nj5 nj5Var = (nj5) fVar;
        return oy0.f.a(this.f405697d, nj5Var.f405697d) && oy0.f.a(this.f405698e, nj5Var.f405698e) && oy0.f.a(this.f405699f, nj5Var.f405699f) && oy0.f.a(this.f405700g, nj5Var.f405700g) && oy0.f.a(Integer.valueOf(this.f405701h), Integer.valueOf(nj5Var.f405701h)) && oy0.f.a(this.f405702i, nj5Var.f405702i) && oy0.f.a(this.f405703m, nj5Var.f405703m) && oy0.f.a(this.f405704n, nj5Var.f405704n) && oy0.f.a(Integer.valueOf(this.f405705o), Integer.valueOf(nj5Var.f405705o)) && oy0.f.a(Integer.valueOf(this.f405706p), Integer.valueOf(nj5Var.f405706p)) && oy0.f.a(Integer.valueOf(this.f405707q), Integer.valueOf(nj5Var.f405707q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405697d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405698e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405699f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405700g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f405701h);
            String str5 = this.f405702i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f405703m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f405704n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f405705o);
            aVar.e(10, this.f405706p);
            aVar.e(11, this.f405707q);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f405697d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f405698e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f405699f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f405700g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            int iE = iJ + gl5.a.e(5, this.f405701h);
            String str12 = this.f405702i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f405703m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f405704n;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            return iE + gl5.a.e(9, this.f405705o) + gl5.a.e(10, this.f405706p) + gl5.a.e(11, this.f405707q);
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
        nj5 nj5Var = (nj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nj5Var.f405697d = aVar3.k(iIntValue);
                return 0;
            case 2:
                nj5Var.f405698e = aVar3.k(iIntValue);
                return 0;
            case 3:
                nj5Var.f405699f = aVar3.k(iIntValue);
                return 0;
            case 4:
                nj5Var.f405700g = aVar3.k(iIntValue);
                return 0;
            case 5:
                nj5Var.f405701h = aVar3.g(iIntValue);
                return 0;
            case 6:
                nj5Var.f405702i = aVar3.k(iIntValue);
                return 0;
            case 7:
                nj5Var.f405703m = aVar3.k(iIntValue);
                return 0;
            case 8:
                nj5Var.f405704n = aVar3.k(iIntValue);
                return 0;
            case 9:
                nj5Var.f405705o = aVar3.g(iIntValue);
                return 0;
            case 10:
                nj5Var.f405706p = aVar3.g(iIntValue);
                return 0;
            case 11:
                nj5Var.f405707q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405697d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Title", str, false);
            eVar.d(jSONObject, "Desc", this.f405698e, false);
            eVar.d(jSONObject, "ThumbUrl", this.f405699f, false);
            eVar.d(jSONObject, "Link", this.f405700g, false);
            eVar.d(jSONObject, "ItemShowType", Integer.valueOf(this.f405701h), false);
            eVar.d(jSONObject, "SourceUsername", this.f405702i, false);
            eVar.d(jSONObject, "SourceDisplayName", this.f405703m, false);
            eVar.d(jSONObject, "Vid", this.f405704n, false);
            eVar.d(jSONObject, "Duraion", Integer.valueOf(this.f405705o), false);
            eVar.d(jSONObject, "Width", Integer.valueOf(this.f405706p), false);
            eVar.d(jSONObject, "Height", Integer.valueOf(this.f405707q), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
