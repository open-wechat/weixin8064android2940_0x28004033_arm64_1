package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ja6 extends com.tencent.mm.protobuf.f {
    public boolean A;

    /* renamed from: d */
    public String f402219d;

    /* renamed from: e */
    public String f402220e;

    /* renamed from: f */
    public String f402221f;

    /* renamed from: g */
    public String f402222g;

    /* renamed from: h */
    public long f402223h;

    /* renamed from: i */
    public int f402224i;

    /* renamed from: m */
    public String f402225m;

    /* renamed from: n */
    public String f402226n;

    /* renamed from: o */
    public ma6 f402227o;

    /* renamed from: p */
    public gt5 f402228p;

    /* renamed from: r */
    public String f402230r;

    /* renamed from: s */
    public int f402231s;

    /* renamed from: t */
    public boolean f402232t;

    /* renamed from: v */
    public int f402234v;

    /* renamed from: w */
    public int f402235w;

    /* renamed from: x */
    public boolean f402236x;

    /* renamed from: y */
    public String f402237y;

    /* renamed from: z */
    public int f402238z;

    /* renamed from: q */
    public LinkedList f402229q = new LinkedList();

    /* renamed from: u */
    public final LinkedList f402233u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ja6)) {
            return false;
        }
        ja6 ja6Var = (ja6) fVar;
        return oy0.f.a(this.f402219d, ja6Var.f402219d) && oy0.f.a(this.f402220e, ja6Var.f402220e) && oy0.f.a(this.f402221f, ja6Var.f402221f) && oy0.f.a(this.f402222g, ja6Var.f402222g) && oy0.f.a(Long.valueOf(this.f402223h), Long.valueOf(ja6Var.f402223h)) && oy0.f.a(Integer.valueOf(this.f402224i), Integer.valueOf(ja6Var.f402224i)) && oy0.f.a(this.f402225m, ja6Var.f402225m) && oy0.f.a(this.f402226n, ja6Var.f402226n) && oy0.f.a(this.f402227o, ja6Var.f402227o) && oy0.f.a(this.f402228p, ja6Var.f402228p) && oy0.f.a(this.f402229q, ja6Var.f402229q) && oy0.f.a(this.f402230r, ja6Var.f402230r) && oy0.f.a(Integer.valueOf(this.f402231s), Integer.valueOf(ja6Var.f402231s)) && oy0.f.a(Boolean.valueOf(this.f402232t), Boolean.valueOf(ja6Var.f402232t)) && oy0.f.a(this.f402233u, ja6Var.f402233u) && oy0.f.a(Integer.valueOf(this.f402234v), Integer.valueOf(ja6Var.f402234v)) && oy0.f.a(Integer.valueOf(this.f402235w), Integer.valueOf(ja6Var.f402235w)) && oy0.f.a(Boolean.valueOf(this.f402236x), Boolean.valueOf(ja6Var.f402236x)) && oy0.f.a(this.f402237y, ja6Var.f402237y) && oy0.f.a(Integer.valueOf(this.f402238z), Integer.valueOf(ja6Var.f402238z)) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(ja6Var.A));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402233u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402219d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402220e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402221f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f402222g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.h(5, this.f402223h);
            aVar.e(6, this.f402224i);
            String str5 = this.f402225m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f402226n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            ma6 ma6Var = this.f402227o;
            if (ma6Var != null) {
                aVar.i(9, ma6Var.computeSize());
                this.f402227o.writeFields(aVar);
            }
            gt5 gt5Var = this.f402228p;
            if (gt5Var != null) {
                aVar.i(10, gt5Var.computeSize());
                this.f402228p.writeFields(aVar);
            }
            aVar.g(11, 8, this.f402229q);
            String str7 = this.f402230r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            aVar.e(13, this.f402231s);
            aVar.a(14, this.f402232t);
            aVar.g(15, 8, linkedList);
            aVar.e(16, this.f402234v);
            aVar.e(17, this.f402235w);
            aVar.a(18, this.f402236x);
            String str8 = this.f402237y;
            if (str8 != null) {
                aVar.j(19, str8);
            }
            aVar.e(20, this.f402238z);
            aVar.a(21, this.A);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f402219d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f402220e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f402221f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f402222g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            int iH = iJ + gl5.a.h(5, this.f402223h) + gl5.a.e(6, this.f402224i);
            String str13 = this.f402225m;
            if (str13 != null) {
                iH += gl5.a.j(7, str13);
            }
            String str14 = this.f402226n;
            if (str14 != null) {
                iH += gl5.a.j(8, str14);
            }
            ma6 ma6Var2 = this.f402227o;
            if (ma6Var2 != null) {
                iH += gl5.a.i(9, ma6Var2.computeSize());
            }
            gt5 gt5Var2 = this.f402228p;
            if (gt5Var2 != null) {
                iH += gl5.a.i(10, gt5Var2.computeSize());
            }
            int iG = iH + gl5.a.g(11, 8, this.f402229q);
            String str15 = this.f402230r;
            if (str15 != null) {
                iG += gl5.a.j(12, str15);
            }
            int iE = iG + gl5.a.e(13, this.f402231s) + gl5.a.a(14, this.f402232t) + gl5.a.g(15, 8, linkedList) + gl5.a.e(16, this.f402234v) + gl5.a.e(17, this.f402235w) + gl5.a.a(18, this.f402236x);
            String str16 = this.f402237y;
            if (str16 != null) {
                iE += gl5.a.j(19, str16);
            }
            return iE + gl5.a.e(20, this.f402238z) + gl5.a.a(21, this.A);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402229q.clear();
            linkedList.clear();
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
        ja6 ja6Var = (ja6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ja6Var.f402219d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ja6Var.f402220e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ja6Var.f402221f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ja6Var.f402222g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ja6Var.f402223h = aVar3.i(iIntValue);
                return 0;
            case 6:
                ja6Var.f402224i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ja6Var.f402225m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ja6Var.f402226n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ma6 ma6Var3 = new ma6();
                    if (bArr2 != null && bArr2.length > 0) {
                        ma6Var3.parseFrom(bArr2);
                    }
                    ja6Var.f402227o = ma6Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    gt5 gt5Var3 = new gt5();
                    if (bArr3 != null && bArr3.length > 0) {
                        gt5Var3.parseFrom(bArr3);
                    }
                    ja6Var.f402228p = gt5Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    t20 t20Var = new t20();
                    if (bArr4 != null && bArr4.length > 0) {
                        t20Var.parseFrom(bArr4);
                    }
                    ja6Var.f402229q.add(t20Var);
                }
                return 0;
            case 12:
                ja6Var.f402230r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ja6Var.f402231s = aVar3.g(iIntValue);
                return 0;
            case 14:
                ja6Var.f402232t = aVar3.c(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    ma6 ma6Var4 = new ma6();
                    if (bArr5 != null && bArr5.length > 0) {
                        ma6Var4.parseFrom(bArr5);
                    }
                    ja6Var.f402233u.add(ma6Var4);
                }
                return 0;
            case 16:
                ja6Var.f402234v = aVar3.g(iIntValue);
                return 0;
            case 17:
                ja6Var.f402235w = aVar3.g(iIntValue);
                return 0;
            case 18:
                ja6Var.f402236x = aVar3.c(iIntValue);
                return 0;
            case 19:
                ja6Var.f402237y = aVar3.k(iIntValue);
                return 0;
            case 20:
                ja6Var.f402238z = aVar3.g(iIntValue);
                return 0;
            case 21:
                ja6Var.A = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f402219d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "relevantVid", str, false);
            eVar.d(jSONObject, "relevantExpand", this.f402220e, false);
            eVar.d(jSONObject, "relevantPreSearchId", this.f402221f, false);
            eVar.d(jSONObject, "relevantSharedOpenID", this.f402222g, false);
            eVar.d(jSONObject, "recCategory", Long.valueOf(this.f402223h), false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f402224i), false);
            eVar.d(jSONObject, "searchId", this.f402225m, false);
            eVar.d(jSONObject, "keyword", this.f402226n, false);
            eVar.d(jSONObject, "firstVideoInfo", this.f402227o, false);
            eVar.d(jSONObject, "clickTag", this.f402228p, false);
            eVar.d(jSONObject, "extReqParams", this.f402229q, false);
            eVar.d(jSONObject, "contextId", this.f402230r, false);
            eVar.d(jSONObject, "offset", Integer.valueOf(this.f402231s), false);
            eVar.d(jSONObject, "enbaleMobileNet", Boolean.valueOf(this.f402232t), false);
            eVar.d(jSONObject, "videoList", this.f402233u, false);
            eVar.d(jSONObject, "currentPlayPosition", Integer.valueOf(this.f402234v), false);
            eVar.d(jSONObject, "currentPlaySecond", Integer.valueOf(this.f402235w), false);
            eVar.d(jSONObject, "isMute", Boolean.valueOf(this.f402236x), false);
            eVar.d(jSONObject, "preNetType", this.f402237y, false);
            eVar.d(jSONObject, "hasCheckMobile", Integer.valueOf(this.f402238z), false);
            eVar.d(jSONObject, "isSinglePage", Boolean.valueOf(this.A), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
