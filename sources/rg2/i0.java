package rg2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.r9;
import qb2.x9;
import sf2.j5;
import wq4.ac2;
import wq4.al2;
import wq4.d22;
import wq4.jp1;
import wq4.p22;
import wq4.rv1;
import wq4.y22;
import wq4.z81;

/* loaded from: classes9.dex */
public final class i0 extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f345711a;

    public i0(z1 z1Var) {
        this.f345711a = z1Var;
    }

    @Override // c75.p
    public void b(Set recordsSet) throws JSONException {
        Iterator it;
        String str;
        boolean z16;
        boolean z17;
        String str2;
        String string;
        String string2;
        String string3;
        d22 d22Var;
        x9 x9Var;
        List list;
        d22 d22Var2;
        y22 y22Var;
        rv1 rv1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        p22 p22Var;
        String str3;
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        String str4 = "Finder.LiveEntranceFragmentViewCallback";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        Iterator it5 = recordsSet.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            z1 z1Var = this.f345711a;
            if (!zHasNext) {
                i.f345709a.c(z1Var.f345863a, recordsSet, null);
                return;
            }
            c75.j jVar = (c75.j) it5.next();
            MMActivity activity = z1Var.f345863a;
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            qh2.w wVar = (qh2.w) zVar.a(activity).a(qh2.w.class);
            if (wVar != null) {
                c75.c cVar = jVar.f20381a;
                if (cVar instanceof ug2.e) {
                    wVar.f337115e = jVar.f20385e;
                    it = it5;
                } else {
                    boolean z18 = cVar instanceof ug2.o;
                    sg2.e eVar = z1Var.B;
                    it = it5;
                    al2 al2Var = z1Var.f345869d;
                    if (z18) {
                        wVar.f337114d = jVar.f20385e;
                        lf0.g gVar = new lf0.g();
                        gVar.s("page_index", Integer.valueOf(jVar.f20385e));
                        String strC = eVar.c(jVar.f20385e, jVar.f20386f, "onExpose");
                        String string4 = al2Var.getString(1);
                        String string5 = gVar.toString();
                        kotlin.jvm.internal.o.f(string5, "toString(...)");
                        wVar.C3(strC, string4, "main_page_focus_list", wk5.i0.r(string5, ",", ";", false));
                    } else {
                        boolean z19 = cVar instanceof ug2.j0;
                        String str5 = "";
                        if (z19) {
                            ug2.j0 j0Var = z19 ? (ug2.j0) cVar : null;
                            if (j0Var != null && (p22Var = j0Var.f372855d) != null && (str3 = p22Var.f406998f) != null) {
                                str5 = str3;
                            }
                            wVar.f337117g.put(str5, Integer.valueOf(jVar.f20385e));
                            lf0.g gVar2 = new lf0.g();
                            gVar2.s("page_index", Integer.valueOf(jVar.f20385e));
                            gVar2.s("column_id", str5);
                            String strC2 = eVar.c(jVar.f20385e, jVar.f20386f, "onExpose");
                            String string6 = al2Var.getString(1);
                            String string7 = gVar2.toString();
                            kotlin.jvm.internal.o.f(string7, "toString(...)");
                            wVar.C3(strC2, string6, "main_page_column", wk5.i0.r(string7, ",", ";", false));
                        } else if (cVar instanceof ug2.z) {
                            int i16 = jVar.f20385e;
                            wVar.f337116f = i16;
                            wVar.C3(eVar.c(i16, jVar.f20386f, "onExpose"), al2Var.getString(1), "main_page_recmd_more", "");
                        } else {
                            boolean z26 = cVar instanceof ug2.f0;
                            if (z26) {
                                str = str4;
                                z16 = true;
                            } else {
                                str = str4;
                                z16 = cVar instanceof ug2.c0;
                            }
                            if (z16) {
                                str2 = "";
                                z17 = true;
                            } else {
                                z17 = cVar instanceof vg2.b;
                                str2 = "";
                            }
                            if (z17) {
                                boolean z27 = cVar instanceof ug2.c0;
                                int i17 = z27 ? 2 : 1;
                                lf0.g gVar3 = new lf0.g();
                                int i18 = wVar.f337116f;
                                if (i18 < 0) {
                                    i18 = 0;
                                }
                                gVar3.s("page_index", Integer.valueOf(i18));
                                gVar3.s("card_type", Integer.valueOf(i17));
                                int i19 = jVar.f20385e;
                                int i26 = wVar.f337116f;
                                if (i26 < 0) {
                                    i26 = 0;
                                }
                                gVar3.s("card_index", Integer.valueOf(i19 - i26));
                                vg2.b bVar = cVar instanceof vg2.b ? (vg2.b) cVar : null;
                                gVar3.s("liveid", (bVar == null || (feedObject = bVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? str2 : Long.valueOf(liveInfo.getLong(0)));
                                ug2.c0 c0Var = z27 ? (ug2.c0) cVar : null;
                                if (c0Var == null || (y22Var = c0Var.f372835d) == null || (rv1Var = (rv1) y22Var.getCustom(0)) == null || (string = rv1Var.getString(4)) == null) {
                                    string = str2;
                                }
                                gVar3.s("Noticeid", string);
                                ac2 ac2Var = z1Var.f345901y;
                                if (ac2Var != null && (d22Var2 = (d22) ac2Var.getCustom(12)) != null) {
                                    gVar3.s("card_size", d22Var2.getInteger(0) == 0 ? "16:9" : "4:3");
                                }
                                boolean z28 = cVar instanceof ug2.s;
                                if (z28) {
                                    kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.convertdata.LiveReplayConvertData");
                                    gVar3.s("ref_objectid", ah0.v.t(((ug2.s) cVar).getFeedObject().getId()));
                                }
                                if (z26) {
                                    kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.convertdata.NpsSurveyConvertData");
                                    r9 r9Var = ((ug2.f0) cVar).f372844e;
                                    gVar3.s("options_list", (r9Var == null || (x9Var = r9Var.f334872c) == null || (list = x9Var.f335125e) == null) ? null : ph5.n0.e0(list, "#", null, null, 0, null, g0.f345701d, 30, null));
                                }
                                String str6 = z26 ? "square_nps_quest_card" : z28 ? "play_back_video_card" : "main_page_recmd_card";
                                String strC3 = eVar.c(jVar.f20385e, jVar.f20386f, "onExpose");
                                String string8 = al2Var.getString(1);
                                String string9 = gVar3.toString();
                                kotlin.jvm.internal.o.f(string9, "toString(...)");
                                wVar.C3(strC3, string8, str6, wk5.i0.r(string9, ",", ";", false));
                                bh2.l lVar = bh2.l.f15935a;
                                MMActivity mMActivity = z1Var.f345863a;
                                int iL = z1Var.l(jVar.f20385e, cVar);
                                j5 j5Var = (j5) cVar;
                                ac2 ac2Var2 = z1Var.f345901y;
                                JSONObject jSONObjectD = lVar.d(mMActivity, iL, j5Var, (ac2Var2 == null || (d22Var = (d22) ac2Var2.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (176 & 16) != 0 ? 0 : 0, (176 & 32) != 0 ? 0 : 0, (176 & 64) != 0 ? true : z1Var.s(), (176 & 128) != 0);
                                if (!(cVar instanceof j5)) {
                                    j5Var = null;
                                }
                                z1Var.f(jSONObjectD, j5Var);
                                boolean z29 = cVar instanceof ug2.c0;
                                if (z29) {
                                    ug2.c0 c0Var2 = z29 ? (ug2.c0) cVar : null;
                                    if (c0Var2 != null) {
                                        yc2.d dVar = z1Var.A;
                                        int i27 = jVar.f20385e;
                                        yc2.u1 u1Var = yc2.u1.f434586f;
                                        jz jzVar = (jz) zVar.a(activity).a(jz.class);
                                        String str7 = (jzVar == null || (string3 = Integer.valueOf(jzVar.f126830m).toString()) == null) ? str2 : string3;
                                        String string10 = jSONObjectD.toString();
                                        kotlin.jvm.internal.o.f(string10, "toString(...)");
                                        dVar.g(c0Var2, i27, u1Var, str7, "", string10);
                                    }
                                } else {
                                    vg2.b bVar2 = cVar instanceof vg2.b ? (vg2.b) cVar : null;
                                    if (bVar2 != null) {
                                        yc2.d dVar2 = z1Var.A;
                                        int i28 = jVar.f20385e;
                                        yc2.u1 u1Var2 = yc2.u1.f434586f;
                                        jz jzVar2 = (jz) zVar.a(activity).a(jz.class);
                                        String str8 = (jzVar2 == null || (string2 = Integer.valueOf(jzVar2.f126830m).toString()) == null) ? str2 : string2;
                                        String string11 = jSONObjectD.toString();
                                        kotlin.jvm.internal.o.f(string11, "toString(...)");
                                        dVar2.g(bVar2, i28, u1Var2, str8, "", string11);
                                    }
                                }
                            } else {
                                boolean z36 = cVar instanceof ug2.c;
                                if (z36) {
                                    ug2.c cVar2 = z36 ? (ug2.c) cVar : null;
                                    if (cVar2 != null) {
                                        z81 z81Var = cVar2.f372832d;
                                        if (z81Var.B == 2) {
                                            String string12 = al2Var.getString(1);
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.putOpt("topic_id", z81Var.f415830o);
                                            int i29 = jVar.f20385e;
                                            int i36 = wVar.f337116f;
                                            if (i36 < 0) {
                                                i36 = 0;
                                            }
                                            jSONObject.putOpt("card_index", Integer.valueOf(i29 - i36));
                                            String string13 = jSONObject.toString();
                                            kotlin.jvm.internal.o.f(string13, "toString(...)");
                                            wVar.C3(str2, string12, "main_page_chatroom_card", wk5.i0.r(string13, ",", ";", false));
                                        }
                                    }
                                } else {
                                    str4 = str;
                                    com.tencent.mm.sdk.platformtools.m2.s(str4, "handleExposeReport unknown feed:" + cVar, null);
                                }
                            }
                            str4 = str;
                        }
                    }
                }
            } else {
                it = it5;
            }
            it5 = it;
        }
    }

    @Override // c75.p
    public void c(c75.j item) throws JSONException {
        d22 d22Var;
        kotlin.jvm.internal.o.g(item, "item");
        c75.c cVar = item.f20381a;
        boolean z16 = cVar instanceof ug2.z;
        z1 z1Var = this.f345711a;
        if (z16) {
            MMActivity activity = z1Var.f345863a;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((qh2.w) d05.z.f207384a.a(activity).a(qh2.w.class)).f337116f = item.f20385e;
        }
        bh2.l lVar = bh2.l.f15935a;
        MMActivity mMActivity = z1Var.f345863a;
        int iL = z1Var.l(item.f20385e, cVar);
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.RVFeed");
        j5 j5Var = (j5) cVar;
        ac2 ac2Var = z1Var.f345901y;
        JSONObject jSONObjectD = lVar.d(mMActivity, iL, j5Var, (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (176 & 16) != 0 ? 0 : 0, (176 & 32) != 0 ? 0 : 0, (176 & 64) != 0 ? true : z1Var.s(), (176 & 128) != 0);
        z1Var.f(jSONObjectD, cVar instanceof j5 ? (j5) cVar : null);
        sf2.f1 f1Var = cVar instanceof sf2.f1 ? (sf2.f1) cVar : null;
        if (f1Var != null) {
            f1Var.f355337e = jSONObjectD;
        }
        i.e(i.f345709a, z1Var.f345863a, item, jSONObjectD, null, 8, null);
        ug2.c cVar2 = cVar instanceof ug2.c ? (ug2.c) cVar : null;
        if (cVar2 != null) {
            wh2.e.f392083a.a(cVar2);
        }
    }
}
