package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.autogen.mmdata.rpt.FindFriendsEntryRedDotPunishStruct;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.lk2;
import wq4.pk2;
import wq4.u50;
import wq4.v14;

/* loaded from: classes9.dex */
public final class f5 {

    /* renamed from: a */
    public final da f99701a;

    /* renamed from: b */
    public final String f99702b;

    /* renamed from: c */
    public final int f99703c;

    /* renamed from: d */
    public String f99704d;

    /* renamed from: e */
    public String f99705e;

    /* renamed from: f */
    public long f99706f;

    /* renamed from: g */
    public long f99707g;

    /* renamed from: h */
    public String f99708h;

    /* renamed from: i */
    public List f99709i;

    /* renamed from: j */
    public List f99710j;

    /* renamed from: k */
    public boolean f99711k;

    /* renamed from: l */
    public i2 f99712l;

    /* renamed from: m */
    public long f99713m;

    /* renamed from: n */
    public long f99714n;

    /* renamed from: o */
    public final oh5.g f99715o;

    /* renamed from: p */
    public long f99716p;

    /* renamed from: q */
    public xa f99717q;

    /* renamed from: r */
    public l2 f99718r;

    /* renamed from: s */
    public int f99719s;

    /* renamed from: t */
    public long f99720t;

    /* renamed from: u */
    public long f99721u;

    public f5(da freqController) {
        kotlin.jvm.internal.o.g(freqController, "freqController");
        this.f99701a = freqController;
        this.f99702b = "Finder.RedDotReport32092Helper";
        this.f99703c = -1;
        this.f99704d = "";
        this.f99705e = "";
        this.f99715o = oh5.h.a(e5.f99670d);
        this.f99719s = -1;
    }

    public static final c5 l(List list, String str) {
        Object next;
        String string;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((o3) ((Map.Entry) next).getValue()).f99959b, str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        String str2 = (String) entry.getKey();
        ra raVar = ((o3) entry.getValue()).f99958a;
        lk2 lk2Var = raVar.field_ctrInfo;
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = raVar.field_tipsShowEntranceExtInfo;
        if (finderTipsShowEntranceExtInfo == null || (string = finderTipsShowEntranceExtInfo.getString(5)) == null) {
            string = "";
        }
        return new c5(lk2Var, str2, string, Boolean.valueOf(raVar.f1(str2)), raVar.N.getLong(3));
    }

    public static void m(f5 f5Var, long j16, long j17, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, JSONObject jSONObject6, String str2, JSONObject jSONObject7, String str3, String str4, JSONObject jSONObject8, String str5, String str6, int i16, long j18, long j19, int i17, Object obj) {
        int i18;
        long jDa;
        if ((i17 & 65536) != 0) {
            ((z01.a) ((w01.e) bv4.n0.c(w01.e.class))).getClass();
            i18 = x01.f.fa().f419124d;
        } else {
            i18 = i16;
        }
        if ((i17 & 131072) != 0) {
            ((z01.a) ((w01.e) bv4.n0.c(w01.e.class))).getClass();
            jDa = x01.f.fa().da();
        } else {
            jDa = j18;
        }
        long j26 = (i17 & 262144) != 0 ? 0L : j19;
        f5Var.getClass();
        FindFriendsEntryRedDotPunishStruct findFriendsEntryRedDotPunishStruct = new FindFriendsEntryRedDotPunishStruct();
        findFriendsEntryRedDotPunishStruct.f53553d = j16;
        findFriendsEntryRedDotPunishStruct.f53554e = j17;
        findFriendsEntryRedDotPunishStruct.f53555f = findFriendsEntryRedDotPunishStruct.b("sns_info", str, true);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53556g = findFriendsEntryRedDotPunishStruct.b("finder_info", wk5.i0.r(string, ",", ";", false), true);
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53557h = findFriendsEntryRedDotPunishStruct.b("listen_audio_info", wk5.i0.r(string2, ",", ";", false), true);
        String string3 = jSONObject3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53558i = findFriendsEntryRedDotPunishStruct.b("listen_music_info", wk5.i0.r(string3, ",", ";", false), true);
        String string4 = jSONObject4.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53559j = findFriendsEntryRedDotPunishStruct.b("live_info", wk5.i0.r(string4, ",", ";", false), true);
        String string5 = jSONObject5.toString();
        kotlin.jvm.internal.o.f(string5, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53560k = findFriendsEntryRedDotPunishStruct.b("only_browse_info", wk5.i0.r(string5, ",", ";", false), true);
        String string6 = jSONObject6.toString();
        kotlin.jvm.internal.o.f(string6, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53561l = findFriendsEntryRedDotPunishStruct.b("browse_longvideo_info", wk5.i0.r(string6, ",", ";", false), true);
        findFriendsEntryRedDotPunishStruct.f53562m = findFriendsEntryRedDotPunishStruct.b("browse_newlife_info", str2, true);
        String string7 = jSONObject7.toString();
        kotlin.jvm.internal.o.f(string7, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53563n = findFriendsEntryRedDotPunishStruct.b("search_info", wk5.i0.r(string7, ",", ";", false), true);
        findFriendsEntryRedDotPunishStruct.f53564o = findFriendsEntryRedDotPunishStruct.b("see_people_near_by_info", str3, true);
        findFriendsEntryRedDotPunishStruct.f53565p = findFriendsEntryRedDotPunishStruct.b("jd_store_info", str4, true);
        String string8 = jSONObject8.toString();
        kotlin.jvm.internal.o.f(string8, "toString(...)");
        findFriendsEntryRedDotPunishStruct.f53566q = findFriendsEntryRedDotPunishStruct.b("game_info", wk5.i0.r(string8, ",", ";", false), true);
        findFriendsEntryRedDotPunishStruct.f53567r = findFriendsEntryRedDotPunishStruct.b("app_brand_info", str5, true);
        findFriendsEntryRedDotPunishStruct.f53568s = findFriendsEntryRedDotPunishStruct.b("find_entry_switch", String.valueOf(i18), true);
        findFriendsEntryRedDotPunishStruct.f53569t = findFriendsEntryRedDotPunishStruct.b("find_entry_reddot_switch", String.valueOf(jDa), true);
        findFriendsEntryRedDotPunishStruct.f53570u = findFriendsEntryRedDotPunishStruct.b("config_nms", str6, true);
        findFriendsEntryRedDotPunishStruct.f53571v = j26;
        findFriendsEntryRedDotPunishStruct.f53572w = oc0.f120146a.p();
        findFriendsEntryRedDotPunishStruct.k();
    }

    public final JSONObject a(JSONObject jSONObject, String str, String str2, List list) throws JSONException {
        Object next;
        jSONObject.put("is_abandon_rd", kotlin.jvm.internal.o.b(str, str2) ? 1 : 0);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((o3) ((Map.Entry) next).getValue()).f99959b, str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            jSONObject.put("abandon_win_type", ((o3) entry.getValue()).f99962e.f99577d);
            if (((o3) entry.getValue()).f99962e == a5.f99571g) {
                jSONObject.put("win_sub_type", ((o3) entry.getValue()).f99963f.f99654d);
            }
        } else {
            a5 a5Var = a5.f99569e;
            jSONObject.put("abandon_win_type", 0);
        }
        return jSONObject;
    }

    public final c5 b(List list, String str) {
        Object next;
        String string;
        String string2;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((v14) next).getString(2), str)) {
                break;
            }
        }
        v14 v14Var = (v14) next;
        return new c5(v14Var != null ? (lk2) v14Var.getCustom(3) : null, (v14Var == null || (string2 = v14Var.getString(0)) == null) ? "" : string2, (v14Var == null || (string = v14Var.getString(6)) == null) ? "" : string, v14Var != null ? Boolean.valueOf(v14Var.getBoolean(7)) : null, v14Var != null ? v14Var.getLong(8) : 0L);
    }

    public final LinkedList c() {
        return (LinkedList) ((oh5.n) this.f99715o).getValue();
    }

    public final String d(pk2 pk2Var) {
        LinkedList linkedListD = z9.d(pk2Var, 0, null, 3, null);
        if (linkedListD == null || linkedListD.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int size = linkedListD.size();
        int i16 = 0;
        for (Object obj : linkedListD) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            u50 u50Var = (u50) obj;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(u50Var.getInteger(0));
            sb7.append('-');
            sb7.append(u50Var.getInteger(1));
            sb6.append(sb7.toString());
            if (i16 < size - 1) {
                sb6.append(";");
            }
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final JSONObject e(StringBuilder sb6, boolean z16, String str, int i16, List list, List list2, Map map) {
        if (!z16) {
            return f(sb6, false, str, i16, b(list2, str), map);
        }
        if (!(this.f99704d.length() > 0)) {
            return f(sb6, false, str, i16, b(this.f99709i, str), map);
        }
        if (kotlin.jvm.internal.o.b(this.f99704d, "find_friends_by_look")) {
            return (this.f99718r == l2.f99904e && kotlin.jvm.internal.o.b(str, "NewLife.Entrance_8")) ? f(sb6, true, str, i16, b(this.f99709i, str), map) : (this.f99718r == l2.f99905f && kotlin.jvm.internal.o.b(str, "NewLife.Entrance_6")) ? f(sb6, true, str, i16, b(this.f99709i, str), map) : f(sb6, false, str, i16, b(this.f99709i, str), map);
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f99704d, "find_friends_by_ting");
        String str2 = this.f99702b;
        if (zB || kotlin.jvm.internal.o.b(this.f99704d, "find_friends_by_ting_play_state")) {
            if ((this.f99719s != 1 || !kotlin.jvm.internal.o.b(str, "Listen.Entrance_14")) && (this.f99719s != 0 || !kotlin.jvm.internal.o.b(str, "Listen.Entrance_10"))) {
                return f(sb6, false, str, i16, b(this.f99709i, str), map);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "clickEntryKey=" + this.f99704d + ",clickTingSelectTab=" + this.f99719s, null);
            return f(sb6, true, str, i16, b(this.f99709i, str), map);
        }
        if (!list.contains(this.f99704d)) {
            return f(sb6, false, str, i16, b(this.f99709i, str), map);
        }
        StringBuilder sb7 = new StringBuilder("clickEntryKey=");
        sb7.append(this.f99704d);
        sb7.append(",entryPath=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        sb7.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
        return f(sb6, true, str, i16, b(this.f99709i, str), map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0525 A[PHI: r4
  0x0525: PHI (r4v32 java.lang.String) = (r4v28 java.lang.String), (r4v27 java.lang.String) binds: [B:623:0x0523, B:595:0x04d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0566  */
    /* JADX WARN: Type inference failed for: r13v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30, types: [com.tencent.mm.plugin.finder.extension.reddot.ra, gl.u4] */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Long, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [com.tencent.mm.plugin.finder.extension.reddot.b5] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [com.tencent.mm.plugin.finder.viewmodel.component.jz] */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.json.JSONObject f(java.lang.StringBuilder r26, boolean r27, java.lang.String r28, int r29, com.tencent.mm.plugin.finder.extension.reddot.c5 r30, java.util.Map r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.f5.f(java.lang.StringBuilder, boolean, java.lang.String, int, com.tencent.mm.plugin.finder.extension.reddot.c5, java.util.Map):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String g(java.lang.StringBuilder r18, boolean r19, java.util.List r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.f5.g(java.lang.StringBuilder, boolean, java.util.List):java.lang.String");
    }

    public final boolean h() {
        return (this.f99704d.length() > 0) && this.f99706f > 0;
    }

    public final void i(String str) {
        if (!h() || this.f99716p <= 0) {
            return;
        }
        c().add(Long.valueOf(kc.c() - this.f99716p));
        this.f99716p = 0L;
    }

    public final void j(i2 actionType, List list, List list2, Map penalizedMap) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(penalizedMap, "penalizedMap");
        this.f99721u = kc.e();
        boolean zH = h();
        StringBuilder sb6 = new StringBuilder("exit find actionType=");
        sb6.append(actionType);
        sb6.append(", ");
        sb6.append(zH ^ true ? "report exit" : null);
        sb6.append(";\thaveClickTab=");
        sb6.append(zH);
        sb6.append(",clickEntryKey=");
        sb6.append(this.f99704d);
        sb6.append(",clickStartTimeMs=");
        sb6.append(this.f99706f);
        sb6.append(",clickHide=");
        sb6.append(this.f99711k);
        sb6.append(",clickLastEnterFindTime=");
        sb6.append(this.f99713m);
        sb6.append(",clickBackgroundTimeList=");
        sb6.append(c());
        sb6.append(";enterFindTime=");
        sb6.append(this.f99720t);
        sb6.append(",exitFindTime=");
        sb6.append(this.f99721u);
        sb6.append('\n');
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((v14) it.next()).getString(2));
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        sb6.append(";sns=");
        if (list2 != null) {
            arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((v14) it5.next()).getString(2));
            }
        } else {
            arrayList2 = null;
        }
        sb6.append(arrayList2);
        sb6.append('!');
        String string = sb6.toString();
        String str = this.f99702b;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (zH) {
            this.f99711k = true;
            this.f99712l = actionType;
            this.f99714n = this.f99721u;
            return;
        }
        this.f99706f = 0L;
        if (this.f99720t > 0) {
            StringBuilder sb7 = new StringBuilder();
            m(this, this.f99720t, this.f99721u, g(sb7, false, list2), e(sb7, false, "FinderEntrance", 1, ph5.b0.c("find_friends_by_finder"), list, penalizedMap), e(sb7, false, "Listen.Entrance_14", 14, ph5.c0.i("find_friends_by_ting", "find_friends_by_ting_play_state"), list, penalizedMap), e(sb7, false, "Listen.Entrance_10", 10, ph5.c0.i("find_friends_by_ting", "find_friends_by_ting_play_state"), list, penalizedMap), e(sb7, false, "FinderLiveEntrance", 2, ph5.c0.i("find_friends_by_finder_live", "find_friends_by_finder_live_above_look"), list, penalizedMap), e(sb7, false, "NewLife.Entrance_6", 6, ph5.b0.c("find_friends_by_look"), list, penalizedMap), e(sb7, false, "NewLife.Entrance_8", 8, ph5.b0.c("find_friends_by_look"), list, penalizedMap), "", e(sb7, false, "Search.Entrance", 9, ph5.b0.c("find_friends_by_search"), list, penalizedMap), "", "", e(sb7, false, "Game.Entrance", 13, ph5.b0.c("more_tab_game_recommend"), list, penalizedMap), "", d(((r4) this.f99701a).v()), 0, 0L, 0L, 458752, null);
            com.tencent.mm.sdk.platformtools.m2.j(str, "onFindTabDismiss " + ((Object) sb7), null);
        }
        this.f99720t = 0L;
        this.f99721u = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0190  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.finder.extension.reddot.i2, com.tencent.mm.plugin.finder.extension.reddot.l2, com.tencent.mm.plugin.finder.extension.reddot.xa, java.lang.Object[], java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(com.tencent.mm.plugin.finder.extension.reddot.i2 r46, java.util.Map r47) {
        /*
            Method dump skipped, instructions count: 757
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.f5.k(com.tencent.mm.plugin.finder.extension.reddot.i2, java.util.Map):void");
    }
}
