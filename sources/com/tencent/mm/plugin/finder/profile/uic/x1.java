package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.profile.FinderProfileAllLayoutConfig$getItemConvertFactory$1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.c61;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class x1 extends d6 implements c75.x {

    /* renamed from: i */
    public final oh5.g f117459i;

    /* renamed from: m */
    public final oh5.g f117460m;

    /* renamed from: n */
    public final oh5.g f117461n;

    /* renamed from: o */
    public final oh5.g f117462o;

    /* renamed from: p */
    public final oh5.g f117463p;

    /* renamed from: q */
    public final dj2.f f117464q;

    /* renamed from: r */
    public final oh5.g f117465r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117459i = oh5.h.a(new w1(this));
        this.f117460m = oh5.h.a(new v1(this));
        this.f117461n = oh5.h.a(new o1(this));
        this.f117462o = oh5.h.a(new k1(this));
        this.f117463p = oh5.h.a(new l1(this));
        this.f117464q = new dj2.f(getContext(), getContextObj().getInteger(5));
        this.f117465r = oh5.h.a(new u1(this));
    }

    public final ArrayList B3() {
        return (ArrayList) ((oh5.n) this.f117462o).getValue();
    }

    public final void C3(Activity context, sf2.o2 o2Var, int i16, c75.s0 holder, RecyclerView recyclerView, List dataList) throws JSONException {
        String str;
        boolean z16;
        boolean z17;
        oh5.f0 f0Var;
        String string;
        boolean z18;
        boolean z19;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        int i17 = 0;
        int i18 = 4;
        if ((o2Var == null || o2Var.W1()) ? false : true) {
            Intent intent = new Intent();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i19 = 0;
            for (Object obj : dataList) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sf2.j5 j5Var = (sf2.j5) obj;
                if (j5Var instanceof sf2.o2) {
                    sf2.o2 o2Var2 = (sf2.o2) j5Var;
                    o2Var2.getFeedObject().setCommentScene(i17);
                    if (o2Var2.S1() == i18) {
                        arrayList.add(new sf2.o2(o2Var2.f355500i, o2Var2.f355501m));
                    }
                    arrayList2.add(new sf2.o2(o2Var2.f355500i, o2Var2.f355501m));
                }
                i19 = i26;
                i18 = 4;
                i17 = 0;
            }
            int iIndexOf = arrayList.indexOf(o2Var);
            new com.tencent.mm.plugin.finder.feed.model.z9().b(new com.tencent.mm.plugin.finder.feed.model.s9(arrayList2, null, iIndexOf == -1 ? 0 : iIndexOf, null, null, 16, null), intent);
            d05.u uVar = d05.u.f207372a;
            intent.putExtra("finder_username", ((n2) uVar.b(context).a(n2.class)).getUsername());
            intent.putExtra("KEY_FINDER_SELF_FLAG", ((n2) uVar.b(context).a(n2.class)).isSelfFlag());
            intent.putExtra("KEY_FROM_PROFILE", true);
            if (TextUtils.isEmpty(((jz) uVar.b(context).a(jz.class)).f126836q)) {
                ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
                qh2.x xVar = qh2.x.f337126a;
                intent.putExtra("key_click_tab_context_id", qh2.x.f337131f);
            }
            fz.e(jz.f126821y1, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z18 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z18 = false;
            }
            if (z18 || vs4.c.a()) {
                z19 = true;
            } else {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z19 = false;
            }
            if (z19) {
                tw4.u7.m(context, "Debug,error id" + o2Var.Q1());
            }
            intent.putExtra("KEY_FINDER_FEEDID", o2Var.Q1());
            String stringExtra = intent.getStringExtra("key_extra_info");
            if (stringExtra == null) {
                stringExtra = "";
            }
            JSONObject jSONObject = stringExtra.length() > 0 ? new JSONObject(stringExtra) : new JSONObject("{}");
            jSONObject.put("enter_page_type", "profile_live_replay");
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            intent.putExtra("key_extra_info", wk5.i0.r(string2, ",", ";", false));
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            z22.x.e(intent, itemView, 0L, false, false, z22.u.f441242d.sa(recyclerView, o2Var.Q1(), dataList, p1.f117216d), 14, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).je(context, intent);
            return;
        }
        if (o2Var == null || !o2Var.X1()) {
            str = "toString(...)";
            StringBuilder sb6 = new StringBuilder("click pos:");
            sb6.append(i16);
            sb6.append(" feed is null:");
            sb6.append(o2Var == null);
            sb6.append(",replay status:");
            sb6.append(o2Var != null ? Integer.valueOf(o2Var.T1()) : null);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.e("FinderProfileAllUIC", sb6.toString(), null);
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17) {
                StringBuilder sb7 = new StringBuilder("Debug,error replay_status:");
                sb7.append(o2Var != null ? Integer.valueOf(o2Var.T1()) : null);
                tw4.u7.m(context, sb7.toString());
            }
        } else {
            View itemView2 = holder.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            Intent intent2 = new Intent();
            intent2.putExtra("KEY_PARAMS_KEY_VALUE", sf2.n2.b(sf2.o2.f355499p, ph5.b0.c(o2Var), null, 0, 0, 10, null).toByteArray());
            intent2.putExtra("KEY_PARAMS_SOURCE_TYPE", 2);
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            intent2.putExtra("finder_username", ((n2) zVar.a((AppCompatActivity) context2).a(n2.class)).getUsername());
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            v52.p3.f378610a.b(intent2, Scopes.PROFILE, 0);
            long jQ1 = o2Var.Q1();
            ImageView imageView = (ImageView) itemView2.findViewById(R.id.lyh);
            boolean zMa = ((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).ma();
            if (imageView == null || !zMa) {
                str = "toString(...)";
                bv4.m mVarC = bv4.n0.c(dz0.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                dz0.qa qaVar = (dz0.qa) mVarC;
                Context context3 = itemView2.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                dz0.qa.Se(qaVar, context3, intent2, false, 4, null);
            } else {
                f82.j0 j0Var = (f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class));
                if (j0Var.q9()) {
                    FinderItem feedObject = o2Var.getFeedObject();
                    Context context4 = itemView2.getContext();
                    kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context4;
                    Rect rect = new Rect();
                    oh5.l[] lVarArr = new oh5.l[4];
                    str = "toString(...)";
                    lVarArr[0] = new oh5.l("key_enter_type", 1);
                    jp1 liveInfo = feedObject.getLiveInfo();
                    lVarArr[1] = new oh5.l("liveUrl", liveInfo != null ? liveInfo.getString(3) : null);
                    lVarArr[2] = new oh5.l("liveSdkChannelParams", j0Var.fa(feedObject.getLiveInfo()));
                    jp1 liveInfo2 = feedObject.getLiveInfo();
                    String str6 = (liveInfo2 == null || (string = liveInfo2.getString(3)) == null) ? "" : string;
                    String nickName = feedObject.getNickName();
                    jp1 liveInfo3 = feedObject.getLiveInfo();
                    lVarArr[3] = new oh5.l("playerInfoData", j0Var.ga(str6, nickName, liveInfo3 != null ? liveInfo3.getLong(0) : 0L, jQ1, feedObject.getLiveInfo()));
                    j0Var.ma(appCompatActivity, jQ1, imageView, rect, ph5.c1.h(lVarArr), new m1(intent2, jQ1, itemView2));
                } else {
                    str = "toString(...)";
                    bv4.m mVarC2 = bv4.n0.c(pp2.d7.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.d7 d7Var = (pp2.d7) mVarC2;
                    up2.a aVar = up2.a.f374656g;
                    ViewParent parent = imageView.getParent();
                    kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) parent;
                    s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                    up2.c cVarA8 = pp2.d7.A8(d7Var, aVar, jQ1, viewGroup, imageView, "", !((com.tencent.mm.feature.finder.live.v4) x0Var).ae(r5.getLiveInfo()), o2Var.f355502n.getLiveInfo(), null, 128, null);
                    pp2.d7 d7Var2 = (pp2.d7) bv4.n0.c(pp2.d7.class);
                    Context context5 = itemView2.getContext();
                    kotlin.jvm.internal.o.f(context5, "getContext(...)");
                    up2.b bVarSa = ((dz0.m7) d7Var2).sa(context5, cVarA8);
                    if (bVarSa != null) {
                        ((y72.f) bVarSa).b(new n1(intent2, jQ1, itemView2));
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        bv4.m mVarC3 = bv4.n0.c(dz0.qa.class);
                        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                        dz0.qa qaVar2 = (dz0.qa) mVarC3;
                        Context context6 = itemView2.getContext();
                        kotlin.jvm.internal.o.f(context6, "getContext(...)");
                        dz0.qa.Se(qaVar2, context6, intent2, false, 4, null);
                    }
                }
            }
        }
        if (o2Var != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("object_id", ah0.v.t(o2Var.Q1()));
            jSONObject2.put("page_type", Scopes.PROFILE);
            if (o2Var.U1()) {
                jSONObject2.put("object_type", 1);
            } else {
                jSONObject2.put("object_type", 2);
            }
            pp2.qa qaVar3 = (pp2.qa) bv4.n0.c(pp2.qa.class);
            yc2.f3[] f3VarArr = yc2.f3.f433863d;
            String string3 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string3, str);
            ((yc2.h0) qaVar3).sd("watch_live_record", string3);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b6e;
    }

    public final WxRecyclerView getRecyclerView() {
        return (WxRecyclerView) ((oh5.n) this.f117460m).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderProfileAllLayoutUIC finderProfileAllLayoutUIC = (FinderProfileAllLayoutUIC) zVar.a((AppCompatActivity) context).a(FinderProfileAllLayoutUIC.class);
        finderProfileAllLayoutUIC.getClass();
        cl2.g0 g0Var = cl2.g0.f24678a;
        String username = finderProfileAllLayoutUIC.getUsername();
        if (username == null) {
            username = "";
        }
        cl2.f0 f0VarA = g0Var.a(username);
        c61 c61Var = f0VarA != null ? f0VarA.f24676d : null;
        if (c61Var == null) {
            finderProfileAllLayoutUIC.L3(true);
        } else {
            finderProfileAllLayoutUIC.M3(c61Var);
        }
        finderProfileAllLayoutUIC.f116499m = kotlinx.coroutines.l.d(finderProfileAllLayoutUIC.getMainScope(), null, null, new u0(finderProfileAllLayoutUIC, null), 3, null);
        oh5.g gVar = this.f117463p;
        Dispatcher.register$default((BaseFinderFeedLoader) ((oh5.n) gVar).getValue(), new q1(((y32.z) ((oh5.n) this.f117459i).getValue()).f429380c), false, 2, null);
        ((BaseFinderFeedLoader) ((oh5.n) gVar).getValue()).onAlive();
        WxRecyclerView recyclerView = getRecyclerView();
        oh5.g gVar2 = this.f117461n;
        recyclerView.setLayoutManager(((com.tencent.mm.plugin.finder.profile.d) ((oh5.n) gVar2).getValue()).d(getContext()));
        WxRecyclerView recyclerView2 = getRecyclerView();
        com.tencent.mm.plugin.finder.profile.d dVar = (com.tencent.mm.plugin.finder.profile.d) ((oh5.n) gVar2).getValue();
        dVar.getClass();
        recyclerView2.N(new com.tencent.mm.plugin.finder.profile.b(dVar));
        WxRecyclerView recyclerView3 = getRecyclerView();
        com.tencent.mm.plugin.finder.profile.d dVar2 = (com.tencent.mm.plugin.finder.profile.d) ((oh5.n) gVar2).getValue();
        dVar2.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new FinderProfileAllLayoutConfig$getItemConvertFactory$1(dVar2, null), B3(), false);
        wxRecyclerAdapter.f20416o = this;
        recyclerView3.setAdapter(wxRecyclerAdapter);
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            gridLayoutManager.B = new r1(this);
        }
        Fragment fragment = getFragment();
        if (fragment != null) {
            androidx.lifecycle.c1 c1VarA = zVar.b(fragment).a(jz.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            h42.n nVarM3 = ((jz) c1VarA).M3(-1);
            if (nVarM3 != null) {
                WxRecyclerView recyclerView4 = getRecyclerView();
                kotlin.jvm.internal.o.f(recyclerView4, "<get-recyclerView>(...)");
                nVarM3.d(recyclerView4);
            }
        }
        if (((Number) a20.f118939a.d0().p()).intValue() == 1) {
            WxRecyclerView recyclerView5 = getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView5, "<get-recyclerView>(...)");
            this.f117464q.b(recyclerView5, getContextObj());
        } else {
            wi2.k kVar = (wi2.k) bv4.n0.c(wi2.k.class);
            WxRecyclerView recyclerView6 = getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView6, "<get-recyclerView>(...)");
            kVar.aa(recyclerView6, getContextObj());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ri2.j jVar = ri2.j.f346352a;
            WxRecyclerView recyclerView7 = getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView7, "<get-recyclerView>(...)");
            jVar.a(recyclerView7, x1.class.getSimpleName());
        }
        vj.w8 w8Var = (vj.w8) bv4.n0.c(vj.w8.class);
        oh5.g gVar3 = this.f117465r;
        t1 listener = (t1) ((oh5.n) gVar3).getValue();
        pa0.k3 k3Var = (pa0.k3) w8Var;
        k3Var.getClass();
        kotlin.jvm.internal.o.g(listener, "listener");
        k3Var.f326008f.remove(listener);
        vj.w8 w8Var2 = (vj.w8) bv4.n0.c(vj.w8.class);
        t1 listener2 = (t1) ((oh5.n) gVar3).getValue();
        pa0.k3 k3Var2 = (pa0.k3) w8Var2;
        k3Var2.getClass();
        kotlin.jvm.internal.o.g(listener2, "listener");
        k3Var2.f326008f.add(listener2);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((BaseFinderFeedLoader) ((oh5.n) this.f117463p).getValue()).onDead();
        vj.w8 w8Var = (vj.w8) bv4.n0.c(vj.w8.class);
        t1 listener = (t1) ((oh5.n) this.f117465r).getValue();
        pa0.k3 k3Var = (pa0.k3) w8Var;
        k3Var.getClass();
        kotlin.jvm.internal.o.g(listener, "listener");
        k3Var.f326008f.remove(listener);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        kotlinx.coroutines.q2 q2Var = ((FinderProfileAllLayoutUIC) zVar.a((AppCompatActivity) context).a(FinderProfileAllLayoutUIC.class)).f116499m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f117464q.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:756:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:759:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:802:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:814:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:819:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:831:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:839:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:974:0x0a84  */
    @Override // c75.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y1(androidx.recyclerview.widget.c2 r54, android.view.View r55, int r56, androidx.recyclerview.widget.h3 r57) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.x1.y1(androidx.recyclerview.widget.c2, android.view.View, int, androidx.recyclerview.widget.h3):void");
    }
}
