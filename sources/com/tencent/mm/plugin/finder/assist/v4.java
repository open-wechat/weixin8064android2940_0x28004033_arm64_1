package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderShowInWXProfileStruct;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.je;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.pg;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import dz0.na;
import dz0.pa;
import dz0.qa;
import gf5.l30;
import gf5.sl;
import gf5.u30;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ia;
import pp2.xa;
import urgen.ur_54A4.UR_6075;
import wq4.al2;
import wq4.dj2;
import wq4.ed2;
import wq4.f94;
import wq4.g81;
import wq4.hd2;
import wq4.jq0;
import wq4.mu0;
import wq4.q04;
import wq4.qy4;
import wq4.vf2;
import wq4.w92;
import wq4.zd2;
import wq4.ze2;

/* loaded from: classes2.dex */
public final class v4 {

    /* renamed from: a */
    public static final v4 f97129a = new v4();

    /* renamed from: b */
    public static final xa f97130b = new l4();

    /* JADX WARN: Removed duplicated region for block: B:187:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.finder.assist.h4 M(com.tencent.mm.plugin.finder.assist.v4 r27, android.content.Context r28, com.tencent.mm.plugin.finder.model.BaseFinderFeed r29, int r30, di5.l r31, di5.l r32, int r33, java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.M(com.tencent.mm.plugin.finder.assist.v4, android.content.Context, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, di5.l, di5.l, int, java.lang.Object):com.tencent.mm.plugin.finder.assist.h4");
    }

    public static void Q(v4 v4Var, Context context, BaseFinderFeed feed, int i16, di5.l lVar, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            lVar = null;
        }
        v4Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        dl2.s sVar = dl2.t.f214868a;
        if (i16 == 0) {
            i16 = R.string.eyd;
        }
        tw4.e1.n(context, i16, 0, new dl2.o(context, feed, lVar), null);
    }

    public static /* synthetic */ void S(v4 v4Var, Context context, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, int i16, int i17, int i18, Object obj) throws JSONException {
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        v4Var.R(context, baseFinderFeed, s0Var, i16, i17);
    }

    public static /* synthetic */ void Z(v4 v4Var, Context context, View view, String str, Map map, boolean z16, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            z16 = false;
        }
        v4Var.Y(context, view, str, map, z16);
    }

    public static void b0(v4 v4Var, Context context, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, int i16, Object obj) {
        v4Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        bv4.m mVarC = bv4.n0.c(bl2.p.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String str = bl2.p.f16934g;
        ((bl2.p) mVarC).aa(context, false);
    }

    public static void t(v4 v4Var, tw4.g4 menu, Context context, int i16, int i17, int i18, boolean z16, boolean z17, int i19, Object obj) {
        if ((i19 & 64) != 0) {
            z17 = false;
        }
        v4Var.getClass();
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(context, "context");
        if (z16) {
            menu.l(i17, context.getString(R.string.f47), R.raw.icons_outlined_unlock, z17);
        } else {
            menu.l(i18, context.getString(R.string.f46), R.raw.finder_icons_outlined_lock, z17);
        }
    }

    public final void A(Context context, tw4.g4 menu, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        if ((((feedObject != null ? feedObject.getPermissionFlag() : 0) & TPMediaCodecProfileLevel.HEVCHighTierLevel62) == 0) && ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).aa() && !feed.getFeedObject().isMemberFeed()) {
            UIComponentActivity uIComponentActivity = context instanceof UIComponentActivity ? (UIComponentActivity) context : null;
            if (uIComponentActivity != null ? uIComponentActivity.containUIC(je.class) : false) {
                menu.j(120, context.getResources().getString(R.string.f4y), R.raw.icon_color_momentcover, 0, false);
            }
        }
    }

    public final void B(Context context, tw4.g4 menu, BaseFinderFeed feed, h4 actionMenuInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        if (actionMenuInfo.f96722i) {
            return;
        }
        menu.j(102, actionMenuInfo.f96718e, R.raw.finder_icons_filled_share, context.getResources().getColor(R.color.m), actionMenuInfo.f96714a);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.r1 r1Var = yc2.r1.f434439m;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((f12.a1) qaVar).lb(r1Var, feed, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3());
    }

    public final void C(Context context, tw4.g4 menu, BaseFinderFeed feed, h4 actionMenuInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        if (actionMenuInfo.f96723j) {
            return;
        }
        menu.j(103, actionMenuInfo.f96719f, R.raw.bottomsheet_icon_moment, 0, actionMenuInfo.f96715b);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.r1 r1Var = yc2.r1.f434441n;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((f12.a1) qaVar).lb(r1Var, feed, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3());
    }

    public final void D(Context context, tw4.g4 menu, BaseFinderFeed feed) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118944a4).getValue()).p()).intValue() == 1) {
            FinderObject feedObject = feed.getFeedObject().getFeedObject();
            oh5.g gVar = j42.i0.f276623a;
            kotlin.jvm.internal.o.g(feedObject, "<this>");
            boolean z16 = (feedObject.getPermissionFlag() & 16) == 0;
            boolean zD = feedObject.getLiveInfo() != null ? j42.i0.d(feedObject) : true;
            zd2 object_extend = feedObject.getObject_extend();
            if (((object_extend != null ? object_extend.getInteger(2) : 0) & 4) <= 0 && z16 && zD) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long itemId = feed.getItemId();
                f3Var.getClass();
                d05.z zVar = d05.z.f207384a;
                boolean z17 = context instanceof AppCompatActivity;
                if (!z17) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                al2 al2VarJ3 = ((jz) zVar.a(appCompatActivity).a(jz.class)).J3();
                FinderShowInWXProfileStruct finderShowInWXProfileStruct = new FinderShowInWXProfileStruct();
                finderShowInWXProfileStruct.s(al2VarJ3.getString(0));
                finderShowInWXProfileStruct.f54988e = finderShowInWXProfileStruct.b("findercontextid", al2VarJ3.getString(1), true);
                finderShowInWXProfileStruct.p(String.valueOf(al2VarJ3.getInteger(5)));
                finderShowInWXProfileStruct.f54990g = 0;
                finderShowInWXProfileStruct.q("textstatus_in_menu");
                finderShowInWXProfileStruct.r(String.valueOf(kc.c()));
                finderShowInWXProfileStruct.t(new lf0.g().h("feedid", ah0.v.t(itemId)).toString());
                finderShowInWXProfileStruct.k();
                String string = context.getString(R.string.f53);
                int color = context.getResources().getColor(R.color.g);
                FinderObject feedObject2 = feed.getFeedObject().getFeedObject();
                kotlin.jvm.internal.o.g(feedObject2, "<this>");
                menu.j(113, string, R.raw.state_icon_main, color, (feedObject2.getPermissionFlag() & 32768) > 0);
                qa qaVar = (qa) bv4.n0.c(qa.class);
                yc2.r1 r1Var = yc2.r1.f434443o;
                if (!z17) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((f12.a1) qaVar).lb(r1Var, feed, ((jz) zVar.a(appCompatActivity).a(jz.class)).J3());
            }
        }
    }

    public final void E(tw4.g4 menu, h4 actionMenuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        if (actionMenuInfo.f96725l) {
            return;
        }
        menu.j(208, actionMenuInfo.f96721h, R.raw.bottomsheet_icon_wework, 0, actionMenuInfo.f96717d);
    }

    public final void F(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119207rd).getValue()).p()).booleanValue()) {
            menu.j(219, context.getResources().getString(R.string.ndr), R.raw.finder_menu_send_to_desktop, 0, false);
        }
    }

    public final void G(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        boolean zIsTeenMode = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        dj2 finder_promotion_jumpinfo = feed.getFeedObject().getFeedObject().getFinder_promotion_jumpinfo();
        if (finder_promotion_jumpinfo != null) {
            String string = finder_promotion_jumpinfo.getString(3);
            if (string == null || string.length() == 0) {
                string = context.getString(R.string.noy);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "promotion=" + string, null);
            if (zIsTeenMode) {
                menu.l(202, string, R.raw.icon_outlined_promote, true);
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).tg(context, false, feed.getFeedObject().getId(), (16 & 8) != 0 ? 0 : 3, (16 & 16) != 0 ? "" : null, (16 & 32) != 0 ? 0 : 0, finder_promotion_jumpinfo.getInteger(4), feed.getFeedObject().getFeedObject().getSessionBuffer());
                return;
            }
            menu.g(202, string, R.raw.icon_outlined_promote);
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((fk2.f3) mVarC2).tg(context, false, feed.getFeedObject().getId(), (16 & 8) != 0 ? 0 : 0, (16 & 16) != 0 ? "" : null, (16 & 32) != 0 ? 0 : 0, finder_promotion_jumpinfo.getInteger(4), feed.getFeedObject().getFeedObject().getSessionBuffer());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(android.app.Activity r20, com.tencent.mm.plugin.finder.model.BaseFinderFeed r21) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.H(android.app.Activity, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public final void I(Context context, FinderItem feed, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        k32.z zVar = k32.z.f286074e;
        long id6 = feed.getId();
        feed.getFeedObject();
        String objectNonceId = feed.getObjectNonceId();
        xa xaVar = f97130b;
        zVar.getClass();
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        w92 w92Var = new w92();
        w92Var.set(0, Long.valueOf(id6));
        w92Var.set(1, 2);
        w92Var.set(2, Integer.valueOf(z16 ? 1 : 0));
        w92Var.set(3, objectNonceId);
        k32.u0.r(zVar, w92Var, xaVar, false, false, null, null, 60, null);
    }

    public final void J(Context context, BaseFinderFeed feed, c75.s0 holder, MenuItem menuItem) {
        Intent intent;
        FinderContact contact;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        pg pgVar = (pg) zVar.a((AppCompatActivity) context).a(pg.class);
        pgVar.getClass();
        l52.w wVarF3 = pgVar.F3();
        wVarF3.getClass();
        b32.s1 contact2 = feed.getContact();
        boolean z16 = false;
        if (contact2 == null) {
            FinderContact contact3 = feed.getFeedObject().getFeedObject().getContact();
            String username = contact3 != null ? contact3.getUsername() : null;
            contact2 = ((username == null || username.length() == 0) || (contact = feed.getFeedObject().getFeedObject().getContact()) == null) ? null : b32.d.h(contact, null, false, 3, null);
        }
        if (contact2 != null) {
            wVarF3.f87720d.f87651x = contact2.G0();
            wVarF3.f87720d.f87645r = contact2.getAvatarUrl();
        }
        f94 f94Var = new f94();
        f94Var.set(0, ah0.v.t(feed.getFeedObject().getFeedObject().getId()));
        f94Var.set(3, 0);
        LinkedList list = f94Var.getList(1);
        if (list != null) {
            list.clear();
        }
        LinkedList list2 = f94Var.getList(6);
        if (list2 != null) {
            list2.clear();
        }
        LinkedList list3 = f94Var.getList(6);
        if (list3 != null) {
            list3.add(feed.getFeedObject().getFeedObject());
        }
        ed2 client_local_buffer = feed.getFeedObject().getFeedObject().getClient_local_buffer();
        f94Var.set(7, Long.valueOf(client_local_buffer != null ? client_local_buffer.getLong(0) : kc.c()));
        feed.getFeedObject().getFeedObject().getUrlValidDuration();
        wVarF3.f87720d.f87637g = ah0.v.t(feed.getFeedObject().getFeedObject().getId());
        Context context2 = holder.f20431e;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context2;
        f94Var.set(13, activity.getClass().getName());
        Activity activity2 = context2 instanceof Activity ? activity : null;
        if (activity2 != null && (intent = activity2.getIntent()) != null && intent.getIntExtra("FROM_SCENE_KEY", 2) == 6) {
            z16 = true;
        }
        f94Var.set(14, Boolean.valueOf(z16));
        wVarF3.f87720d.G.putByteArray("KEY_FLOAT_BALL_INFO", f94Var.toByteArray());
        wVarF3.A1().f87673f = 24;
        wVarF3.g0();
        wVarF3.f296008v.f295858m = ((FinderVideoLayout) holder.n(R.id.e_k)).getBitmap();
        wVarF3.H1(true, 2);
        if ((menuItem instanceof tw4.h4) && ((tw4.h4) menuItem).f367651d) {
            ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).da(wt.c0.f416958i);
        }
    }

    public final void K(c75.s0 holder, boolean z16, BaseFinderFeed feed, int i16, List dataList) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        fk2.n3 n3Var = fk2.n3.f230498a;
        Context context = holder.f20431e;
        if (!z16) {
            ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Ma(false);
            tw4.u7.makeText(context, R.string.cva, 0).show();
            kotlin.jvm.internal.o.d(context);
            n3Var.c(context, "close_auto_slide", feed.getItemId(), i16);
            return;
        }
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Ma(true);
        tw4.u7.makeText(context, R.string.cvb, 0).show();
        kotlin.jvm.internal.o.d(context);
        n3Var.c(context, "open_auto_slide", feed.getItemId(), i16);
        int adapterPosition = holder.getAdapterPosition();
        androidx.recyclerview.widget.c2 c2Var = holder.f20432f;
        WxRecyclerAdapter wxRecyclerAdapter = c2Var instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) c2Var : null;
        int iX = adapterPosition - (wxRecyclerAdapter != null ? wxRecyclerAdapter.X() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "enableAutoScroll: fixPosition=" + iX + ", adapterPos=" + holder.getAdapterPosition() + ", dataSize=" + dataList.size(), null);
        int size = dataList.size();
        for (int i17 = iX + 1; i17 < size; i17++) {
            Object objY = ph5.n0.Y(dataList, i17);
            BaseFinderFeed baseFinderFeed = objY instanceof BaseFinderFeed ? (BaseFinderFeed) objY : null;
            if (baseFinderFeed != null) {
                if (!(baseFinderFeed.getFeedObject().isLiveFeed() && !baseFinderFeed.getHasExposed())) {
                    baseFinderFeed = null;
                }
                if (baseFinderFeed != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "enableAutoScroll: delete, index=" + i17 + ", feedId=" + ah0.v.t(baseFinderFeed.getItemId()), null);
                    FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
                    feedDeleteEvent.f51594g.f212690a = baseFinderFeed.getFeedObject().getId();
                    feedDeleteEvent.e();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(android.content.Context r45, c75.s0 r46, com.tencent.mm.plugin.finder.model.BaseFinderFeed r47, xm2.j7 r48) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.L(android.content.Context, c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, xm2.j7):void");
    }

    public final long N(Context context, BaseFinderFeed baseFinderFeed) {
        xm2.o9 o9VarF3 = ((FinderVideoRecycler) d05.u.f207372a.e(dz0.w6.class).a(FinderVideoRecycler.class)).F3(context);
        long videoDurationMs = o9VarF3 != null ? o9VarF3.getVideoDurationMs() : 0L;
        return videoDurationMs > 0 ? videoDurationMs : cl2.z.b(baseFinderFeed.getFeedObject().getFeedObject());
    }

    public final void O(Context context, BaseFinderFeed feed) throws JSONException {
        jq0 jq0Var;
        zd2 object_extend;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        String strT = ah0.v.t(feed.getItemId());
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        if (!((((feedObject == null || (object_extend = feedObject.getObject_extend()) == null) ? 0L : object_extend.getLong(30)) & 2) == 2)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[handleAddTipsClick] feeId:" + strT + " can not click", null);
            return;
        }
        zd2 object_extend2 = feed.getFeedObject().getFeedObject().getObject_extend();
        FinderJumpInfo finderJumpInfo = (object_extend2 == null || (jq0Var = (jq0) object_extend2.getCustom(31)) == null) ? null : (FinderJumpInfo) jq0Var.getCustom(0);
        if (finderJumpInfo != null) {
            ((j0) ((na) bv4.n0.c(na.class))).Hh(context, finderJumpInfo, ph5.b1.d(new oh5.l("object_id", ah0.v.t(feed.getItemId()))), feed, new n4(feed));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[handleAddTipsClick] feeId:" + strT + " jumpInfo is null", null);
    }

    public final void P(Context context, BaseFinderFeed feed) throws JSONException, Resources.NotFoundException {
        ze2 ze2Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        String strT = ah0.v.t(feed.getItemId());
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null || (ze2Var = (ze2) object_extend.getCustom(29)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[handleDeclareOriginalClick] feedId:" + strT + ", originalInfo is null", null);
            return;
        }
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        boolean z16 = ((feedObject != null ? feedObject.getPermissionFlag() : 0) & 1073741824) == 0;
        boolean z17 = ze2Var.getInteger(0) == 4;
        boolean zE = j42.r.e(b32.h.f11556a.b(feed.getFeedObject().getUserName()));
        boolean z18 = feed.h() == 2;
        long jN = N(context, feed);
        boolean z19 = zE || !z16 || z17 || z18 || ((jN > 5000L ? 1 : (jN == 5000L ? 0 : -1)) < 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[handleDeclareOriginalClick] feedId:" + strT + ", original_audit_status:" + ze2Var.getInteger(0) + " original_plan_ver:" + ze2Var.getInteger(1) + " disable:" + z19 + " canDeclare:" + z16 + " isReject:" + z17 + " isForbidden:" + zE + " isPhoto:" + z18 + " duration:" + jN, null);
        if (z19) {
            String strB = m5.f96902a.b(context, zE, feed.h(), jN);
            if (strB.length() == 0) {
                strB = context.getResources().getString(R.string.lk5);
                kotlin.jvm.internal.o.f(strB, "getString(...)");
            }
            tw4.u7.m(context, strB);
            return;
        }
        if (ze2Var.getInteger(1) == 1) {
            i0(context, feed, true);
            return;
        }
        int integer = ze2Var.getInteger(0);
        if (integer == 1) {
            i0(context, feed, false);
        } else if (integer == 2) {
            m5.f96902a.e(context, strT, 1);
        } else if (integer == 3) {
            m5.f96902a.e(context, strT, 2);
        }
    }

    public final void R(Context context, BaseFinderFeed feed, c75.s0 s0Var, int i16, int i17) throws JSONException {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        d05.u uVar = d05.u.f207372a;
        int i18 = ((jz) uVar.b(context).a(jz.class)).f126830m;
        if (i18 == 52 && (context instanceof FinderTopicTimelineUI)) {
            ((FinderTopicTimelineUI) context).onBackPressed();
        } else {
            FinderJumpInfo finderJumpInfoJ3 = ((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).J3(context, feed.getItemId(), i18);
            cl2.k kVar = cl2.k.f24702a;
            FinderItem feedObject = feed.getFeedObject();
            cl2.j jVar = cl2.j.f24690b;
            kVar.n(feedObject, cl2.j.f24691c);
            if (finderJumpInfoJ3 != null) {
                y42.t2 t2Var = y42.t2.f429717a;
                y42.l0 l0Var = new y42.l0(finderJumpInfoJ3);
                l0Var.f429616f = feed;
                l0Var.f429619i = "share_panel";
                l0Var.L = true;
                y42.t2.g(t2Var, context, l0Var, 0, s0Var, 4, null);
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Me(context, 1, 1, Integer.valueOf(feed.getFeedObject().field_finderObject.getFollow_feed_count()));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null && feed.getFeedObject().isPostFinish()) {
                Intent intent = new Intent();
                long itemId = feed.getItemId();
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                int integer = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0;
                intent.putExtra("key_feed_id", itemId);
                intent.putExtra("key_ref_feed_id", itemId);
                intent.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
                intent.putExtra("key_source_postion", 3);
                intent.putExtra("key_ref_comment_scene", integer);
                bv4.m mVarC = bv4.n0.c(j0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                j0.og((j0) mVarC, context, intent, false, 4, null);
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Me(context, 1, 1, Integer.valueOf(feed.getFeedObject().field_finderObject.getFollow_feed_count()));
            }
        }
        fk2.n3.f230498a.c(context, "button_original_sound", feed.getItemId(), i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(Context context, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        boolean zDisableHelpPromotion = feed.getFeedObject().disableHelpPromotion();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        boolean z16 = !zDisableHelpPromotion;
        k32.d0 d0Var = k32.d0.f285994e;
        d0Var.getClass();
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar == null) {
            return;
        }
        k32.c0 c0Var = new k32.c0(feed, z16, context);
        long itemId = feed.getItemId();
        if (!z16) {
            d0Var.s(yVar, true, itemId, c0Var);
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        View viewInflate = ad.b(context).inflate(R.layout.ag3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.ob5)).setText(context.getResources().getString(R.string.a_7));
        i1Var.r(viewInflate, false);
        i1Var.f198461i = new k32.a0(context);
        i1Var.f198469q = new k32.b0(yVar, itemId, c0Var);
        i1Var.u();
    }

    /* JADX WARN: Removed duplicated region for block: B:486:0x0637 A[EDGE_INSN: B:486:0x0637->B:424:0x0637 BREAK  A[LOOP:1: B:408:0x0609->B:490:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:490:? A[LOOP:1: B:408:0x0609->B:490:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U(android.content.Context r36, android.view.View r37, int r38, android.view.MenuItem r39, com.tencent.mm.plugin.finder.model.BaseFinderFeed r40) {
        /*
            Method dump skipped, instructions count: 2184
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.U(android.content.Context, android.view.View, int, android.view.MenuItem, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public final void V(Context context, BaseFinderFeed feed) {
        vf2 vf2VarA;
        g81 g81Var;
        q04 q04Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
        if (bVarT == null || (vf2VarA = o12.a.a(bVarT)) == null || (g81Var = (g81) vf2VarA.getCustom(3)) == null || (q04Var = (q04) ph5.n0.X(feed.getFeedObject().getMediaList())) == null) {
            return;
        }
        String str = q04Var.getString(0) + q04Var.getString(18);
        if (str == null) {
            return;
        }
        tf2.m0.f364225b.a(context, g81Var, "tid=" + feed.getItemId(), new o4(str));
    }

    public final com.tencent.mm.ui.widget.dialog.g0 W(BaseFinderFeed feed, Activity context, qy4 qy4Var) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "handleSameStyleClick", null);
        boolean zAa = false;
        if (com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(context))) {
            Intent intent = new Intent();
            intent.putExtra("key_create_scene", 5);
            intent.putExtra("key_router_to_profile", false);
            ((j0) bv4.n0.c(j0.class)).ob(context, intent);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20694, 1);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var, 1, "miaojian_createsame", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
            return null;
        }
        if (qy4Var == null || com.tencent.mm.sdk.platformtools.x8.K0(qy4Var.getString(9))) {
            return null;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(qy4Var.getString(9))) {
            qc0.s sVar = (qc0.s) bv4.n0.c(qc0.s.class);
            String string = qy4Var.getString(9);
            if (string == null) {
                string = "";
            }
            String string2 = qy4Var.getString(10);
            if (string2 == null) {
                string2 = "";
            }
            zAa = ((d80.j) sVar).aa(context, string, string2);
        }
        if (zAa) {
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            fk2.f3 f3Var2 = (fk2.f3) mVarC2;
            String fromAppExtInfo = feed.getFeedObject().getFromAppExtInfo();
            jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var2, 1, "miaojian_createsame", fromAppExtInfo, jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
            bv4.m mVarC3 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            fk2.f3 f3Var3 = (fk2.f3) mVarC3;
            jz jzVar3 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var3, 0, "miaojian_createsame_tips", "{\"if_has_set\": 1}", jzVar3 != null ? jzVar3.J3() : null, null, 16, null);
        } else {
            bv4.m mVarC4 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            fk2.f3 f3Var4 = (fk2.f3) mVarC4;
            jz jzVar4 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var4, 1, "miaojian_createsame", "", jzVar4 != null ? jzVar4.J3() : null, null, 16, null);
            bv4.m mVarC5 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
            fk2.f3 f3Var5 = (fk2.f3) mVarC5;
            jz jzVar5 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var5, 0, "miaojian_createsame_tips", "{\"if_has_set\": 0}", jzVar5 != null ? jzVar5.J3() : null, null, 16, null);
        }
        String strCa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(context, qy4Var.getString(4));
        if (strCa == null) {
            strCa = "";
        }
        StringBuilder sb6 = new StringBuilder();
        String string3 = qy4Var.getString(7);
        sb6.append(string3 != null ? string3 : "");
        sb6.append(feed.getFeedObject().getFromAppExtInfo());
        String string4 = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "universalLink " + string4, null);
        return tw4.e1.z(context, zAa ? context.getString(R.string.f3a, strCa) : context.getString(R.string.f3_, strCa), "", context.getString(R.string.x1), context.getString(R.string.sg), new p4(zAa, context, string4, qy4Var), q4.f97012d);
    }

    public final void X(Intent data) {
        kotlin.jvm.internal.o.g(data, "data");
        ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("selectFinderAsCover", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markStartTimeMs("selectFinderAsCover", "com.tencent.mm.plugin.sns.util.SetSnsBgFromFinderUtils");
        FinderObject finderObject = new FinderObject();
        try {
            finderObject.parseFrom(data.getByteArrayExtra("SELECT_OBJECT"));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("SetSnsBgFromFinderUtils", e16, "FinderObject error", new Object[0]);
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().q(finderObject);
        SnsMethodCalculate.markEndTimeMs("selectFinderAsCover", "com.tencent.mm.plugin.sns.util.SetSnsBgFromFinderUtils");
        SnsMethodCalculate.markEndTimeMs("selectFinderAsCover", "com.tencent.mm.feature.sns.SnsFeatureService");
    }

    public final void Y(Context context, View view, String str, Map map, boolean z16) {
        View viewFindViewById = view.findViewById(R.id.h62);
        if (viewFindViewById != null) {
            viewFindViewById.hasOnClickListeners();
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar).Wc(view);
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(view, str);
        aVar.ae(view, 40, 25496);
        aVar.Xd(view, map);
        if (z16) {
            aVar.xd(view, 40, 1, false);
        }
        pp2.k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context);
        aVar.da(view, new r4(k9VarWc != null ? ((jz) k9VarWc).J3() : null));
    }

    public final void a(Context context, tw4.g4 menu, BaseFinderFeed feed) {
        zd2 object_extend;
        jq0 jq0Var;
        zd2 object_extend2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        String strT = ah0.v.t(feed.getItemId());
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        long j16 = 0;
        long j17 = (feedObject == null || (object_extend2 = feedObject.getObject_extend()) == null) ? 0L : object_extend2.getLong(30);
        boolean z16 = false;
        boolean z17 = (j17 & 1) == 1 || (j17 & 2) == 2;
        FinderJumpInfo finderJumpInfo = null;
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[addAddTipsMenu] feeId:" + strT + " no permission", null);
            return;
        }
        zd2 object_extend3 = feed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend3 != null && (jq0Var = (jq0) object_extend3.getCustom(31)) != null) {
            finderJumpInfo = (FinderJumpInfo) jq0Var.getCustom(0);
        }
        FinderObject feedObject2 = feed.getFeedObject().getFeedObject();
        if (feedObject2 != null && (object_extend = feedObject2.getObject_extend()) != null) {
            j16 = object_extend.getLong(30);
        }
        if (((j16 & 2) == 2) && finderJumpInfo != null) {
            z16 = true;
        }
        menu.i(122, context.getResources().getString(R.string.nq9), z16 ? context.getResources().getColor(R.color.FG_1) : context.getResources().getColor(R.color.FG_2), R.raw.icons_outlined_exclamation_mark_circle, z16 ? context.getResources().getColor(R.color.FG_0) : context.getResources().getColor(R.color.FG_2));
    }

    public final boolean a0(Context context) {
        q12.b bVarT;
        kotlin.jvm.internal.o.g(context, "context");
        int integer = (!j42.s.e(context) || (bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null)) == null) ? 0 : bVarT.D0().getInteger(48);
        return integer == 2 || integer == 3;
    }

    public final void b(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        if (j42.i0.C(feed.getFeedObject().getFeedObject())) {
            zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
            if ((object_extend != null ? (hd2) object_extend.getCustom(45) : null) != null) {
                menu.g(215, context.getString(R.string.nox), R.raw.play_rectangle_embed_regular);
                com.tencent.mm.plugin.finder.view.e2.f124097a.a(context, ah0.v.t(feed.getItemId()), "copy_video_id", "view_exp");
            }
        }
    }

    public final void c(Context context, tw4.g4 menu, BaseFinderFeed feed) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119137n3).getValue()).p()).intValue() != 1 || md2.j4.f304079a.C(feed)) {
            return;
        }
        boolean z16 = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).f217060d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", ah0.v.t(feed.getItemId()));
        jSONObject.put("from_action", feed.getMoreActionPanelActionType());
        if (z16) {
            menu.g(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET, context.getString(R.string.gyv), R.raw.icons_finder_disable_auto_scroll);
        } else if (feed.getFeedTipsStatus().f329533a.f329518b) {
            menu.w(305, context.getString(R.string.gyw), R.raw.icons_finder_enable_auto_scroll);
            feed.getFeedTipsStatus().f329533a.f329518b = false;
        } else {
            menu.g(305, context.getString(R.string.gyw), R.raw.icons_finder_enable_auto_scroll);
        }
        fk2.p5 p5Var = fk2.p5.f230556a;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, z16 ? "close_auto_slide" : "open_auto_slide", 0, jSONObject, false, 16, null);
    }

    public final void c0(Context context, BaseFinderFeed feed) {
        hd2 hd2Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null || (hd2Var = (hd2) object_extend.getCustom(45)) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.view.d2 d2Var = com.tencent.mm.plugin.finder.view.e2.f124097a;
        String strT = ah0.v.t(feed.getItemId());
        d2Var.a(context, strT, "copy_video_id", "view_clk");
        Object systemService = context.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, hd2Var.getString(0)));
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0);
        o3Var.i(R.layout.e25);
        o3Var.w(context.getString(R.string.nsd));
        d2Var.a(context, strT, "complete_copy_videoid", "view_exp");
        o3Var.F = new com.tencent.mm.plugin.finder.view.b2(context, strT, o3Var);
        o3Var.x(context.getColor(R.color.abu));
        boolean z16 = true;
        o3Var.v(1);
        String string = hd2Var.getString(1);
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 64));
            linearLayout.setGravity(17);
            TextView textView = new TextView(context);
            textView.setText(context.getString(R.string.nse));
            textView.setTextSize(14.0f);
            textView.setTextColor(context.getColor(R.color.Link_100));
            linearLayout.addView(textView);
            d2Var.a(context, strT, "learn_more_copy_videoid", "view_exp");
            linearLayout.setOnClickListener(new com.tencent.mm.plugin.finder.view.c2(context, strT, hd2Var));
            o3Var.p(linearLayout);
        }
        o3Var.A();
        com.tencent.mm.sdk.platformtools.m2.j("FinderAuthorCopyIDDialog", "Copied export id: " + hd2Var.getString(0) + ", and show author copy ID dialog", null);
    }

    public final void d(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        if (feed.getFeedObject().isCommentClose() || !f97129a.a0(context)) {
            menu.g(107, context.getString(R.string.cwf), R.raw.icons_outlined_comment);
        } else {
            menu.g(106, context.getString(R.string.cv4), R.raw.icons_outlined_comment_close);
        }
    }

    public final void d0(MMActivity context, BaseFinderFeed feed, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "internal_click_copy_msg=" + object_extend.getString(5), null);
            com.tencent.mm.sdk.platformtools.b0.e(object_extend.getString(5));
            tw4.u7.m(context, context.getResources().getString(R.string.enh));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", ah0.v.t(feed.getItemId()));
            jSONObject.put("finder_username", feed.getFeedObject().getUserName());
            jSONObject.put("from_action", i16 != 1 ? 2 : 1);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            fk2.f3.Ma(f3Var, 1, "copy_id", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
        }
    }

    public final void e(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        String string = object_extend != null ? object_extend.getString(5) : null;
        if (string == null || string.length() == 0) {
            return;
        }
        menu.g(207, context.getString(R.string.eng), R.raw.finder_icons_outlined_copy_id);
    }

    public final void e0(Context context, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.Uc).getValue()).p()).booleanValue()) {
            Bundle bundle = new Bundle();
            FinderObject feedObject = feed.getFeedObject().getFeedObject();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i16 = n53.g1.f308956d;
            String strUR_BC6E = UR_6075.UR_BC6E();
            u30 u30Var = new u30();
            u30Var.f244857g = false;
            Boolean bool = Boolean.TRUE;
            ArrayMap arrayMap = u30Var.f244872y;
            arrayMap.put(4, bool);
            l30 l30Var = new l30();
            l30Var.d(new sl().parseFrom(feedObject.toByteArray()));
            u30Var.e(l30Var);
            u30Var.f(strUR_BC6E);
            u30Var.g(0);
            u30Var.f244856f = 7L;
            arrayMap.put(3, bool);
            u30Var.d(281);
            byte[] byteArray = u30Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            linkedHashMap.put("open_params", byteArray);
            bv4.m mVarC = bv4.n0.c(n00.o.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            n00.o.Y9((n00.o) mVarC, context, linkedHashMap, false, bundle, feed.getFeedObject().getFeedObject(), null, 32, null);
        }
    }

    public final void f(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.Uc).getValue()).p()).booleanValue()) {
            menu.g(218, "\u7528\u957f\u89c6\u9891\u6253\u5f00", R.raw.square_play_regular);
        }
    }

    public final void f0(MMActivity context, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        Intent intent = new Intent();
        String str = feed.getFeedObject().getFeedObject().getInternal_feedback_url() + "?&specFormat=" + ej2.h.f221756a.c(feed.getFeedObject().getExpectId(), (q04) ph5.n0.V(feed.getFeedObject().getMediaList()), false).g() + "&currentSpeed=" + CdnLogic.getRecentAverageSpeed(2) + "&maxBitRate=" + ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445038k;
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "internal_feedback_url=" + str, null);
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void g(Context context, tw4.g4 menu, BaseFinderFeed feed) throws Resources.NotFoundException {
        ze2 ze2Var;
        v4 v4Var;
        boolean z16;
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        String strT = ah0.v.t(feed.getItemId());
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        if (((feedObject != null ? feedObject.getPermissionFlag() : 0) & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[addDeclareOriginalMenu] feedId:" + strT + ", hide declare origin", null);
            return;
        }
        b32.g gVar2 = b32.h.f11556a;
        b32.s1 s1VarB = gVar2.b(feed.getFeedObject().getUserName());
        if (((s1VarB != null ? s1VarB.field_additionalFlag : 0L) & 1) != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[addDeclareOriginalMenu] feedId:" + strT + ", has no entrance", null);
            return;
        }
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null || (ze2Var = (ze2) object_extend.getCustom(29)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[addDeclareOriginalMenu] feedId:" + strT + ", originalInfo is null", null);
            return;
        }
        FinderObject feedObject2 = feed.getFeedObject().getFeedObject();
        boolean z17 = ((feedObject2 != null ? feedObject2.getPermissionFlag() : 0) & 1073741824) == 0;
        boolean z18 = ze2Var.getInteger(0) == 4;
        boolean zE = j42.r.e(gVar2.b(feed.getFeedObject().getUserName()));
        if (feed.h() == 2) {
            z16 = true;
            v4Var = this;
        } else {
            v4Var = this;
            z16 = false;
        }
        long jN = v4Var.N(context, feed);
        boolean z19 = zE || !z17 || z18 || z16 || ((jN > 5000L ? 1 : (jN == 5000L ? 0 : -1)) < 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[addDeclareOriginalMenu] feedId:" + strT + ", original_audit_status:" + ze2Var.getInteger(0) + " original_plan_ver:" + ze2Var.getInteger(1) + " disable:" + z19 + " canDeclare:" + z17 + " isReject:" + z18 + " isForbidden:" + zE + " isPhoto:" + z16 + " duration:" + jN, null);
        int color = z19 ? context.getResources().getColor(R.color.FG_2) : context.getResources().getColor(R.color.FG_1);
        int color2 = z19 ? context.getResources().getColor(R.color.FG_2) : context.getResources().getColor(R.color.FG_0);
        if (ze2Var.getInteger(1) == 1) {
            string = context.getResources().getString(R.string.lkd);
        } else {
            int integer = ze2Var.getInteger(0);
            string = integer == 2 ? context.getResources().getString(R.string.lk7) : integer == 3 ? context.getResources().getString(R.string.lk6) : context.getResources().getString(R.string.cnp);
        }
        String str = string;
        kotlin.jvm.internal.o.d(str);
        menu.i(121, str, color, R.raw.icons_outlined_origin_creative, color2);
    }

    public final void g0(Context context, BaseFinderFeed feed) {
        Html5Info html5_info;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) k12.b.f285577e.u1().d().getCustom(27);
        String url = (finderJumpInfo == null || (html5_info = finderJumpInfo.getHtml5_info()) == null) ? null : html5_info.getUrl();
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        String string = object_extend != null ? object_extend.getString(25) : null;
        if (url == null || string == null) {
            return;
        }
        Intent intent = new Intent();
        String strSubstring = url.substring(0, wk5.n0.I(url, "=", 0, false, 6, null) + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String str = String.format(strSubstring.concat(string) + "&from_page=2", Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str, "format(...)");
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "rawUrl=".concat(str), null);
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("view_id", "forward_menu_administration");
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(feed.getItemId()));
        lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[3] = new oh5.l("selfUin", Long.valueOf(new rj.v(rg0.j1.b().h()).longValue()));
        lVarArr[4] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[5] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
    }

    public final void h(Context context, tw4.g4 menu, BaseFinderFeed feed, h4 actionMenuInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        if (((Number) a20.f118939a.O().p()).intValue() != 1 || actionMenuInfo.f96724k) {
            return;
        }
        menu.j(104, context.getString(R.string.c__), R.raw.bottomsheet_icon_fav, 0, actionMenuInfo.f96726m);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.og((fk2.f3) mVarC, context, false, feed.getItemId(), actionMenuInfo.f96726m, 2, null);
    }

    public final void h0(Context context, BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        long currentPosMs = finderVideoLayout != null ? finderVideoLayout.getCurrentPosMs() : 0L;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("view_id", "projection");
        d05.z zVar = d05.z.f207384a;
        boolean z16 = context instanceof AppCompatActivity;
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        qy qyVar = (qy) zVar.a(appCompatActivity).a(qy.class);
        long itemId = feed.getItemId();
        long j16 = qyVar.f127556x;
        lVarArr[1] = new oh5.l("if_projection", Integer.valueOf((j16 == 0 || j16 != itemId) ? 0 : 1));
        lVarArr[2] = new oh5.l("feed_id", ah0.v.t(feed.getItemId()));
        lVarArr[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[4] = new oh5.l("projection_front_time", Long.valueOf(currentPosMs));
        ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((qy) zVar.a(appCompatActivity).a(qy.class)).O3(feed.getItemId(), new WeakReference(holder));
    }

    public final void i(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        String string = object_extend != null ? object_extend.getString(46) : null;
        if (string == null || string.length() == 0) {
            return;
        }
        menu.l(216, context.getResources().getString(R.string.now), R.raw.icons_outlined_finder_internal_feedback, false);
    }

    public final void i0(Context context, BaseFinderFeed baseFinderFeed, boolean z16) {
        q52.u0 u0Var = new q52.u0(context, baseFinderFeed.h(), baseFinderFeed.getItemId(), null, z16, 1, 8, null);
        u0Var.f333299r = new u4(context, baseFinderFeed, u0Var);
        u0Var.e(false);
    }

    public final void j(Context context, tw4.g4 menu, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa() && (feed instanceof sf2.r1)) {
            menu.k(313, context.getString(R.string.o0b), R.raw.floating_window_regular, context.getResources().getColor(R.color.abw), ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).aa(wt.c0.f416958i), false);
        }
    }

    public final void k(Context context, tw4.g4 menu, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((com.tencent.mm.plugin.finder.viewmodel.component.n2) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class)).F3() && (feed instanceof sf2.r1)) {
            MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
            multiTaskInfo.field_id = ah0.v.t(feed.getItemId());
            multiTaskInfo.field_type = 22;
            com.tencent.mm.plugin.multitask.s0 s0Var = com.tencent.mm.plugin.multitask.s0.f141690a;
            menu.h(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE, s0Var.f(context, multiTaskInfo), s0Var.e(multiTaskInfo), context.getResources().getColor(R.color.agk));
        }
    }

    public final void l(Context context, tw4.g4 menu, BaseFinderFeed feed) throws Resources.NotFoundException {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (j42.a0.f(feed.getFeedObject())) {
            boolean z16 = true;
            if (feed.getFeedObject().field_finderObject.getFollow_feed_count() > 1) {
                string = context.getResources().getString(R.string.cvg, w2.o(feed.getFeedObject().field_finderObject.getFollow_feed_count(), true));
                kotlin.jvm.internal.o.d(string);
            } else {
                string = context.getResources().getString(R.string.cvf);
                kotlin.jvm.internal.o.d(string);
            }
            if (feed.getFeedObject().isPostFinish() && !feed.getFeedObject().isPostFailed()) {
                FinderObject feedObject = feed.getFeedObject().getFeedObject();
                oh5.g gVar = j42.i0.f276623a;
                kotlin.jvm.internal.o.g(feedObject, "<this>");
                if (!((feedObject.getPermissionFlag() & 524288) > 0)) {
                    z16 = false;
                }
            }
            menu.l(109, string, R.raw.icons_outlined_bgm_play, z16);
        }
    }

    public final void m(Context context, tw4.g4 menu, BaseFinderFeed baseFinderFeed) {
        com.tencent.mm.plugin.appbrand.service.v4 v4Var;
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        boolean z16 = true;
        if (((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || !feedObject.isReplayVideo()) ? false : true) || (v4Var = (com.tencent.mm.plugin.appbrand.service.v4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.v4.class)) == null) {
            z16 = false;
        } else {
            com.tencent.mm.modelsimple.t tVar = (com.tencent.mm.modelsimple.t) v4Var;
            if (!nt0.n8.b().G()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedHandOffUtil", "not wxOnline", null);
            } else if (!tVar.fa()) {
                Iterator it = ((ArrayList) tVar.da()).iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.appbrand.service.p5 p5Var = (com.tencent.mm.plugin.appbrand.service.p5) it.next();
                    if (p5Var.f83563c == 14) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedHandOffUtil", "online type:" + p5Var.f83561a + " version:" + p5Var.f83562b, null);
                        if (q53.i.f333335q >= 319293952) {
                            break;
                        }
                    }
                }
            }
            z16 = false;
        }
        if (z16) {
            menu.j(213, context.getString(R.string.mrx), R.raw.icons_outlined_colorful_handoff, 0, false);
        }
    }

    public final void n(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        String internal_feedback_url = feed.getFeedObject().getFeedObject().getInternal_feedback_url();
        if (internal_feedback_url == null || internal_feedback_url.length() == 0) {
            return;
        }
        menu.g(201, context.getString(R.string.csr), R.raw.icons_outlined_finder_internal_feedback);
    }

    public final void o(Context context, tw4.g4 menu, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        if ((feed instanceof sf2.r1) && !md2.j4.f304079a.C(feed) && feed.getFeedObject().isLongVideo()) {
            ((o00.e) bv4.n0.c(o00.e.class)).getClass();
            al2 al2VarD = np2.c.d(context);
            if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).dd(feed.getItemId(), al2VarD != null ? al2VarD.getInteger(5) : 0) != null) {
                mp2.g gVar = (mp2.g) ((o00.e) bv4.n0.c(o00.e.class));
                if (gVar.f306133f == null) {
                    gVar.f306133f = com.tencent.mm.sdk.platformtools.r4.H("FinderAudioService");
                }
                com.tencent.mm.sdk.platformtools.r4 r4Var = gVar.f306133f;
                boolean z16 = r4Var != null ? r4Var.getBoolean(gVar.f306134g, true) : false;
                menu.k(312, context.getString(R.string.noz), R.raw.earphone_regular, context.getResources().getColor(R.color.FG_0), z16, false);
                if (z16) {
                    mp2.g gVar2 = (mp2.g) ((o00.e) bv4.n0.c(o00.e.class));
                    if (gVar2.f306133f == null) {
                        gVar2.f306133f = com.tencent.mm.sdk.platformtools.r4.H("FinderAudioService");
                    }
                    com.tencent.mm.sdk.platformtools.r4 r4Var2 = gVar2.f306133f;
                    if (r4Var2 != null) {
                        r4Var2.putBoolean(gVar2.f306134g, false);
                    }
                }
                HashMap map = new HashMap();
                map.put("feed_id", ah0.v.t(feed.getItemId()));
                map.put("comment_scene", al2VarD != null ? Integer.valueOf(al2VarD.getInteger(5)) : 0L);
                map.put("finder_context_id", al2VarD != null ? al2VarD.getString(1) : null);
                map.put("finder_tab_context_id", al2VarD != null ? al2VarD.getString(2) : null);
                map.put("session_buffer", feed.c0());
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("menu_listen_video", "view_exp", map, 1, false);
            }
        }
    }

    public final void p(Context context, h4 actionMenuInfo, tw4.g4 menu, BaseFinderFeed feed, int i16) throws JSONException, Resources.NotFoundException {
        g42.d dVarR;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionMenuInfo, "actionMenuInfo");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "add drama menu " + ah0.v.t(feed.getItemId()) + ' ' + i16, null);
        B(context, menu, feed, actionMenuInfo);
        C(context, menu, feed, actionMenuInfo);
        k(context, menu, feed);
        h(context, menu, feed, actionMenuInfo);
        if (!feed.getFeedObject().isNativeDramaFeedLock()) {
            u(context, feed, menu);
        }
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ca(feed.getItemId(), i16);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null && (dVarR = pp2.k9.R(jzVar, 0, 1, null)) != null) {
            dVarR.a(new g42.a(16, feed.getItemId()));
        }
        fk2.n3.f230498a.a(menu);
    }

    public final void q(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        mu0 mu0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        if (feed.getFeedObject().getMediaType() == 4) {
            zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
            if (((object_extend == null || (mu0Var = (mu0) object_extend.getCustom(11)) == null) ? null : (FinderJumpInfo) mu0Var.getCustom(0)) != null) {
                b32.s1 contact = feed.getContact();
                if (((contact != null ? contact.field_additionalFlag : 0L) & 16) == 0) {
                    menu.g(209, context.getString(R.string.enk), R.raw.icons_outlined_mini_app_reference);
                }
            }
        }
    }

    public final void r(Context context, tw4.g4 menu, BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((com.tencent.mm.plugin.finder.viewmodel.component.n2) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class)).F3()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "addMultiTaskMenuWrapper finder fun flag:" + feed.getFeedObject().getFeedObject().getFunc_flag() + ",replaceMultiTaskWithSeeLater:" + feed.getFeedObject().replaceMultiTaskWithSeeLater() + ",enableShowLongVideo:false", null);
        if (feed instanceof sf2.r1) {
            menu.g(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE, context.getString(R.string.c0w), R.raw.icons_outlined_multitask);
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("view_id", "button_float_frame");
            lVarArr[1] = new oh5.l("feed_id", ah0.v.t(feed.getItemId()));
            lVarArr[2] = new oh5.l("behaviour_session_id", al2VarJ3 != null ? al2VarJ3.getString(0) : null);
            lVarArr[3] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
            lVarArr[4] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
            lVarArr[5] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            ((kq1.a) vVar).lc("view_exp", ph5.c1.j(lVarArr), 25496);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(android.content.Context r7, tw4.g4 r8, com.tencent.mm.plugin.finder.model.BaseFinderFeed r9) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "feed"
            kotlin.jvm.internal.o.g(r9, r0)
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r9.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r0 = r0.getFeedObject()
            oh5.g r1 = j42.i0.f276623a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.o.g(r0, r1)
            int r0 = r0.getPermissionFlag()
            r2 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r2
            r2 = 1
            r3 = 0
            if (r0 <= 0) goto L2b
            r0 = r2
            goto L2c
        L2b:
            r0 = r3
        L2c:
            if (r0 != 0) goto L2f
            return
        L2f:
            com.tencent.mm.plugin.finder.storage.FinderItem r9 = r9.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r9 = r9.getFeedObject()
            kotlin.jvm.internal.o.g(r9, r1)
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r9.getObjectDesc()
            if (r0 == 0) goto L83
            wq4.my0 r1 = r0.getFromApp()
            if (r1 == 0) goto L59
            java.lang.String r1 = r1.getString(r3)
            if (r1 == 0) goto L59
            int r1 = r1.length()
            if (r1 <= 0) goto L54
            r1 = r2
            goto L55
        L54:
            r1 = r3
        L55:
            if (r1 != r2) goto L59
            r1 = r2
            goto L5a
        L59:
            r1 = r3
        L5a:
            if (r1 == 0) goto L5e
            goto Lcc
        L5e:
            wq4.bd2 r0 = r0.getFeedBgmInfo()
            if (r0 == 0) goto L7f
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r3)
            wq4.bb2 r0 = (wq4.bb2) r0
            if (r0 == 0) goto L7f
            java.lang.String r0 = r0.getString(r3)
            if (r0 == 0) goto L7f
            int r0 = r0.length()
            if (r0 <= 0) goto L7a
            r0 = r2
            goto L7b
        L7a:
            r0 = r3
        L7b:
            if (r0 != r2) goto L7f
            r0 = r2
            goto L80
        L7f:
            r0 = r3
        L80:
            if (r0 == 0) goto L83
            goto Lcc
        L83:
            k12.b r0 = k12.b.f285577e
            java.lang.String r1 = np2.c.e(r7)
            r4 = 2
            r5 = 0
            q12.b r0 = k12.a.T(r0, r1, r3, r4, r5)
            if (r0 == 0) goto L95
            wq4.vf2 r5 = o12.a.a(r0)
        L95:
            if (r5 == 0) goto Lbe
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r9.getObjectDesc()
            if (r0 == 0) goto Lb0
            java.util.LinkedList r0 = r0.getMedia()
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = ph5.n0.X(r0)
            com.tencent.mm.protocal.protobuf.FinderMedia r0 = (com.tencent.mm.protocal.protobuf.FinderMedia) r0
            if (r0 == 0) goto Lb0
            int r0 = r0.getMediaType()
            goto Lb1
        Lb0:
            r0 = -1
        Lb1:
            java.util.LinkedList r1 = r5.getList(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            goto Lbf
        Lbe:
            r0 = r3
        Lbf:
            if (r0 == 0) goto Lcc
            long r0 = cl2.z.b(r9)
            boolean r9 = j42.i0.E(r5, r0)
            if (r9 == 0) goto Lcc
            goto Lcd
        Lcc:
            r2 = r3
        Lcd:
            if (r2 == 0) goto Le2
            android.content.res.Resources r7 = r7.getResources()
            r9 = 2131767922(0x7f103272, float:1.9167076E38)
            java.lang.String r7 = r7.getString(r9)
            r9 = 2131691284(0x7f0f0714, float:1.9011636E38)
            r0 = 119(0x77, float:1.67E-43)
            r8.l(r0, r7, r9, r3)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.s(android.content.Context, tw4.g4, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public final void u(Context context, BaseFinderFeed feed, tw4.g4 menu) throws Resources.NotFoundException {
        String string;
        int i16;
        t21.c cVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119106l2).getValue()).p()).intValue() == 0) {
            return;
        }
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        kotlin.jvm.internal.o.g(feedObject, "<this>");
        if ((feedObject.getPermissionFlag() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) > 0) {
            d05.z zVar = d05.z.f207384a;
            boolean z16 = context instanceof AppCompatActivity;
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            qy qyVar = (qy) zVar.a(appCompatActivity).a(qy.class);
            long itemId = feed.getItemId();
            long j16 = qyVar.f127556x;
            if (j16 != 0 && j16 == itemId) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d8a));
                sb6.append('\n');
                if (!z16) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                t21.h hVar = ((qy) zVar.a(appCompatActivity).a(qy.class)).f127555w;
                String str = (hVar == null || (cVar = hVar.f360317a) == null) ? null : cVar.f360309g;
                if (str == null) {
                    str = "";
                }
                sb6.append(str);
                string = sb6.toString();
                i16 = 1;
            } else {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dwz);
                kotlin.jvm.internal.o.d(string);
                i16 = 0;
            }
            menu.h(210, string, R.raw.finder_icon_projection_screen_2, context.getResources().getColor(R.color.m));
            jz jzVar = context instanceof MMFragmentActivity ? (jz) zVar.a(appCompatActivity).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("view_id", "projection");
            lVarArr[1] = new oh5.l("if_projection", Integer.valueOf(i16));
            lVarArr[2] = new oh5.l("feed_id", ah0.v.t(feed.getItemId()));
            lVarArr[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            ((kq1.a) vVar).lc("view_exp", ph5.c1.j(lVarArr), 25496);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(android.content.Context r9, tw4.g4 r10, com.tencent.mm.plugin.finder.model.BaseFinderFeed r11) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "feed"
            kotlin.jvm.internal.o.g(r11, r0)
            boolean r0 = j42.w.a(r11)
            if (r0 == 0) goto L8b
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r11.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r0 = r0.field_finderObject
            r1 = 0
            if (r0 == 0) goto L23
            int r0 = r0.getRingtone_count()
            goto L24
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L58
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            java.lang.Class<iw1.e0> r2 = iw1.e0.class
            bv4.m r2 = bv4.n0.c(r2)
            iw1.e0 r2 = (iw1.e0) r2
            iw1.d0 r3 = iw1.d0.clicfg_finder_ring_tone_show_count
            oy1.e r2 = (oy1.e) r2
            int r2 = r2.sa(r3, r1)
            if (r0 < r2) goto L58
            java.lang.Class<pp2.f5> r2 = pp2.f5.class
            bv4.m r2 = bv4.n0.c(r2)
            pp2.f5 r2 = (pp2.f5) r2
            dz0.w6 r2 = (dz0.w6) r2
            java.lang.String r0 = r2.Jg(r0)
            android.content.res.Resources r9 = r9.getResources()
            r2 = 2131762416(0x7f101cf0, float:1.9155908E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r9 = r9.getString(r2, r0)
            goto L63
        L58:
            android.content.res.Resources r9 = r9.getResources()
            r0 = 2131767931(0x7f10327b, float:1.9167094E38)
            java.lang.String r9 = r9.getString(r0)
        L63:
            r4 = r9
            kotlin.jvm.internal.o.d(r4)
            r3 = 114(0x72, float:1.6E-43)
            r5 = 2131690985(0x7f0f05e9, float:1.901103E38)
            r6 = 0
            com.tencent.mm.plugin.finder.storage.FinderItem r9 = r11.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r9 = r9.getFeedObject()
            oh5.g r11 = j42.i0.f276623a
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.o.g(r9, r11)
            int r9 = r9.getPermissionFlag()
            r11 = 65536(0x10000, float:9.1835E-41)
            r9 = r9 & r11
            if (r9 <= 0) goto L86
            r1 = 1
        L86:
            r7 = r1
            r2 = r10
            r2.j(r3, r4, r5, r6, r7)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.v(android.content.Context, tw4.g4, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(android.content.Context r19, com.tencent.mm.plugin.finder.model.BaseFinderFeed r20, tw4.g4 r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.w(android.content.Context, com.tencent.mm.plugin.finder.model.BaseFinderFeed, tw4.g4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(android.app.Activity r15, com.tencent.mm.plugin.finder.model.BaseFinderFeed r16, tw4.g4 r17, com.tencent.mm.ui.widget.dialog.i1 r18, int r19) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.v4.x(android.app.Activity, com.tencent.mm.plugin.finder.model.BaseFinderFeed, tw4.g4, com.tencent.mm.ui.widget.dialog.i1, int):void");
    }

    public final void y(MMActivity context, tw4.g4 menu, BaseFinderFeed feed) throws JSONException {
        Intent intent;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "add second drama menu ".concat(ah0.v.t(feed.getItemId())), null);
        j(context, menu, feed);
        r(context, menu, feed);
        boolean z16 = false;
        if (!feed.C0() && ((intent = context.getIntent()) == null || intent.getIntExtra("key_topic_type", 0) != 16)) {
            z16 = true;
        }
        if (z16) {
            menu.g(99, context.getString(R.string.gyz), md2.j4.f304079a.C(feed) ? R.raw.finder_live_dislike : R.raw.finder_feed_dislike_new);
        }
        if (!j42.w.i(feed)) {
            menu.g(101, context.getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
        n(context, feed, menu);
        e(context, feed, menu);
        f(context, feed, menu);
        fk2.n3.f230498a.b(menu);
    }

    public final void z(Context context, BaseFinderFeed feed, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        sf2.r1 r1Var = feed instanceof sf2.r1 ? (sf2.r1) feed : null;
        boolean z16 = false;
        if (r1Var != null && r1Var.L1()) {
            z16 = true;
        }
        if (z16) {
            if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_FINDER_BULLET_SWITCH_BOOLEAN, true)) {
                menu.g(301, context.getString(R.string.gyu), R.raw.bullet_screen_off_regular);
            } else {
                menu.g(302, context.getString(R.string.gyy), R.raw.bullet_screen_on_regular);
            }
        }
    }
}
