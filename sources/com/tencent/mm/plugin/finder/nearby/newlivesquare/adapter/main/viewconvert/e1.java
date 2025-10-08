package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class e1 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.o f114716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f114717e;

    public e1(ug2.o oVar, l1 l1Var) {
        this.f114716d = oVar;
        this.f114717e = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [rg2.j] */
    /* JADX WARN: Type inference failed for: r3v3, types: [qh2.w] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [sf2.j5] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.tencent.mm.plugin.finder.model.BaseFinderFeed] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.tencent.mm.plugin.finder.model.BaseFinderFeed] */
    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        String str;
        rg2.j jVar;
        String str2;
        String str3;
        String str4;
        d05.z zVar;
        Class cls;
        l1 l1Var;
        String str5;
        sf2.j5 j5Var;
        int i17;
        String str6;
        String str7;
        String str8;
        String str9;
        Activity activity;
        String username;
        boolean z16;
        Object objValueOf;
        boolean z17;
        ?? string;
        String string2;
        FinderItem feedObject;
        jp1 liveInfo;
        FinderItem feedObject2;
        FinderObject feedObject3;
        FinderContact contact;
        String string3;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i18 = i16 - iX;
        ug2.o oVar = this.f114716d;
        Object obj = oVar.f372868e.get(i18);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.j5 j5Var2 = (sf2.j5) obj;
        boolean z18 = j5Var2 instanceof ug2.l;
        l1 l1Var2 = this.f114717e;
        if (z18) {
            l1.n(l1Var2, holder, (ug2.l) j5Var2);
            return;
        }
        kotlin.jvm.internal.i iVar = null;
        if (j5Var2 instanceof ug2.m) {
            ug2.m mVar = (ug2.m) j5Var2;
            l1Var2.getClass();
            lf0.g gVar = new lf0.g();
            gVar.s("finder_username", mVar.getFeedObject().getUserName());
            jp1 liveInfo2 = mVar.getFeedObject().getLiveInfo();
            gVar.s("liveid", liveInfo2 != null ? ah0.v.t(liveInfo2.getLong(0)) : "");
            gVar.s("style", 1);
            gVar.s("ref_objectid", ah0.v.t(mVar.getFeedObject().getId()));
            String string4 = gVar.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            l1Var2.r("live_end_page_play_back_button", string4, false);
            boolean z19 = mVar.getFeedObject().getMediaType() == 9;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingListConvert", "onLiveReplayClick: pos=" + holder.getAdapterPosition() + ", isReplay=" + z19 + ", nickname=" + mVar.getFeedObject().getNickName(), null);
            if (!z19) {
                Intent intent = new Intent();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_page_type", "live_replay_avatar");
                jSONObject.put("is_lrfeed", "1");
                String string5 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string5, "toString(...)");
                intent.putExtra("key_extra_info", wk5.i0.r(string5, ",", ";", false));
                bv4.m mVarC = bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                s00.x0.vf((s00.x0) mVarC, l1Var2.f114852e, mVar.getFeedObject().getFeedObject(), false, intent, 4, null);
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("object_id", ah0.v.t(mVar.getFeedObject().getId()));
            jSONObject2.put("page_type", "live_square");
            if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zd(mVar.getFeedObject().getLiveInfo())) {
                jSONObject2.put("object_type", 1);
            } else {
                jSONObject2.put("object_type", 2);
            }
            jSONObject2.put("style", 1);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            yc2.f3[] f3VarArr = yc2.f3.f433863d;
            String string6 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string6, "toString(...)");
            ((yc2.h0) qaVar).sd("watch_live_record", string6);
            if (!((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(mVar.getFeedObject().getUserName(), mVar.getFeedObject().getLiveInfo())) {
                StringBuilder sb6 = new StringBuilder("onLiveReplayClick: enter old replay error, replayStatus=");
                jp1 liveInfo3 = mVar.getFeedObject().getLiveInfo();
                sb6.append(liveInfo3 != null ? liveInfo3.getInteger(31) : 0);
                com.tencent.mm.sdk.platformtools.m2.e("Finder.HeadLivingListConvert", sb6.toString(), null);
                return;
            }
            Intent intent2 = new Intent();
            sf2.n2 n2Var = sf2.o2.f355499p;
            LinkedList linkedList = new LinkedList();
            linkedList.add(new sf2.o2(mVar.getFeedObject().getFeedObject(), i, 2, iVar));
            intent2.putExtra("KEY_PARAMS_KEY_VALUE", sf2.n2.b(n2Var, linkedList, null, 0, 0, 14, null).toByteArray());
            intent2.putExtra("KEY_PAGE_TYPE", "live_square");
            bv4.m mVarC2 = bv4.n0.c(dz0.qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            dz0.qa.Se((dz0.qa) mVarC2, l1Var2.f114852e, intent2, false, 4, null);
            return;
        }
        al2 al2Var = l1Var2.f114858n;
        String str10 = (al2Var == null || (string3 = al2Var.getString(2)) == null) ? "" : string3;
        Bundle bundle = new Bundle();
        bundle.putString("main_page_position", "1");
        bundle.putInt("card_index", i18);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qh2.w wVar = (qh2.w) zVar2.a((AppCompatActivity) context).a(qh2.w.class);
        if (wVar != null && wVar.f337122o != 0) {
            String str11 = wVar.f337123p;
            if (!(str11 == null || str11.length() == 0)) {
                bundle.putLong("pull_liveid", wVar.f337122o);
                bundle.putString("pull_commentsence", wVar.f337123p);
            }
        }
        rg2.j jVar2 = l1Var2.f114854g;
        jVar2.d(bundle, j5Var2);
        sg2.e eVar = l1Var2.f114857m;
        if (eVar != null) {
            str9 = "main_page_position";
            str2 = "card_index";
            str3 = ",";
            str4 = ";";
            String str12 = str10;
            zVar = zVar2;
            cls = qh2.w.class;
            activity = null;
            l1Var = l1Var2;
            str = "get(...)";
            str5 = "pull_liveid";
            j5Var = j5Var2;
            str8 = "liveid";
            i17 = i18;
            jVar = jVar2;
            str6 = "pull_commentsence";
            str7 = "toString(...)";
            sg2.e.d(eVar, j5Var2, i16, i18, view, oVar.f372868e, str12, 0, bundle, oVar, null, 0L, wb.CTRL_INDEX, null);
        } else {
            str = "get(...)";
            jVar = jVar2;
            str2 = "card_index";
            str3 = ",";
            str4 = ";";
            zVar = zVar2;
            cls = qh2.w.class;
            l1Var = l1Var2;
            str5 = "pull_liveid";
            j5Var = j5Var2;
            i17 = i18;
            str6 = "pull_commentsence";
            str7 = "toString(...)";
            str8 = "liveid";
            str9 = "main_page_position";
            activity = null;
        }
        Context context2 = view.getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : activity;
        if (activity2 != null) {
            boolean z26 = activity2 instanceof AppCompatActivity;
            if (!z26) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity2;
            d05.z zVar3 = zVar;
            androidx.lifecycle.c1 c1VarA = zVar3.a(appCompatActivity).a(cls);
            kotlin.jvm.internal.o.f(c1VarA, str);
            ?? r36 = (qh2.w) c1VarA;
            lf0.g gVar2 = new lf0.g();
            gVar2.s("page_index", Integer.valueOf(r36.f337114d));
            gVar2.s(str2, String.valueOf(i17));
            sf2.j5 j5Var3 = j5Var;
            boolean z27 = j5Var3 instanceof ug2.n;
            ?? r76 = z27 ? (ug2.n) j5Var3 : activity;
            if (r76 == 0 || (feedObject2 = r76.getFeedObject()) == null || (feedObject3 = feedObject2.getFeedObject()) == null || (contact = feedObject3.getContact()) == null || (username = contact.getUsername()) == null) {
                username = "";
            }
            gVar2.s(gl.d4.COL_USERNAME, username);
            ?? r66 = z27 ? (ug2.n) j5Var3 : activity;
            if (r66 == 0 || (feedObject = r66.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) {
                z16 = false;
                objValueOf = "";
            } else {
                z16 = false;
                objValueOf = Long.valueOf(liveInfo.getLong(0));
            }
            gVar2.s(str8, objValueOf);
            al2 al2Var2 = l1Var.f114858n;
            if (al2Var2 != null) {
                z17 = true;
                string = al2Var2.getString(1);
            } else {
                z17 = true;
                string = activity;
            }
            String string7 = gVar2.toString();
            kotlin.jvm.internal.o.f(string7, str7);
            r36.D3(string, "main_page_focus_card", wk5.i0.r(string7, str3, str4, z16));
            BaseFinderFeed baseFinderFeed = j5Var3 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var3 : activity;
            if (baseFinderFeed != 0) {
                lf0.g gVar3 = new lf0.g();
                gVar3.s(str9, Integer.valueOf(z17 ? 1 : 0));
                int i19 = i17;
                jVar.b(baseFinderFeed, i19, gVar3);
                if (r36.f337122o != 0) {
                    String str13 = r36.f337123p;
                    if (str13 != null && str13.length() != 0) {
                        z17 = z16;
                    }
                    if (!z17) {
                        gVar3.s(str5, Long.valueOf(r36.f337122o));
                        gVar3.s(str6, r36.f337123p);
                    }
                }
                yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                long j16 = i19;
                yc2.u1 u1Var = yc2.u1.f434591n;
                if (!z26) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                jz jzVar = (jz) zVar3.a(appCompatActivity).a(jz.class);
                String str14 = (jzVar == null || (string2 = Integer.valueOf(jzVar.f126830m).toString()) == null) ? "" : string2;
                String string8 = gVar3.toString();
                kotlin.jvm.internal.o.f(string8, str7);
                h0Var.ob(baseFinderFeed, j16, u1Var, str14, "", "", string8);
            }
        }
    }
}
