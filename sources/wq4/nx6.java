package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class nx6 extends com.tencent.mm.protobuf.f {
    public int A;
    public boolean B;
    public int C;
    public int D;
    public String E;

    /* renamed from: d, reason: collision with root package name */
    public int f406109d;

    /* renamed from: e, reason: collision with root package name */
    public int f406110e;

    /* renamed from: f, reason: collision with root package name */
    public int f406111f;

    /* renamed from: g, reason: collision with root package name */
    public String f406112g;

    /* renamed from: h, reason: collision with root package name */
    public sv3 f406113h;

    /* renamed from: i, reason: collision with root package name */
    public int f406114i;

    /* renamed from: m, reason: collision with root package name */
    public String f406115m;

    /* renamed from: n, reason: collision with root package name */
    public int f406116n;

    /* renamed from: q, reason: collision with root package name */
    public String f406119q;

    /* renamed from: r, reason: collision with root package name */
    public String f406120r;

    /* renamed from: s, reason: collision with root package name */
    public int f406121s;

    /* renamed from: t, reason: collision with root package name */
    public String f406122t;

    /* renamed from: u, reason: collision with root package name */
    public String f406123u;

    /* renamed from: w, reason: collision with root package name */
    public int f406125w;

    /* renamed from: x, reason: collision with root package name */
    public int f406126x;

    /* renamed from: y, reason: collision with root package name */
    public int f406127y;

    /* renamed from: z, reason: collision with root package name */
    public pu2 f406128z;

    /* renamed from: o, reason: collision with root package name */
    public int f406117o = 2;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f406118p = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public LinkedList f406124v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nx6)) {
            return false;
        }
        nx6 nx6Var = (nx6) fVar;
        return oy0.f.a(Integer.valueOf(this.f406109d), Integer.valueOf(nx6Var.f406109d)) && oy0.f.a(Integer.valueOf(this.f406110e), Integer.valueOf(nx6Var.f406110e)) && oy0.f.a(Integer.valueOf(this.f406111f), Integer.valueOf(nx6Var.f406111f)) && oy0.f.a(this.f406112g, nx6Var.f406112g) && oy0.f.a(this.f406113h, nx6Var.f406113h) && oy0.f.a(Integer.valueOf(this.f406114i), Integer.valueOf(nx6Var.f406114i)) && oy0.f.a(this.f406115m, nx6Var.f406115m) && oy0.f.a(Integer.valueOf(this.f406116n), Integer.valueOf(nx6Var.f406116n)) && oy0.f.a(Integer.valueOf(this.f406117o), Integer.valueOf(nx6Var.f406117o)) && oy0.f.a(this.f406118p, nx6Var.f406118p) && oy0.f.a(this.f406119q, nx6Var.f406119q) && oy0.f.a(this.f406120r, nx6Var.f406120r) && oy0.f.a(Integer.valueOf(this.f406121s), Integer.valueOf(nx6Var.f406121s)) && oy0.f.a(this.f406122t, nx6Var.f406122t) && oy0.f.a(this.f406123u, nx6Var.f406123u) && oy0.f.a(this.f406124v, nx6Var.f406124v) && oy0.f.a(Integer.valueOf(this.f406125w), Integer.valueOf(nx6Var.f406125w)) && oy0.f.a(Integer.valueOf(this.f406126x), Integer.valueOf(nx6Var.f406126x)) && oy0.f.a(Integer.valueOf(this.f406127y), Integer.valueOf(nx6Var.f406127y)) && oy0.f.a(this.f406128z, nx6Var.f406128z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(nx6Var.A)) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(nx6Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(nx6Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(nx6Var.D)) && oy0.f.a(this.E, nx6Var.E);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406118p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406109d);
            aVar.e(2, this.f406110e);
            aVar.e(3, this.f406111f);
            String str = this.f406112g;
            if (str != null) {
                aVar.j(4, str);
            }
            sv3 sv3Var = this.f406113h;
            if (sv3Var != null) {
                aVar.i(5, sv3Var.computeSize());
                this.f406113h.writeFields(aVar);
            }
            aVar.e(6, this.f406114i);
            String str2 = this.f406115m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f406116n);
            aVar.e(9, this.f406117o);
            aVar.g(10, 8, linkedList);
            String str3 = this.f406119q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f406120r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f406121s);
            String str5 = this.f406122t;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            String str6 = this.f406123u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            aVar.g(16, 1, this.f406124v);
            aVar.e(17, this.f406125w);
            aVar.e(18, this.f406126x);
            aVar.e(19, this.f406127y);
            pu2 pu2Var = this.f406128z;
            if (pu2Var != null) {
                aVar.i(20, pu2Var.computeSize());
                this.f406128z.writeFields(aVar);
            }
            aVar.e(21, this.A);
            aVar.a(22, this.B);
            aVar.e(23, this.C);
            aVar.e(24, this.D);
            String str7 = this.E;
            if (str7 != null) {
                aVar.j(25, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406109d) + 0 + gl5.a.e(2, this.f406110e) + gl5.a.e(3, this.f406111f);
            String str8 = this.f406112g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            sv3 sv3Var2 = this.f406113h;
            if (sv3Var2 != null) {
                iE += gl5.a.i(5, sv3Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f406114i);
            String str9 = this.f406115m;
            if (str9 != null) {
                iE2 += gl5.a.j(7, str9);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f406116n) + gl5.a.e(9, this.f406117o) + gl5.a.g(10, 8, linkedList);
            String str10 = this.f406119q;
            if (str10 != null) {
                iE3 += gl5.a.j(11, str10);
            }
            String str11 = this.f406120r;
            if (str11 != null) {
                iE3 += gl5.a.j(12, str11);
            }
            int iE4 = iE3 + gl5.a.e(13, this.f406121s);
            String str12 = this.f406122t;
            if (str12 != null) {
                iE4 += gl5.a.j(14, str12);
            }
            String str13 = this.f406123u;
            if (str13 != null) {
                iE4 += gl5.a.j(15, str13);
            }
            int iG = iE4 + gl5.a.g(16, 1, this.f406124v) + gl5.a.e(17, this.f406125w) + gl5.a.e(18, this.f406126x) + gl5.a.e(19, this.f406127y);
            pu2 pu2Var2 = this.f406128z;
            if (pu2Var2 != null) {
                iG += gl5.a.i(20, pu2Var2.computeSize());
            }
            int iE5 = iG + gl5.a.e(21, this.A) + gl5.a.a(22, this.B) + gl5.a.e(23, this.C) + gl5.a.e(24, this.D);
            String str14 = this.E;
            return str14 != null ? iE5 + gl5.a.j(25, str14) : iE5;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f406124v.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        nx6 nx6Var = (nx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nx6Var.f406109d = aVar3.g(iIntValue);
                return 0;
            case 2:
                nx6Var.f406110e = aVar3.g(iIntValue);
                return 0;
            case 3:
                nx6Var.f406111f = aVar3.g(iIntValue);
                return 0;
            case 4:
                nx6Var.f406112g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sv3 sv3Var3 = new sv3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv3Var3.parseFrom(bArr2);
                    }
                    nx6Var.f406113h = sv3Var3;
                }
                return 0;
            case 6:
                nx6Var.f406114i = aVar3.g(iIntValue);
                return 0;
            case 7:
                nx6Var.f406115m = aVar3.k(iIntValue);
                return 0;
            case 8:
                nx6Var.f406116n = aVar3.g(iIntValue);
                return 0;
            case 9:
                nx6Var.f406117o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    t20 t20Var = new t20();
                    if (bArr3 != null && bArr3.length > 0) {
                        t20Var.parseFrom(bArr3);
                    }
                    nx6Var.f406118p.add(t20Var);
                }
                return 0;
            case 11:
                nx6Var.f406119q = aVar3.k(iIntValue);
                return 0;
            case 12:
                nx6Var.f406120r = aVar3.k(iIntValue);
                return 0;
            case 13:
                nx6Var.f406121s = aVar3.g(iIntValue);
                return 0;
            case 14:
                nx6Var.f406122t = aVar3.k(iIntValue);
                return 0;
            case 15:
                nx6Var.f406123u = aVar3.k(iIntValue);
                return 0;
            case 16:
                nx6Var.f406124v.add(aVar3.k(iIntValue));
                return 0;
            case 17:
                nx6Var.f406125w = aVar3.g(iIntValue);
                return 0;
            case 18:
                nx6Var.f406126x = aVar3.g(iIntValue);
                return 0;
            case 19:
                nx6Var.f406127y = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    pu2 pu2Var3 = new pu2();
                    if (bArr4 != null && bArr4.length > 0) {
                        pu2Var3.parseFrom(bArr4);
                    }
                    nx6Var.f406128z = pu2Var3;
                }
                return 0;
            case 21:
                nx6Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                nx6Var.B = aVar3.c(iIntValue);
                return 0;
            case 23:
                nx6Var.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                nx6Var.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                nx6Var.E = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f406109d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Offset", numValueOf, false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f406110e), false);
            eVar.d(jSONObject, "IsHomePage", Integer.valueOf(this.f406111f), false);
            eVar.d(jSONObject, "Keyword", this.f406112g, false);
            eVar.d(jSONObject, "Location", this.f406113h, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f406114i), false);
            eVar.d(jSONObject, "SearchID", this.f406115m, false);
            eVar.d(jSONObject, "SceneActionType", Integer.valueOf(this.f406116n), false);
            eVar.d(jSONObject, "DisplayPattern", Integer.valueOf(this.f406117o), false);
            eVar.d(jSONObject, "ExtReqParams", this.f406118p, false);
            eVar.d(jSONObject, "SessionID", this.f406119q, false);
            eVar.d(jSONObject, "Source", this.f406120r, false);
            eVar.d(jSONObject, "ChannelId", Integer.valueOf(this.f406121s), false);
            eVar.d(jSONObject, "NavigationId", this.f406122t, false);
            eVar.d(jSONObject, "RedPointMsgId", this.f406123u, false);
            eVar.d(jSONObject, "CheckDocidList", this.f406124v, false);
            eVar.d(jSONObject, "Pos", Integer.valueOf(this.f406125w), false);
            eVar.d(jSONObject, "Type", Integer.valueOf(this.f406126x), false);
            eVar.d(jSONObject, "FromPreTabChannelId", Integer.valueOf(this.f406127y), false);
            eVar.d(jSONObject, "FloatingWindow", this.f406128z, false);
            eVar.d(jSONObject, "Count", Integer.valueOf(this.A), false);
            eVar.d(jSONObject, "IsFromClient", Boolean.valueOf(this.B), false);
            eVar.d(jSONObject, "CareMode", Integer.valueOf(this.C), false);
            eVar.d(jSONObject, "YoungMode", Integer.valueOf(this.D), false);
            eVar.d(jSONObject, "AdIdInfo", this.E, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
