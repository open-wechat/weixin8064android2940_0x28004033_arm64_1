package wq4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class kr2 extends com.tencent.mm.protobuf.f {
    public int A;
    public l70 B;
    public String C;
    public hh2 E;
    public to3 F;
    public int G;
    public String H;
    public boolean I;

    /* renamed from: d */
    public int f403372d;

    /* renamed from: e */
    public int f403373e;

    /* renamed from: f */
    public String f403374f;

    /* renamed from: g */
    public String f403375g;

    /* renamed from: h */
    public int f403376h;

    /* renamed from: i */
    public String f403377i;

    /* renamed from: m */
    public String f403378m;

    /* renamed from: n */
    public int f403379n;

    /* renamed from: o */
    public com.tencent.mm.protobuf.g f403380o;

    /* renamed from: q */
    public q10 f403382q;

    /* renamed from: r */
    public int f403383r;

    /* renamed from: s */
    public int f403384s;

    /* renamed from: t */
    public int f403385t;

    /* renamed from: u */
    public int f403386u;

    /* renamed from: v */
    public int f403387v;

    /* renamed from: w */
    public qo3 f403388w;

    /* renamed from: x */
    public qa f403389x;

    /* renamed from: y */
    public int f403390y;

    /* renamed from: z */
    public String f403391z;

    /* renamed from: p */
    public final LinkedList f403381p = new LinkedList();
    public final LinkedList D = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kr2)) {
            return false;
        }
        kr2 kr2Var = (kr2) fVar;
        return oy0.f.a(Integer.valueOf(this.f403372d), Integer.valueOf(kr2Var.f403372d)) && oy0.f.a(Integer.valueOf(this.f403373e), Integer.valueOf(kr2Var.f403373e)) && oy0.f.a(this.f403374f, kr2Var.f403374f) && oy0.f.a(this.f403375g, kr2Var.f403375g) && oy0.f.a(Integer.valueOf(this.f403376h), Integer.valueOf(kr2Var.f403376h)) && oy0.f.a(this.f403377i, kr2Var.f403377i) && oy0.f.a(this.f403378m, kr2Var.f403378m) && oy0.f.a(Integer.valueOf(this.f403379n), Integer.valueOf(kr2Var.f403379n)) && oy0.f.a(this.f403380o, kr2Var.f403380o) && oy0.f.a(this.f403381p, kr2Var.f403381p) && oy0.f.a(this.f403382q, kr2Var.f403382q) && oy0.f.a(Integer.valueOf(this.f403383r), Integer.valueOf(kr2Var.f403383r)) && oy0.f.a(Integer.valueOf(this.f403384s), Integer.valueOf(kr2Var.f403384s)) && oy0.f.a(Integer.valueOf(this.f403385t), Integer.valueOf(kr2Var.f403385t)) && oy0.f.a(Integer.valueOf(this.f403386u), Integer.valueOf(kr2Var.f403386u)) && oy0.f.a(Integer.valueOf(this.f403387v), Integer.valueOf(kr2Var.f403387v)) && oy0.f.a(this.f403388w, kr2Var.f403388w) && oy0.f.a(this.f403389x, kr2Var.f403389x) && oy0.f.a(Integer.valueOf(this.f403390y), Integer.valueOf(kr2Var.f403390y)) && oy0.f.a(this.f403391z, kr2Var.f403391z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(kr2Var.A)) && oy0.f.a(this.B, kr2Var.B) && oy0.f.a(this.C, kr2Var.C) && oy0.f.a(this.D, kr2Var.D) && oy0.f.a(this.E, kr2Var.E) && oy0.f.a(this.F, kr2Var.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(kr2Var.G)) && oy0.f.a(this.H, kr2Var.H) && oy0.f.a(Boolean.valueOf(this.I), Boolean.valueOf(kr2Var.I));
    }

    /* JADX WARN: Removed duplicated region for block: B:344:0x0171  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.kr2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.D;
        LinkedList linkedList2 = this.f403381p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403372d);
            aVar.e(2, this.f403373e);
            String str = this.f403374f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f403375g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f403376h);
            String str3 = this.f403377i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f403378m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f403379n);
            com.tencent.mm.protobuf.g gVar = this.f403380o;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            aVar.g(10, 1, linkedList2);
            q10 q10Var = this.f403382q;
            if (q10Var != null) {
                aVar.i(11, q10Var.computeSize());
                this.f403382q.writeFields(aVar);
            }
            aVar.e(12, this.f403383r);
            aVar.e(13, this.f403384s);
            aVar.e(14, this.f403385t);
            aVar.e(15, this.f403386u);
            aVar.e(16, this.f403387v);
            qo3 qo3Var = this.f403388w;
            if (qo3Var != null) {
                aVar.i(17, qo3Var.computeSize());
                this.f403388w.writeFields(aVar);
            }
            qa qaVar = this.f403389x;
            if (qaVar != null) {
                aVar.i(18, qaVar.computeSize());
                this.f403389x.writeFields(aVar);
            }
            aVar.e(19, this.f403390y);
            String str5 = this.f403391z;
            if (str5 != null) {
                aVar.j(20, str5);
            }
            aVar.e(21, this.A);
            l70 l70Var = this.B;
            if (l70Var != null) {
                aVar.i(22, l70Var.computeSize());
                this.B.writeFields(aVar);
            }
            String str6 = this.C;
            if (str6 != null) {
                aVar.j(23, str6);
            }
            aVar.g(24, 8, linkedList);
            hh2 hh2Var = this.E;
            if (hh2Var != null) {
                aVar.i(25, hh2Var.computeSize());
                this.E.writeFields(aVar);
            }
            to3 to3Var = this.F;
            if (to3Var != null) {
                aVar.i(26, to3Var.computeSize());
                this.F.writeFields(aVar);
            }
            aVar.e(27, this.G);
            String str7 = this.H;
            if (str7 != null) {
                aVar.j(28, str7);
            }
            aVar.a(29, this.I);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403372d) + 0 + gl5.a.e(2, this.f403373e);
            String str8 = this.f403374f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f403375g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            int iE2 = iE + gl5.a.e(5, this.f403376h);
            String str10 = this.f403377i;
            if (str10 != null) {
                iE2 += gl5.a.j(6, str10);
            }
            String str11 = this.f403378m;
            if (str11 != null) {
                iE2 += gl5.a.j(7, str11);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f403379n);
            com.tencent.mm.protobuf.g gVar2 = this.f403380o;
            if (gVar2 != null) {
                iE3 += gl5.a.b(9, gVar2);
            }
            int iG = iE3 + gl5.a.g(10, 1, linkedList2);
            q10 q10Var2 = this.f403382q;
            if (q10Var2 != null) {
                iG += gl5.a.i(11, q10Var2.computeSize());
            }
            int iE4 = iG + gl5.a.e(12, this.f403383r) + gl5.a.e(13, this.f403384s) + gl5.a.e(14, this.f403385t) + gl5.a.e(15, this.f403386u) + gl5.a.e(16, this.f403387v);
            qo3 qo3Var2 = this.f403388w;
            if (qo3Var2 != null) {
                iE4 += gl5.a.i(17, qo3Var2.computeSize());
            }
            qa qaVar2 = this.f403389x;
            if (qaVar2 != null) {
                iE4 += gl5.a.i(18, qaVar2.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(19, this.f403390y);
            String str12 = this.f403391z;
            if (str12 != null) {
                iE5 += gl5.a.j(20, str12);
            }
            int iE6 = iE5 + gl5.a.e(21, this.A);
            l70 l70Var2 = this.B;
            if (l70Var2 != null) {
                iE6 += gl5.a.i(22, l70Var2.computeSize());
            }
            String str13 = this.C;
            if (str13 != null) {
                iE6 += gl5.a.j(23, str13);
            }
            int iG2 = iE6 + gl5.a.g(24, 8, linkedList);
            hh2 hh2Var2 = this.E;
            if (hh2Var2 != null) {
                iG2 += gl5.a.i(25, hh2Var2.computeSize());
            }
            to3 to3Var2 = this.F;
            if (to3Var2 != null) {
                iG2 += gl5.a.i(26, to3Var2.computeSize());
            }
            int iE7 = iG2 + gl5.a.e(27, this.G);
            String str14 = this.H;
            if (str14 != null) {
                iE7 += gl5.a.j(28, str14);
            }
            return iE7 + gl5.a.a(29, this.I);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        kr2 kr2Var = (kr2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kr2Var.f403372d = aVar3.g(iIntValue);
                return 0;
            case 2:
                kr2Var.f403373e = aVar3.g(iIntValue);
                return 0;
            case 3:
                kr2Var.f403374f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kr2Var.f403375g = aVar3.k(iIntValue);
                return 0;
            case 5:
                kr2Var.f403376h = aVar3.g(iIntValue);
                return 0;
            case 6:
                kr2Var.f403377i = aVar3.k(iIntValue);
                return 0;
            case 7:
                kr2Var.f403378m = aVar3.k(iIntValue);
                return 0;
            case 8:
                kr2Var.f403379n = aVar3.g(iIntValue);
                return 0;
            case 9:
                kr2Var.f403380o = aVar3.d(iIntValue);
                return 0;
            case 10:
                kr2Var.f403381p.add(aVar3.k(iIntValue));
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    q10 q10Var3 = new q10();
                    if (bArr2 != null && bArr2.length > 0) {
                        q10Var3.parseFrom(bArr2);
                    }
                    kr2Var.f403382q = q10Var3;
                }
                return 0;
            case 12:
                kr2Var.f403383r = aVar3.g(iIntValue);
                return 0;
            case 13:
                kr2Var.f403384s = aVar3.g(iIntValue);
                return 0;
            case 14:
                kr2Var.f403385t = aVar3.g(iIntValue);
                return 0;
            case 15:
                kr2Var.f403386u = aVar3.g(iIntValue);
                return 0;
            case 16:
                kr2Var.f403387v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    qo3 qo3Var3 = new qo3();
                    if (bArr3 != null && bArr3.length > 0) {
                        qo3Var3.parseFrom(bArr3);
                    }
                    kr2Var.f403388w = qo3Var3;
                }
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    qa qaVar3 = new qa();
                    if (bArr4 != null && bArr4.length > 0) {
                        qaVar3.parseFrom(bArr4);
                    }
                    kr2Var.f403389x = qaVar3;
                }
                return 0;
            case 19:
                kr2Var.f403390y = aVar3.g(iIntValue);
                return 0;
            case 20:
                kr2Var.f403391z = aVar3.k(iIntValue);
                return 0;
            case 21:
                kr2Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    l70 l70Var3 = new l70();
                    if (bArr5 != null && bArr5.length > 0) {
                        l70Var3.parseFrom(bArr5);
                    }
                    kr2Var.B = l70Var3;
                }
                return 0;
            case 23:
                kr2Var.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    c56 c56Var = new c56();
                    if (bArr6 != null && bArr6.length > 0) {
                        c56Var.parseFrom(bArr6);
                    }
                    kr2Var.D.add(c56Var);
                }
                return 0;
            case 25:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    hh2 hh2Var3 = new hh2();
                    if (bArr7 != null && bArr7.length > 0) {
                        hh2Var3.parseFrom(bArr7);
                    }
                    kr2Var.E = hh2Var3;
                }
                return 0;
            case 26:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    to3 to3Var3 = new to3();
                    if (bArr8 != null && bArr8.length > 0) {
                        to3Var3.parseFrom(bArr8);
                    }
                    kr2Var.F = to3Var3;
                }
                return 0;
            case 27:
                kr2Var.G = aVar3.g(iIntValue);
                return 0;
            case 28:
                kr2Var.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                kr2Var.I = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f403372d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "show_type", numValueOf, true);
            eVar.d(jSONObject, "count", Integer.valueOf(this.f403373e), true);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f403374f, true);
            eVar.d(jSONObject, "icon_url", this.f403375g, true);
            eVar.d(jSONObject, "clear_type", Integer.valueOf(this.f403376h), true);
            eVar.d(jSONObject, ConstantsKinda.INTENT_LITEAPP_PATH, this.f403377i, true);
            eVar.d(jSONObject, "parent", this.f403378m, true);
            eVar.d(jSONObject, "show_ext_info_type", Integer.valueOf(this.f403379n), true);
            eVar.d(jSONObject, "show_ext_info", this.f403380o, true);
            eVar.d(jSONObject, "multi_icon_urls", this.f403381p, true);
            eVar.d(jSONObject, "client_stats_info", this.f403382q, true);
            eVar.d(jSONObject, "show_live_tab_id", Integer.valueOf(this.f403383r), true);
            eVar.d(jSONObject, "ignore_freq_limit", Integer.valueOf(this.f403384s), true);
            eVar.d(jSONObject, "expose_count_limit", Integer.valueOf(this.f403385t), true);
            eVar.d(jSONObject, "expose_limit_strategy", Integer.valueOf(this.f403386u), true);
            eVar.d(jSONObject, "cold_time", Integer.valueOf(this.f403387v), true);
            eVar.d(jSONObject, "iconConfig", this.f403388w, true);
            eVar.d(jSONObject, "attributeTitle", this.f403389x, true);
            eVar.d(jSONObject, "cacheChangeTabOption", Integer.valueOf(this.f403390y), true);
            eVar.d(jSONObject, gl.d4.COL_USERNAME, this.f403391z, true);
            eVar.d(jSONObject, "coldTimeLevel", Integer.valueOf(this.A), true);
            eVar.d(jSONObject, "dslRender", this.B, true);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.C, true);
            eVar.d(jSONObject, "swipe_down_revoke_config", this.D, true);
            eVar.d(jSONObject, "finder_popup_show_info", this.E, true);
            eVar.d(jSONObject, "big_card_image_size", this.F, true);
            eVar.d(jSONObject, "expose_expire_time", Integer.valueOf(this.G), true);
            eVar.d(jSONObject, "sub_title", this.H, true);
            eVar.d(jSONObject, "is_exempt_nm_control", Boolean.valueOf(this.I), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
