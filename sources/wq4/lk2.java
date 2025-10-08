package wq4;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class lk2 extends com.tencent.mm.protobuf.f {
    public v00 A;
    public com.tencent.mm.protobuf.g B;
    public long C;

    /* renamed from: d */
    public int f404134d;

    /* renamed from: e */
    public int f404135e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f404136f;

    /* renamed from: g */
    public LinkedList f404137g = new LinkedList();

    /* renamed from: h */
    public String f404138h;

    /* renamed from: i */
    public int f404139i;

    /* renamed from: m */
    public int f404140m;

    /* renamed from: n */
    public int f404141n;

    /* renamed from: o */
    public boolean f404142o;

    /* renamed from: p */
    public String f404143p;

    /* renamed from: q */
    public String f404144q;

    /* renamed from: r */
    public int f404145r;

    /* renamed from: s */
    public int f404146s;

    /* renamed from: t */
    public String f404147t;

    /* renamed from: u */
    public String f404148u;

    /* renamed from: v */
    public com.tencent.mm.protobuf.g f404149v;

    /* renamed from: w */
    public com.tencent.mm.protobuf.g f404150w;

    /* renamed from: x */
    public String f404151x;

    /* renamed from: y */
    public int f404152y;

    /* renamed from: z */
    public int f404153z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lk2)) {
            return false;
        }
        lk2 lk2Var = (lk2) fVar;
        return oy0.f.a(Integer.valueOf(this.f404134d), Integer.valueOf(lk2Var.f404134d)) && oy0.f.a(Integer.valueOf(this.f404135e), Integer.valueOf(lk2Var.f404135e)) && oy0.f.a(this.f404136f, lk2Var.f404136f) && oy0.f.a(this.f404137g, lk2Var.f404137g) && oy0.f.a(this.f404138h, lk2Var.f404138h) && oy0.f.a(Integer.valueOf(this.f404139i), Integer.valueOf(lk2Var.f404139i)) && oy0.f.a(Integer.valueOf(this.f404140m), Integer.valueOf(lk2Var.f404140m)) && oy0.f.a(Integer.valueOf(this.f404141n), Integer.valueOf(lk2Var.f404141n)) && oy0.f.a(Boolean.valueOf(this.f404142o), Boolean.valueOf(lk2Var.f404142o)) && oy0.f.a(this.f404143p, lk2Var.f404143p) && oy0.f.a(this.f404144q, lk2Var.f404144q) && oy0.f.a(Integer.valueOf(this.f404145r), Integer.valueOf(lk2Var.f404145r)) && oy0.f.a(Integer.valueOf(this.f404146s), Integer.valueOf(lk2Var.f404146s)) && oy0.f.a(this.f404147t, lk2Var.f404147t) && oy0.f.a(this.f404148u, lk2Var.f404148u) && oy0.f.a(this.f404149v, lk2Var.f404149v) && oy0.f.a(this.f404150w, lk2Var.f404150w) && oy0.f.a(this.f404151x, lk2Var.f404151x) && oy0.f.a(Integer.valueOf(this.f404152y), Integer.valueOf(lk2Var.f404152y)) && oy0.f.a(Integer.valueOf(this.f404153z), Integer.valueOf(lk2Var.f404153z)) && oy0.f.a(this.A, lk2Var.A) && oy0.f.a(this.B, lk2Var.B) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(lk2Var.C));
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x0136  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.lk2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404134d);
            aVar.e(2, this.f404135e);
            com.tencent.mm.protobuf.g gVar = this.f404136f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 8, this.f404137g);
            String str = this.f404138h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f404139i);
            aVar.e(7, this.f404140m);
            aVar.e(8, this.f404141n);
            aVar.a(9, this.f404142o);
            String str2 = this.f404143p;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            String str3 = this.f404144q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            aVar.e(12, this.f404145r);
            aVar.e(13, this.f404146s);
            String str4 = this.f404147t;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            String str5 = this.f404148u;
            if (str5 != null) {
                aVar.j(15, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f404149v;
            if (gVar2 != null) {
                aVar.b(16, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f404150w;
            if (gVar3 != null) {
                aVar.b(18, gVar3);
            }
            String str6 = this.f404151x;
            if (str6 != null) {
                aVar.j(19, str6);
            }
            aVar.e(20, this.f404152y);
            aVar.e(21, this.f404153z);
            v00 v00Var = this.A;
            if (v00Var != null) {
                aVar.i(22, v00Var.computeSize());
                this.A.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar4 = this.B;
            if (gVar4 != null) {
                aVar.b(23, gVar4);
            }
            aVar.h(100, this.C);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404134d) + 0 + gl5.a.e(2, this.f404135e);
            com.tencent.mm.protobuf.g gVar5 = this.f404136f;
            if (gVar5 != null) {
                iE += gl5.a.b(3, gVar5);
            }
            int iG = iE + gl5.a.g(4, 8, this.f404137g);
            String str7 = this.f404138h;
            if (str7 != null) {
                iG += gl5.a.j(5, str7);
            }
            int iE2 = iG + gl5.a.e(6, this.f404139i) + gl5.a.e(7, this.f404140m) + gl5.a.e(8, this.f404141n) + gl5.a.a(9, this.f404142o);
            String str8 = this.f404143p;
            if (str8 != null) {
                iE2 += gl5.a.j(10, str8);
            }
            String str9 = this.f404144q;
            if (str9 != null) {
                iE2 += gl5.a.j(11, str9);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f404145r) + gl5.a.e(13, this.f404146s);
            String str10 = this.f404147t;
            if (str10 != null) {
                iE3 += gl5.a.j(14, str10);
            }
            String str11 = this.f404148u;
            if (str11 != null) {
                iE3 += gl5.a.j(15, str11);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f404149v;
            if (gVar6 != null) {
                iE3 += gl5.a.b(16, gVar6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f404150w;
            if (gVar7 != null) {
                iE3 += gl5.a.b(18, gVar7);
            }
            String str12 = this.f404151x;
            if (str12 != null) {
                iE3 += gl5.a.j(19, str12);
            }
            int iE4 = iE3 + gl5.a.e(20, this.f404152y) + gl5.a.e(21, this.f404153z);
            v00 v00Var2 = this.A;
            if (v00Var2 != null) {
                iE4 += gl5.a.i(22, v00Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar8 = this.B;
            if (gVar8 != null) {
                iE4 += gl5.a.b(23, gVar8);
            }
            return iE4 + gl5.a.h(100, this.C);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404137g.clear();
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
        lk2 lk2Var = (lk2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            lk2Var.C = aVar3.i(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                lk2Var.f404134d = aVar3.g(iIntValue);
                return 0;
            case 2:
                lk2Var.f404135e = aVar3.g(iIntValue);
                return 0;
            case 3:
                lk2Var.f404136f = aVar3.d(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kr2 kr2Var = new kr2();
                    if (bArr2 != null && bArr2.length > 0) {
                        kr2Var.parseFrom(bArr2);
                    }
                    lk2Var.f404137g.add(kr2Var);
                }
                return 0;
            case 5:
                lk2Var.f404138h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lk2Var.f404139i = aVar3.g(iIntValue);
                return 0;
            case 7:
                lk2Var.f404140m = aVar3.g(iIntValue);
                return 0;
            case 8:
                lk2Var.f404141n = aVar3.g(iIntValue);
                return 0;
            case 9:
                lk2Var.f404142o = aVar3.c(iIntValue);
                return 0;
            case 10:
                lk2Var.f404143p = aVar3.k(iIntValue);
                return 0;
            case 11:
                lk2Var.f404144q = aVar3.k(iIntValue);
                return 0;
            case 12:
                lk2Var.f404145r = aVar3.g(iIntValue);
                return 0;
            case 13:
                lk2Var.f404146s = aVar3.g(iIntValue);
                return 0;
            case 14:
                lk2Var.f404147t = aVar3.k(iIntValue);
                return 0;
            case 15:
                lk2Var.f404148u = aVar3.k(iIntValue);
                return 0;
            case 16:
                lk2Var.f404149v = aVar3.d(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 18:
                        lk2Var.f404150w = aVar3.d(iIntValue);
                        return 0;
                    case 19:
                        lk2Var.f404151x = aVar3.k(iIntValue);
                        return 0;
                    case 20:
                        lk2Var.f404152y = aVar3.g(iIntValue);
                        return 0;
                    case 21:
                        lk2Var.f404153z = aVar3.g(iIntValue);
                        return 0;
                    case 22:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                            v00 v00Var3 = new v00();
                            if (bArr3 != null && bArr3.length > 0) {
                                v00Var3.parseFrom(bArr3);
                            }
                            lk2Var.A = v00Var3;
                        }
                        return 0;
                    case 23:
                        lk2Var.B = aVar3.d(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f404134d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, DownloadInfo.PRIORITY, numValueOf, true);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f404135e), true);
            eVar.d(jSONObject, "extInfo", this.f404136f, true);
            eVar.d(jSONObject, "show_infos", this.f404137g, true);
            eVar.d(jSONObject, "tips_id", this.f404138h, true);
            eVar.d(jSONObject, "expire_time", Integer.valueOf(this.f404139i), true);
            eVar.d(jSONObject, "start_time", Integer.valueOf(this.f404140m), true);
            eVar.d(jSONObject, "ignore_display_tab_type", Integer.valueOf(this.f404141n), true);
            eVar.d(jSONObject, "ignore_valid", Boolean.valueOf(this.f404142o), true);
            eVar.d(jSONObject, "internal_feedback_url", this.f404143p, true);
            eVar.d(jSONObject, "self_finder_username", this.f404144q, true);
            eVar.d(jSONObject, "finder_sub_recall_type", Integer.valueOf(this.f404145r), true);
            eVar.d(jSONObject, "live_sub_recall_type", Integer.valueOf(this.f404146s), true);
            eVar.d(jSONObject, "report_ext_info", this.f404147t, true);
            eVar.d(jSONObject, oa.b.GROUP_ID, this.f404148u, true);
            eVar.d(jSONObject, "report_ctrl_info", this.f404149v, true);
            eVar.d(jSONObject, "session_bypass_info", this.f404150w, true);
            eVar.d(jSONObject, "tips_uuid", this.f404151x, true);
            eVar.d(jSONObject, "save_Strategy", Integer.valueOf(this.f404152y), true);
            eVar.d(jSONObject, "business_type", Integer.valueOf(this.f404153z), true);
            eVar.d(jSONObject, "clear_prev_reddot_feed_strategy", this.A, true);
            eVar.d(jSONObject, "reddot_expose_buff", this.B, true);
            eVar.d(jSONObject, "feedId", Long.valueOf(this.C), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
