package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.live.loader.FinderProfileLiveUserPageLoader;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.RandomAccess;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class me implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileReplayLiveUIC f117130d;

    /* renamed from: e */
    public final /* synthetic */ WxRecyclerAdapter f117131e;

    public me(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC, WxRecyclerAdapter wxRecyclerAdapter) {
        this.f117130d = finderProfileReplayLiveUIC;
        this.f117131e = wxRecyclerAdapter;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        String str;
        boolean z16;
        boolean z17;
        Object[] objArr;
        oh5.f0 f0Var;
        String string;
        String str2;
        boolean z18;
        boolean z19;
        FragmentActivity activity;
        ArrayList arrayList;
        Iterator it;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        sf2.o2 feed = obj instanceof sf2.o2 ? (sf2.o2) obj : null;
        FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f117130d;
        Activity context = finderProfileReplayLiveUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        WxRecyclerAdapter wxRecyclerAdapter = this.f117131e;
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            long jQ1 = feed != null ? feed.Q1() : 0L;
            RecyclerView recyclerViewY = wxRecyclerAdapter.Y();
            String string2 = new JSONObject().put("page_type", "profile_live_replay").toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            fk2.f3.vb(f3Var, al2VarJ3, jQ1, recyclerViewY, 0, string2, 0L, null, 104, null);
        }
        RecyclerView recyclerViewY2 = wxRecyclerAdapter.Y();
        ArrayList dataList = finderProfileReplayLiveUIC.B3().getDataListJustForAdapter();
        kotlin.jvm.internal.o.g(dataList, "dataList");
        if ((feed == null || feed.W1()) ? false : true) {
            Intent intent = new Intent();
            FinderProfileLiveUserPageLoader finderProfileLiveUserPageLoaderB3 = finderProfileReplayLiveUIC.B3();
            finderProfileLiveUserPageLoaderB3.getClass();
            kotlin.jvm.internal.o.g(feed, "feed");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            RandomAccess dataList2 = finderProfileLiveUserPageLoaderB3.getDataList();
            if (!(dataList2 instanceof DataBuffer)) {
                dataList2 = null;
            }
            if (dataList2 != null) {
                Iterator it5 = finderProfileLiveUserPageLoaderB3.getDataList().iterator();
                int i17 = 0;
                while (it5.hasNext()) {
                    Object next = it5.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sf2.j5 j5Var = (sf2.j5) next;
                    if (j5Var instanceof sf2.o2) {
                        sf2.o2 o2Var = (sf2.o2) j5Var;
                        it = it5;
                        arrayList = dataList;
                        o2Var.getFeedObject().setCommentScene(0);
                        if (o2Var.S1() == 4) {
                            arrayList2.add(j5Var);
                        }
                        arrayList3.add(j5Var);
                    } else {
                        arrayList = dataList;
                        it = it5;
                    }
                    it5 = it;
                    i17 = i18;
                    dataList = arrayList;
                }
            }
            ArrayList arrayList4 = dataList;
            int iIndexOf = arrayList2.indexOf(feed);
            finderProfileLiveUserPageLoaderB3.getStore().b(new com.tencent.mm.plugin.finder.feed.model.s9(arrayList3, finderProfileLiveUserPageLoaderB3.getLastBuffer(), iIndexOf == -1 ? 0 : iIndexOf, null, null, 16, null), intent);
            intent.putExtra("finder_username", finderProfileReplayLiveUIC.getUsername());
            intent.putExtra("KEY_FINDER_SELF_FLAG", finderProfileReplayLiveUIC.isSelfFlag());
            Fragment fragment = finderProfileReplayLiveUIC.getFragment();
            if (fragment == null || (activity = fragment.getActivity()) == null) {
                str2 = null;
            } else {
                d05.z zVar = d05.z.f207384a;
                if (!(activity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                str2 = ((jz) zVar.a((AppCompatActivity) activity).a(jz.class)).f126836q;
            }
            if (TextUtils.isEmpty(str2)) {
                ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
                intent.putExtra("key_click_tab_context_id", qh2.x.f337131f);
            }
            fz.e(jz.f126821y1, finderProfileReplayLiveUIC.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z18 = true;
            } else {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z18 = false;
            }
            if (z18 || vs4.c.a()) {
                z19 = true;
            } else {
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z19 = false;
            }
            if (z19) {
                tw4.u7.m(finderProfileReplayLiveUIC.getContext(), "Debug,error id" + feed.Q1());
            }
            intent.putExtra("KEY_FINDER_FEEDID", feed.Q1());
            String stringExtra = intent.getStringExtra("key_extra_info");
            String str5 = stringExtra != null ? stringExtra : "";
            if (!(str5.length() > 0)) {
                str5 = "{}";
            }
            JSONObject jSONObject = new JSONObject(str5);
            jSONObject.put("enter_page_type", "profile_live_replay");
            String string3 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            intent.putExtra("key_extra_info", wk5.i0.r(string3, ",", ";", false));
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            intent.putExtra("KEY_REQUEST_BACK_DATA", z22.x.e(intent, itemView, 0L, false, false, z22.u.f441242d.sa(recyclerViewY2, feed.Q1(), arrayList4, new ke(finderProfileReplayLiveUIC)), 14, null));
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).je(finderProfileReplayLiveUIC.getActivity(), intent);
            return;
        }
        String str6 = finderProfileReplayLiveUIC.f116529i;
        if (feed == null || !feed.X1()) {
            str = "toString(...)";
            StringBuilder sb6 = new StringBuilder("click pos:");
            sb6.append(i16);
            sb6.append(" feed is null:");
            sb6.append(feed == null);
            sb6.append(",replay status:");
            sb6.append(feed != null ? Integer.valueOf(feed.T1()) : null);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.e(str6, sb6.toString(), null);
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17) {
                Activity context2 = finderProfileReplayLiveUIC.getContext();
                StringBuilder sb7 = new StringBuilder("Debug,error replay_status:");
                sb7.append(feed != null ? Integer.valueOf(feed.T1()) : null);
                tw4.u7.m(context2, sb7.toString());
            }
        } else {
            ArrayList arrayList5 = new ArrayList();
            Iterator it6 = dataList.iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                if (next2 instanceof sf2.o2) {
                    arrayList5.add(next2);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it7 = arrayList5.iterator();
            while (it7.hasNext()) {
                Object next3 = it7.next();
                if (((sf2.o2) next3).X1()) {
                    arrayList6.add(next3);
                }
            }
            View itemView2 = holder.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            int iIndexOf2 = arrayList6.indexOf(feed);
            qd2.a aVar = qd2.a.f335566a;
            FinderObject finderObject = feed.f355502n;
            if (iIndexOf2 != i16) {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j(str6, "replay_step1:jumpToReplayLive feed:" + aVar.x(finderObject, i16) + ", pos from:" + i16 + " to " + iIndexOf2, null);
            } else {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j(str6, "replay_step1:jumpToReplayLive feed:" + aVar.x(finderObject, i16), null);
            }
            if (iIndexOf2 == -1) {
                com.tencent.mm.sdk.platformtools.m2.e(str6, "replay_step1-1:change newPos to 0!", objArr);
                iIndexOf2 = 0;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("KEY_PARAMS_KEY_VALUE", sf2.o2.f355499p.a(arrayList6, finderProfileReplayLiveUIC.B3().getLastBuffer(), finderProfileReplayLiveUIC.f116536s, iIndexOf2).toByteArray());
            intent2.putExtra("KEY_PARAMS_SOURCE_TYPE", 2);
            String username = finderProfileReplayLiveUIC.getUsername();
            if (username == null) {
                username = "";
            }
            intent2.putExtra("finder_username", username);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            v52.p3.f378610a.b(intent2, Scopes.PROFILE, 0);
            long jQ12 = feed.Q1();
            ImageView imageView = (ImageView) itemView2.findViewById(R.id.lyh);
            boolean zMa = ((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).ma();
            if (imageView == null || !zMa) {
                str = "toString(...)";
                bv4.m mVarC2 = bv4.n0.c(dz0.qa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                dz0.qa.Se((dz0.qa) mVarC2, finderProfileReplayLiveUIC.getActivity(), intent2, false, 4, null);
            } else {
                f82.j0 j0Var = (f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class));
                if (j0Var.q9()) {
                    FinderItem feedObject = feed.getFeedObject();
                    Context context3 = itemView2.getContext();
                    kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context3;
                    Rect rect = new Rect();
                    oh5.l[] lVarArr = new oh5.l[4];
                    str = "toString(...)";
                    lVarArr[0] = new oh5.l("key_enter_type", 1);
                    jp1 liveInfo = feedObject.getLiveInfo();
                    lVarArr[1] = new oh5.l("liveUrl", liveInfo != null ? liveInfo.getString(3) : null);
                    lVarArr[2] = new oh5.l("liveSdkChannelParams", j0Var.fa(feedObject.getLiveInfo()));
                    jp1 liveInfo2 = feedObject.getLiveInfo();
                    String str9 = (liveInfo2 == null || (string = liveInfo2.getString(3)) == null) ? "" : string;
                    String nickName = feedObject.getNickName();
                    jp1 liveInfo3 = feedObject.getLiveInfo();
                    lVarArr[3] = new oh5.l("playerInfoData", j0Var.ga(str9, nickName, liveInfo3 != null ? liveInfo3.getLong(0) : 0L, jQ12, feedObject.getLiveInfo()));
                    j0Var.ma(appCompatActivity, jQ12, imageView, rect, ph5.c1.h(lVarArr), new he(intent2, jQ12, finderProfileReplayLiveUIC));
                } else {
                    str = "toString(...)";
                    bv4.m mVarC3 = bv4.n0.c(pp2.d7.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    pp2.d7 d7Var = (pp2.d7) mVarC3;
                    up2.a aVar2 = up2.a.f374656g;
                    ViewParent parent = imageView.getParent();
                    kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    up2.c cVarA8 = pp2.d7.A8(d7Var, aVar2, jQ12, (ViewGroup) parent, imageView, "", !((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(finderObject.getLiveInfo()), finderObject.getLiveInfo(), null, 128, null);
                    pp2.d7 d7Var2 = (pp2.d7) bv4.n0.c(pp2.d7.class);
                    Context context4 = itemView2.getContext();
                    kotlin.jvm.internal.o.f(context4, "getContext(...)");
                    up2.b bVarSa = ((dz0.m7) d7Var2).sa(context4, cVarA8);
                    if (bVarSa != null) {
                        ((y72.f) bVarSa).b(new ie(intent2, jQ12, finderProfileReplayLiveUIC));
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        bv4.m mVarC4 = bv4.n0.c(dz0.qa.class);
                        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                        dz0.qa.Se((dz0.qa) mVarC4, finderProfileReplayLiveUIC.getActivity(), intent2, false, 4, null);
                    }
                }
            }
        }
        if (feed != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("object_id", ah0.v.t(feed.Q1()));
            jSONObject2.put("page_type", Scopes.PROFILE);
            if (feed.U1()) {
                jSONObject2.put("object_type", 1);
            } else {
                jSONObject2.put("object_type", 2);
            }
            pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
            yc2.f3[] f3VarArr = yc2.f3.f433863d;
            String string4 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string4, str);
            ((yc2.h0) qaVar).sd("watch_live_record", string4);
        }
    }
}
