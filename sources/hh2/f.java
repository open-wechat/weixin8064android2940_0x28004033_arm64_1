package hh2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.f1;
import sf2.j5;
import ug2.c0;
import wk5.i0;
import wq4.ac2;
import wq4.al2;
import wq4.d22;
import wq4.jp1;
import wq4.rv1;
import wq4.y22;
import wq4.z81;
import yc2.u1;

/* loaded from: classes9.dex */
public final class f extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f261645a;

    public f(z zVar) {
        this.f261645a = zVar;
    }

    @Override // c75.p
    public void b(Set recordsSet) throws JSONException {
        Iterator it;
        String string;
        String string2;
        String string3;
        d22 d22Var;
        y22 y22Var;
        rv1 rv1Var;
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        z zVar = this.f261645a;
        m2.j(zVar.f261695e, "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        Iterator it5 = recordsSet.iterator();
        while (it5.hasNext()) {
            c75.j jVar = (c75.j) it5.next();
            MMActivity activity = zVar.f261691a;
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar2 = d05.z.f207384a;
            qh2.w wVar = (qh2.w) zVar2.a(activity).a(qh2.w.class);
            if (wVar != null) {
                c75.c cVar = jVar.f20381a;
                boolean z16 = cVar instanceof ug2.c;
                al2 al2Var = zVar.f261704n;
                if (z16) {
                    ug2.c cVar2 = z16 ? (ug2.c) cVar : null;
                    if (cVar2 != null) {
                        z81 z81Var = cVar2.f372832d;
                        if (z81Var.B == 2) {
                            String string4 = al2Var.getString(1);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("topic_id", z81Var.f415830o);
                            jSONObject.putOpt("card_index", Integer.valueOf(jVar.f20385e));
                            String string5 = jSONObject.toString();
                            kotlin.jvm.internal.o.f(string5, "toString(...)");
                            wVar.C3("", string4, "main_page_chatroom_card", i0.r(string5, ",", ";", false));
                        } else {
                            String string6 = al2Var != null ? al2Var.getString(1) : null;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.putOpt("topic_id", z81Var.f415830o);
                            wVar.C3("", string6, "main_page_topic_card", jSONObject2.toString());
                        }
                    }
                    it = it5;
                } else {
                    boolean z17 = cVar instanceof vg2.b;
                    if (z17) {
                        boolean z18 = cVar instanceof c0;
                        it = it5;
                        int i16 = z18 ? 2 : 1;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.putOpt("page_index", Integer.valueOf(wVar.f337116f));
                        jSONObject3.putOpt("card_type", Integer.valueOf(i16));
                        jSONObject3.putOpt("card_index", Integer.valueOf(jVar.f20385e - wVar.f337116f));
                        vg2.b bVar = z17 ? (vg2.b) cVar : null;
                        jSONObject3.putOpt("liveid", (bVar == null || (feedObject = bVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? "" : Long.valueOf(liveInfo.getLong(0)));
                        c0 c0Var = z18 ? (c0) cVar : null;
                        if (c0Var == null || (y22Var = c0Var.f372835d) == null || (rv1Var = (rv1) y22Var.getCustom(0)) == null || (string = rv1Var.getString(4)) == null) {
                            string = "";
                        }
                        jSONObject3.putOpt("Noticeid", string);
                        String strC = zVar.f261713w.c(jVar.f20385e, jVar.f20386f, "onExpose");
                        String string7 = al2Var.getString(1);
                        String string8 = jSONObject3.toString();
                        kotlin.jvm.internal.o.f(string8, "toString(...)");
                        wVar.C3(strC, string7, "main_page_recmd_card", i0.r(string8, ",", ";", false));
                        bh2.l lVar = bh2.l.f15935a;
                        MMActivity mMActivity = zVar.f261691a;
                        int i17 = jVar.f20385e;
                        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) cVar;
                        ac2 ac2Var = zVar.f261709s;
                        JSONObject jSONObjectD = lVar.d(mMActivity, i17, baseFinderFeed, (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (176 & 16) != 0 ? 0 : zVar.f261693c.f270040b, (176 & 32) != 0 ? 0 : zVar.e(), (176 & 64) != 0, (176 & 128) != 0);
                        boolean z19 = cVar instanceof c0;
                        if (z19) {
                            c0 c0Var2 = z19 ? (c0) cVar : null;
                            if (c0Var2 != null) {
                                yc2.d dVar = zVar.f261710t;
                                int i18 = jVar.f20385e;
                                u1 u1Var = u1.f434586f;
                                jz jzVar = (jz) zVar2.a(activity).a(jz.class);
                                String str = (jzVar == null || (string3 = Integer.valueOf(jzVar.f126830m).toString()) == null) ? "" : string3;
                                String string9 = jSONObjectD.toString();
                                kotlin.jvm.internal.o.f(string9, "toString(...)");
                                dVar.g(c0Var2, i18, u1Var, str, "", string9);
                            }
                        } else {
                            vg2.b bVar2 = cVar instanceof vg2.b ? (vg2.b) cVar : null;
                            if (bVar2 != null) {
                                yc2.d dVar2 = zVar.f261710t;
                                int i19 = jVar.f20385e;
                                u1 u1Var2 = u1.f434586f;
                                jz jzVar2 = (jz) zVar2.a(activity).a(jz.class);
                                String str2 = (jzVar2 == null || (string2 = Integer.valueOf(jzVar2.f126830m).toString()) == null) ? "" : string2;
                                String string10 = jSONObjectD.toString();
                                kotlin.jvm.internal.o.f(string10, "toString(...)");
                                dVar2.g(bVar2, i19, u1Var2, str2, "", string10);
                            }
                        }
                    } else {
                        it = it5;
                        m2.s(zVar.f261695e, "handleExposeReport unknown feed:" + cVar, null);
                    }
                }
            } else {
                it = it5;
            }
            it5 = it;
        }
        rg2.i.f345709a.c(zVar.f261691a, recordsSet, null);
    }

    @Override // c75.p
    public void c(c75.j item) throws JSONException {
        d22 d22Var;
        kotlin.jvm.internal.o.g(item, "item");
        bh2.l lVar = bh2.l.f15935a;
        z zVar = this.f261645a;
        MMActivity mMActivity = zVar.f261691a;
        int i16 = item.f20385e;
        c75.c cVar = item.f20381a;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.RVFeed");
        j5 j5Var = (j5) cVar;
        ac2 ac2Var = zVar.f261709s;
        int integer = 0;
        if (ac2Var != null && (d22Var = (d22) ac2Var.getCustom(12)) != null) {
            integer = d22Var.getInteger(0);
        }
        JSONObject jSONObjectD = lVar.d(mMActivity, i16, j5Var, integer, (176 & 16) != 0 ? 0 : zVar.f261693c.f270040b, (176 & 32) != 0 ? 0 : zVar.e(), (176 & 64) != 0, (176 & 128) != 0);
        f1 f1Var = cVar instanceof f1 ? (f1) cVar : null;
        if (f1Var != null) {
            f1Var.f355337e = jSONObjectD;
        }
        rg2.i.e(rg2.i.f345709a, zVar.f261691a, item, jSONObjectD, null, 8, null);
        ug2.c cVar2 = cVar instanceof ug2.c ? (ug2.c) cVar : null;
        if (cVar2 != null) {
            wh2.e.f392083a.a(cVar2);
        }
    }
}
