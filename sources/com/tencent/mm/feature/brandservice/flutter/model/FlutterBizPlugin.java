package com.tencent.mm.feature.brandservice.flutter.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import av.a2;
import b32.a1;
import bu0.x2;
import bv4.m;
import bv4.n0;
import cf1.a0;
import cf1.e0;
import cf1.x;
import com.google.android.gms.common.Scopes;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.AppMsgRelatedInfoUpdateEvent;
import com.tencent.mm.autogen.events.BizRecommandDeleteCardEvent;
import com.tencent.mm.autogen.events.BizRecommandMockCardEvent;
import com.tencent.mm.autogen.events.FinderLiveSwitchEvent;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.autogen.mmdata.rpt.BizPersonalCenterReportStruct;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.brandservice.ui.timeline.BizTimeLineNewMsgUI;
import com.tencent.mm.plugin.brandservice.ui.timeline.BizTimeLineSettingUI;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.pluginsdk.model.q;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.d2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f1;
import com.tencent.mm.storage.h1;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.u0;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.pigeon.biz.BizApi;
import com.tencent.pigeon.biz.BizCallbackApi;
import com.tencent.pigeon.biz.BizFinderPreloadPigeonInfo;
import com.tencent.pigeon.biz.BizInteractiveCallbackApi;
import com.tencent.pigeon.biz.BizInteractiveUserInfo;
import com.tencent.pigeon.biz.BizOpenMpAppUrlScene;
import com.tencent.pigeon.biz.BizPersonalCenterNativeToFlutterApi;
import com.tencent.pigeon.biz.PersonalCenterGroupInfo;
import com.tencent.pigeon.biz.PersonalCenterJumpInfo;
import com.tencent.pigeon.biz.PersonalCenterSingleTabInfo;
import com.tencent.pigeon.biz.PersonalCenterTabInfo;
import com.tencent.pigeon.biz_base.BizArticleInfo;
import com.tencent.pigeon.biz_base.BizBaseApi;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizChattingJumpInfo;
import com.tencent.pigeon.biz_base.BizEnterStatusInfo;
import com.tencent.pigeon.biz_base.BizFinderLiveInfo;
import com.tencent.pigeon.biz_base.BizFinderPigeonInfo;
import com.tencent.pigeon.biz_base.BizMinimizeInfo;
import com.tencent.pigeon.biz_base.BizNotifyTipsInfo;
import com.tencent.pigeon.biz_base.BizPerformanceReportEvent;
import com.tencent.pigeon.biz_base.BizProfileJumpInfo;
import com.tencent.pigeon.biz_base.BizRecFollowActionInfo;
import com.tencent.pigeon.biz_base.BizRect;
import com.tencent.pigeon.biz_base.ContactInfo;
import com.tencent.pigeon.biz_base.FinderPageJumpInfo;
import com.tencent.pigeon.biz_base.MiniProgramLaunchBundle;
import com.tencent.pigeon.biz_base.NativeBizCreationInfo;
import com.tencent.pigeon.biz_base.NetworkInfo;
import com.tencent.pigeon.biz_base.OpenFlowListParams;
import com.tencent.pigeon.biz_base.RecycleCardPigeon;
import com.tencent.pigeon.biz_base.WeApp_Data;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cv.l1;
import cv.m1;
import cv.s0;
import dl.cc;
import dz0.na;
import f74.k8;
import f74.u7;
import fv.r;
import g70.f;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.lw;
import gf5.mb0;
import gf5.nb0;
import gf5.vc0;
import gk1.c;
import gk1.e;
import gk1.i;
import gk1.j;
import gk1.n;
import gr.k;
import gv.i1;
import ht4.x0;
import ie0.a;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import j11.w0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import lk1.b;
import mh4.e2;
import mh4.l2;
import nt0.kc;
import nt0.w6;
import nt0.x1;
import nt0.x7;
import oh5.g;
import oh5.h;
import oq4.l;
import org.json.JSONException;
import ph5.c0;
import ph5.d0;
import ph5.q0;
import pp2.d6;
import pp2.f5;
import pv.b1;
import pv.c1;
import pv.c3;
import pv.e1;
import pv.f2;
import pv.i2;
import pv.j2;
import pv.n1;
import pv.n2;
import pv.p2;
import pv.q1;
import pv.r0;
import pv.r2;
import pv.s1;
import pv.t1;
import pv.t2;
import pv.v1;
import pv.v2;
import pv.w1;
import pv.y1;
import pv.z1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import rj1.f0;
import sb0.e3;
import sj1.u;
import tb0.v0;
import urgen.ur_2BA9.UR_882D;
import vj.i9;
import vj.r6;
import wq4.aj;
import wq4.al6;
import wq4.cj;
import wq4.du6;
import wq4.eg4;
import wq4.gx6;
import wq4.ll;
import wq4.rs;
import wq4.ss;
import wq4.v86;
import wq4.v95;
import wq4.yq0;
import yj1.z0;
import yt.h3;
import yt.k2;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/feature/brandservice/flutter/model/FlutterBizPlugin;", "Lcom/tencent/pigeon/biz_base/BizBaseApi;", "Lcom/tencent/pigeon/biz/BizApi;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lht4/x0;", "Landroidx/lifecycle/v;", "Lcom/tencent/mm/sdk/platformtools/i7;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterBizPlugin implements BizBaseApi, BizApi, FlutterPlugin, ActivityAware, x0, v, i7 {

    /* renamed from: e, reason: collision with root package name */
    public BizBaseCallbackApi f62145e;

    /* renamed from: f, reason: collision with root package name */
    public BizCallbackApi f62146f;

    /* renamed from: g, reason: collision with root package name */
    public BizPersonalCenterNativeToFlutterApi f62147g;

    /* renamed from: h, reason: collision with root package name */
    public BizPerformanceReportEvent f62148h;

    /* renamed from: i, reason: collision with root package name */
    public r0 f62149i;

    /* renamed from: m, reason: collision with root package name */
    public Activity f62150m;

    /* renamed from: q, reason: collision with root package name */
    public final IListener f62154q;

    /* renamed from: r, reason: collision with root package name */
    public final IListener f62155r;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f62156s;

    /* renamed from: t, reason: collision with root package name */
    public final f1 f62157t;

    /* renamed from: u, reason: collision with root package name */
    public final g f62158u;

    /* renamed from: v, reason: collision with root package name */
    public final g f62159v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f62160w;

    /* renamed from: x, reason: collision with root package name */
    public final IListener f62161x;

    /* renamed from: y, reason: collision with root package name */
    public final IListener f62162y;

    /* renamed from: d, reason: collision with root package name */
    public final String f62144d = "MicroMsg.FlutterBizPlugin";

    /* renamed from: n, reason: collision with root package name */
    public final int f62151n = hashCode();

    /* renamed from: o, reason: collision with root package name */
    public final int f62152o = 2;

    /* renamed from: p, reason: collision with root package name */
    public final int f62153p = 3;

    public FlutterBizPlugin() {
        final b0 b0Var = b0.f50648d;
        this.f62154q = new IListener<FinderLiveSwitchEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin$finderLiveSwitchEventListener$1
            {
                this.__eventId = -1537763836;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveSwitchEvent event = (FinderLiveSwitchEvent) iEvent;
                o.g(event, "event");
                cc ccVar = event.f51644g;
                if (ccVar.f212484a != 4) {
                    return false;
                }
                m2.j(this.f62166d.f62144d, "on FinderLiveSwitchEvent %s", ccVar.f212485b);
                ((t0) t0.f344539d).B(new s1(this.f62166d, event));
                return false;
            }
        };
        this.f62155r = new IListener<AppMsgRelatedInfoUpdateEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin$appMsgRelatedInfoUpdateEventListener$1
            {
                this.__eventId = -1315546616;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppMsgRelatedInfoUpdateEvent event = (AppMsgRelatedInfoUpdateEvent) iEvent;
                o.g(event, "event");
                if (l1.f206256a.a("notifyRelatedInfo") || l1.f206258c) {
                    return false;
                }
                FlutterBizPlugin flutterBizPlugin = this.f62163d;
                m2.j(flutterBizPlugin.f62144d, "AppMsgRelatedInfoUpdateEvent scene %d", Integer.valueOf(event.f51335g.f212455a));
                ah0.v.V(new b1(flutterBizPlugin));
                return false;
            }
        };
        this.f62156s = new IListener<FollowUserEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin$finderFollowUserEventIListener$1
            {
                this.__eventId = 398763182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FollowUserEvent event = (FollowUserEvent) iEvent;
                o.g(event, "event");
                if (l1.f206256a.a("notifyFinderInfo") || l1.f206258c) {
                    return false;
                }
                FlutterBizPlugin flutterBizPlugin = this.f62165d;
                m2.j(flutterBizPlugin.f62144d, "FollowUserEvent scene %d", Integer.valueOf(event.f51691g.f214636b));
                ah0.v.V(new q1(flutterBizPlugin));
                return false;
            }
        };
        this.f62157t = new r2(this);
        this.f62158u = h.a(new i2(this));
        this.f62159v = h.a(new j2(this));
        this.f62161x = new IListener<BizRecommandMockCardEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin$mockRecCanvasEventListener$1
            {
                this.__eventId = 1574198507;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BizRecommandMockCardEvent event = (BizRecommandMockCardEvent) iEvent;
                o.g(event, "event");
                String frameSetName = event.f51357g.f212358a;
                o.f(frameSetName, "frameSetName");
                if (frameSetName.length() > 0) {
                    String frameSetData = event.f51357g.f212359b;
                    o.f(frameSetData, "frameSetData");
                    if (frameSetData.length() > 0) {
                        String str = this.f62167d.f62144d;
                        String str2 = event.f51357g.f212358a;
                        ((t0) t0.f344539d).B(new pv.m2(event, this.f62167d));
                    }
                }
                return false;
            }
        };
        this.f62162y = new IListener<BizRecommandDeleteCardEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin$deleteRecBrandCardListener$1
            {
                this.__eventId = 2147178282;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BizRecommandDeleteCardEvent event = (BizRecommandDeleteCardEvent) iEvent;
                o.g(event, "event");
                String str = event.f51356g.f212268a;
                o.d(str);
                if (str.length() > 0) {
                    m2.j(this.f62164d.f62144d, "deleteRecBrandCard,cardId:".concat(str), null);
                    ((t0) t0.f344539d).B(new e1(this.f62164d, str));
                }
                return true;
            }
        };
    }

    public final BizFinderLiveInfo a(cj cjVar) {
        String str = cjVar.f396447d;
        String str2 = cjVar.f396448e;
        Long lValueOf = Long.valueOf(cjVar.f396449f);
        String str3 = cjVar.f396450g;
        Long lValueOf2 = Long.valueOf(cjVar.f396451h);
        String str4 = cjVar.f396452i;
        Boolean boolValueOf = Boolean.valueOf(cjVar.f396453m);
        du6 du6Var = cjVar.f396454n;
        return new BizFinderLiveInfo(str, str2, lValueOf, str3, lValueOf2, str4, boolValueOf, null, null, du6Var != null ? new WeApp_Data(du6Var.f397646d, Long.valueOf(du6Var.f397647e), du6Var.f397648f.g(), du6Var.f397649g) : null, null, null, null, null, null, 32128, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void addToGeneralPreload(String url, long j16, long j17, long j18) {
        o.g(url, "url");
        ((f0) ((u) j1.s(u.class))).b(url, (int) j16, (int) j17, (int) j18, new Object[0]);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void addToPreload(String url, long j16, long j17, String str) {
        o.g(url, "url");
        ((f0) ((u) j1.s(u.class))).c(url, (int) j16, (int) j17, str, new Object[0]);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void createMagicAdBrandService(long j16) {
        ((i1) ((fv.v) n0.c(fv.v.class))).ga((int) j16);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void createMagicBrandService(long j16) {
        ((i1) ((r) n0.c(r.class))).ga((int) j16);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean deleteByMsgId(long j16) {
        ((t0) t0.f344539d).h(new c1(this, j16), "FlutterBizThread");
        return true;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean deleteByTalker(String userName) {
        o.g(userName, "userName");
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(userName, true);
        vj.o oVarG1 = x2.Ka().g1(userName);
        m2.j(this.f62144d, "deleteByTalker, username = ".concat(userName), null);
        r6 r6Var = (r6) n0.c(r6.class);
        Activity activity = this.f62150m;
        ((f7) r6Var).getClass();
        u0.a(oVarG1, activity, d3VarN, false, 0);
        return true;
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void didSelectPersonalTab(long j16, long j17) {
        e eVar = e.f247856d;
        e eVar2 = e.f247856d;
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        int i16 = (int) j16;
        int i17 = (int) j17;
        BizCallbackApi bizCallbackApi = this.f62146f;
        eVar2.getClass();
        LinkedList linkedList = eVar2.f247858b;
        if (linkedList == null) {
            o.o("cellGroupList");
            throw null;
        }
        Object element = ((rs) linkedList.get(i16)).f409247d.get(i17);
        BizPersonalCenterReportStruct bizPersonalCenterReportStruct = new BizPersonalCenterReportStruct();
        bizPersonalCenterReportStruct.f52705d = 1L;
        ss ssVar = (ss) element;
        bizPersonalCenterReportStruct.f52706e = ssVar.f410139e;
        bizPersonalCenterReportStruct.f52707f = bizPersonalCenterReportStruct.f52712k;
        bizPersonalCenterReportStruct.k();
        int i18 = ssVar.f410138d;
        j[] jVarArr = j.f247866d;
        if (i18 == 2) {
            o.f(element, "element");
            ss ssVar2 = (ss) element;
            m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "jump2Web", null);
            if (x8.K0(ssVar2.f410140f)) {
                m2.e("MicroMsg.BizFlutterPersonalCenterMgr", "gotoWebView url is null!", null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", ssVar2.f410140f);
            intent.putExtra("KRightBtn", !ssVar2.f410144m);
            l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (i18 == 3) {
            o.f(element, "element");
            ss ssVar3 = (ss) element;
            m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "jump2Wxa", null);
            if (ssVar3.f410145n == null) {
                m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "cellInfo.weapp_info == null", null);
                return;
            }
            w0 w0Var = new w0();
            ll llVar = ssVar3.f410145n;
            String str = llVar.f404191d;
            w0Var.f275952b = str;
            w0Var.f275950a = llVar.f404192e;
            w0Var.f275960f = llVar.f404193f;
            w0Var.f275956d = llVar.f404198n;
            w0Var.f275954c = llVar.f404195h;
            w0Var.f275968l = llVar.f404196i;
            int i19 = llVar.f404194g;
            if (i19 == 0) {
                i19 = com.tencent.mm.plugin.appbrand.ad.jsapi.e.CTRL_INDEX;
            }
            w0Var.f275967k = i19;
            AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            w0Var.f275975s = appBrandLaunchReferrer;
            appBrandLaunchReferrer.f72895e = str;
            com.tencent.mm.protobuf.g gVar = llVar.f404197m;
            appBrandLaunchReferrer.f72896f = gVar != null ? gVar.toString() : null;
            m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "WeAppOpenBundle init, appid = " + w0Var.f275952b + ", username = " + w0Var.f275950a + ", enterPath = " + w0Var.f275960f + ", versionType = " + w0Var.f275954c, null);
            ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
            return;
        }
        if (i18 == 1) {
            int i26 = ssVar.f410139e;
            i[] iVarArr = i.f247865d;
            if (i26 == 1) {
                m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "jump2MyBiz", null);
                if (cv.w0.f206343a.a()) {
                    ((a2) ((h3) n0.c(h3.class))).getClass();
                    kotlinx.coroutines.l.d(y0.b(), null, null, new av.s1(context, null), 3, null);
                    return;
                } else {
                    Intent intent2 = new Intent();
                    intent2.addFlags(67108864);
                    intent2.putExtra("biz_time_line_line_session_id", eVar2.f247857a);
                    l.u(context, ".ui.conversation.NewBizConversationUI", intent2, null);
                    return;
                }
            }
            if (i26 == 2) {
                o.f(element, "element");
                m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "jump2RecentRead", null);
                Intent intent3 = new Intent();
                intent3.addFlags(67108864);
                intent3.putExtra("biz_time_line_line_session_id", eVar2.f247857a);
                l.j(context, "brandservice", ".ui.personalcenter.recentread.BizPCRecentReadUI", intent3, null);
                return;
            }
            if (i26 != 6) {
                if (i26 == 7) {
                    m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "jump2Setting", null);
                    if (context instanceof MMActivity) {
                        l.w((MMActivity) context, "com.tencent.mm.plugin.brandservice.ui.timeline.BizTimeLineSettingUI", new Intent(context, (Class<?>) BizTimeLineSettingUI.class), eVar2.f247859c, new c(eVar2, bizCallbackApi));
                        return;
                    }
                    return;
                }
                return;
            }
            m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "jump2Notification", null);
            if (n.f247871a.e()) {
                ((a2) ((h3) n0.c(h3.class))).ya(context, 1);
                return;
            }
            Intent intent4 = new Intent(context, (Class<?>) BizTimeLineNewMsgUI.class);
            intent4.putExtra("biz_time_line_line_enter_scene", 2);
            intent4.putExtra("biz_time_line_line_session_id", eVar2.f247857a);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent4);
            Collections.reverse(arrayList);
            Context context2 = context;
            a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/personalcenter/BizFlutterPersonalCenterMgr", "jump2Notification", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            a.f(context2, "com/tencent/mm/plugin/brandservice/ui/personalcenter/BizFlutterPersonalCenterMgr", "jump2Notification", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void doSearch() {
        cv.w0 w0Var = cv.w0.f206343a;
        Context context = a3.f181960a;
        if (!o1.g(0)) {
            m2.e("MicroMsg.BizFlutterHelper", "fts h5 template not avail", null);
            return;
        }
        boolean zAa = ((sb0.a2) ((v0) n0.c(v0.class))).aa(11, 2);
        ((e3) ((tb0.u0) n0.c(tb0.u0.class))).getClass();
        Intent intentA = l2.a();
        intentA.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getString(R.string.f48019fh4));
        intentA.putExtra("searchbar_tips", context.getString(R.string.f48019fh4));
        intentA.putExtra("KRightBtn", true);
        intentA.putExtra("ftsneedkeyboard", !zAa);
        intentA.putExtra("publishIdPrefix", "bs");
        intentA.putExtra("ftsType", 2);
        intentA.putExtra("ftsbizscene", 11);
        ((e3) ((tb0.u0) n0.c(tb0.u0.class))).getClass();
        Map mapB = l2.b(11, true, 2);
        tb0.u0 u0Var = (tb0.u0) n0.c(tb0.u0.class);
        HashMap map = (HashMap) mapB;
        int iD1 = x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        ((e3) u0Var).getClass();
        String strF = l2.f(iD1);
        map.put("sessionId", strF);
        intentA.putExtra("sessionId", strF);
        ((e3) ((tb0.u0) n0.c(tb0.u0.class))).getClass();
        intentA.putExtra("rawUrl", l2.e(mapB, 0));
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("key_preload_biz", 4);
        intentA.addFlags(67108864);
        ((sb0.a2) ((v0) n0.c(v0.class))).getClass();
        String strOptString = mh4.i2.d("entranceWording").optString("bizAccountTopSearch");
        if (!TextUtils.isEmpty(strOptString)) {
            intentA.putExtra("key_search_input_hint", strOptString);
        }
        intentA.putExtra("KOpenArticleSceneFromScene", 90);
        l.z(context, intentA, null);
        e2.a(11, strF, strF, false, "", 2, "", false, "");
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public boolean draftExist(long j16) {
        e eVar = e.f247856d;
        return e.f247856d.a((int) j16);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void fetchContactsCreateTimeIfNeed(di5.l callback) {
        o.g(callback, "callback");
        ah0.v.J(null, pv.o1.f330951d);
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(oh5.f0.f319900a)));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void followBizContact(BizRecFollowActionInfo info, di5.l callback) {
        o.g(info, "info");
        o.g(callback, "callback");
        cv.w0 w0Var = cv.w0.f206343a;
        t1 t1Var = new t1(callback);
        Context context = a3.f181960a;
        k kVar = (k) n0.c(k.class);
        cv.r0 r0Var = new cv.r0(t1Var);
        ((fr.a) kVar).getClass();
        xp4.a aVar = new xp4.a(context, r0Var);
        LinkedList linkedList = new LinkedList();
        linkedList.add(261);
        al6 al6Var = new al6();
        String articleUrl = info.getArticleUrl();
        al6Var.f394886e = articleUrl;
        if (((f0) ((u) j1.s(u.class))).n(info.getArticleUrl())) {
            try {
                al6Var.f394887f = x8.O(Uri.parse(articleUrl).getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 10000);
            } catch (Exception unused) {
            }
        }
        aVar.F = al6Var;
        aVar.b(info.getUsername(), linkedList, false, "");
        g0.INSTANCE.c(10298, info.getUsername(), Long.valueOf(info.getScene()));
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            m2.j(this.f62144d, "onNotifyChange obj not String event:%d stg:%s obj:%s", Integer.valueOf(i16), y0Var, obj);
        } else {
            if (l1.f206256a.a("notifyInfo") || l1.f206258c) {
                return;
            }
            h0 h0Var = new h0();
            h0Var.f292782d = obj;
            ah0.v.V(new t2(this, h0Var));
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public BizEnterStatusInfo getBizEnterStatusInfo() {
        BizEnterStatusInfo bizEnterStatusInfo = m1.f206275a;
        m1.f206275a = null;
        m1.f206276b = false;
        return bizEnterStatusInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getBizFinderLivesInfo(boolean r14, di5.l r15) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin.getBizFinderLivesInfo(boolean, di5.l):void");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public String getBizImgCacheDirectory() {
        String str = (String) ((oh5.n) this.f62158u).getValue();
        o.f(str, "<get-imgCacheDirectory>(...)");
        return str;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public String getBizImgPreviewDirectory() {
        String str = (String) ((oh5.n) this.f62159v).getValue();
        o.f(str, "<get-imgPreviewCacheDirectory>(...)");
        return str;
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void getBizPOIInfo(di5.l callback) {
        o.g(callback, "callback");
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        ((f) jVar).getClass();
        boolean zD = pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", true);
        String str = this.f62144d;
        if (!zD) {
            m2.j(str, "getBizPOIInfo no system permission", null);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
            return;
        }
        if (((yt4.e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439607r)) {
            kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new pv.u1(this, callback, null), 2, null);
        } else {
            m2.j(str, "getBizPOIInfo no business permission", null);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public String getCdnUrlList() {
        String strA = vj.c.a();
        o.f(strA, "getCdnUrlList(...)");
        return strA;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public ContactInfo getContactInfo(String userName) {
        o.g(userName, "userName");
        return cv.w0.f206343a.f(userName);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getContactInfoBatch(List userNames, di5.l callback) {
        o.g(userNames, "userNames");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new v1(callback, userNames));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getContactInfoOrSync(String username, di5.l callback) {
        o.g(username, "username");
        o.g(callback, "callback");
        cv.w0 w0Var = cv.w0.f206343a;
        w1 w1Var = new w1(callback);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(username, true);
        if (d3VarN != null && !x8.K0(d3VarN.S0())) {
            ((o53.a) ((p53.u0) n0.c(p53.u0.class))).getClass();
            w1Var.invoke(new ContactInfo(username, x1.c(username), Boolean.valueOf(d3VarN.u2()), Boolean.valueOf(d3VarN.z2())));
        } else {
            ((w6) x7.a()).a(username, "", new s0(username, w1Var));
        }
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public String getCurrentClientVersion() {
        String CLIENT_VERSION = z.f182622g;
        o.f(CLIENT_VERSION, "CLIENT_VERSION");
        return CLIENT_VERSION;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getMassSendData(long j16, boolean z16, boolean z17, di5.l callback) {
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new pv.x1(callback, j16, z16, z17));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public NativeBizCreationInfo getNativeBizCreationInfo() {
        return new NativeBizCreationInfo(null, null, 3, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getNetWorkInfo(di5.l result) {
        o.g(result, "result");
        Result.Companion companion = Result.INSTANCE;
        String strC = w4.c(a3.f181960a);
        int iFa = ((d63.n) ((c63.f) n0.c(c63.f.class))).fa();
        Boolean boolValueOf = Boolean.valueOf(iFa == 3 || iFa == 4 || iFa == 5);
        Object objM = j1.u().d().m(y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, Boolean.FALSE);
        o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        result.invoke(Result.m310boximpl(Result.m311constructorimpl(new NetworkInfo(strC, boolValueOf, (Boolean) objM))));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public BizNotifyTipsInfo getNotifyTipsInfo() {
        return cv.w0.f206343a.e();
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getOftenReadAccountInfo(String userName, di5.l callback) {
        o.g(userName, "userName");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new y1(callback, userName));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getOftenReadAccountInfoBatch(List userNames, di5.l callback) {
        o.g(userNames, "userNames");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new z1(callback, userNames));
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public PersonalCenterTabInfo getPersonalCenterCellList() {
        String h5_url;
        e eVar = e.f247856d;
        e eVar2 = e.f247856d;
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        eVar2.getClass();
        LinkedList linkedList = n.f247871a.c().f397390f;
        o.d(linkedList);
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            rs rsVar = (rs) it.next();
            LinkedList cell_list = rsVar.f409247d;
            o.f(cell_list, "cell_list");
            ArrayList arrayList = new ArrayList();
            for (Object obj : cell_list) {
                int i16 = ((ss) obj).f410138d;
                j[] jVarArr = j.f247866d;
                if (i16 == 1 || i16 == 2 || i16 == 3) {
                    arrayList.add(obj);
                }
            }
            rsVar.f409247d = new LinkedList(arrayList);
        }
        String str = z.f182616a;
        Iterator it5 = linkedList.iterator();
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        while (it5.hasNext()) {
            LinkedList cell_list2 = ((rs) it5.next()).f409247d;
            o.f(cell_list2, "cell_list");
            Iterator it6 = cell_list2.iterator();
            while (it6.hasNext()) {
                int i17 = ((ss) it6.next()).f410139e;
                i[] iVarArr = i.f247865d;
                if (i17 == 1) {
                    z16 = true;
                } else if (i17 == 6) {
                    z17 = true;
                } else if (i17 == 7) {
                    z18 = true;
                }
            }
        }
        m2.j("MicroMsg.BizFlutterPersonalCenterMgr", "myMessageOk = " + z16 + ", notificationOk = " + z17 + ", settingOk = " + z18, null);
        if ((z16 && z17 && z18) ? false : true) {
            BizPersonalCenterReportStruct bizPersonalCenterReportStruct = new BizPersonalCenterReportStruct();
            bizPersonalCenterReportStruct.f52705d = 102L;
            bizPersonalCenterReportStruct.k();
            m2.s("MicroMsg.BizFlutterPersonalCenterMgr", "triggerRedLine!", null);
            rs rsVar2 = new rs();
            LinkedList linkedList2 = rsVar2.f409247d;
            ss ssVar = new ss();
            i[] iVarArr2 = i.f247865d;
            ssVar.f410139e = 1;
            ssVar.f410143i = context.getResources().getString(R.string.alp);
            j[] jVarArr2 = j.f247866d;
            ssVar.f410138d = 1;
            linkedList2.add(ssVar);
            rs rsVar3 = new rs();
            LinkedList linkedList3 = rsVar3.f409247d;
            ss ssVar2 = new ss();
            ssVar2.f410139e = 6;
            ssVar2.f410143i = context.getResources().getString(R.string.alr);
            ssVar2.f410138d = 1;
            linkedList3.add(ssVar2);
            LinkedList linkedList4 = rsVar3.f409247d;
            ss ssVar3 = new ss();
            ssVar3.f410139e = 7;
            ssVar3.f410143i = context.getResources().getString(R.string.alt);
            ssVar3.f410138d = 1;
            linkedList4.add(ssVar3);
            LinkedList linkedList5 = new LinkedList();
            linkedList5.add(rsVar2);
            linkedList5.add(rsVar3);
            linkedList = linkedList5;
        } else {
            BizPersonalCenterReportStruct bizPersonalCenterReportStruct2 = new BizPersonalCenterReportStruct();
            bizPersonalCenterReportStruct2.f52705d = 101L;
            bizPersonalCenterReportStruct2.k();
        }
        eVar2.f247858b = linkedList;
        ArrayList arrayList2 = new ArrayList();
        LinkedList linkedList6 = eVar2.f247858b;
        if (linkedList6 == null) {
            o.o("cellGroupList");
            throw null;
        }
        Iterator it7 = linkedList6.iterator();
        while (it7.hasNext()) {
            rs rsVar4 = (rs) it7.next();
            LinkedList cell_list3 = rsVar4.f409247d;
            o.f(cell_list3, "cell_list");
            if (!cell_list3.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                LinkedList<ss> cell_list4 = rsVar4.f409247d;
                o.f(cell_list4, "cell_list");
                for (ss ssVar4 : cell_list4) {
                    int i18 = ssVar4.f410138d;
                    j[] jVarArr3 = j.f247866d;
                    if (i18 == 2) {
                        h5_url = ssVar4.f410140f;
                        o.f(h5_url, "h5_url");
                    } else {
                        h5_url = "";
                    }
                    PersonalCenterSingleTabInfo.Companion companion = PersonalCenterSingleTabInfo.INSTANCE;
                    Object[] objArr = new Object[4];
                    objArr[0] = ssVar4.f410143i;
                    int i19 = ssVar4.f410139e;
                    i[] iVarArr3 = i.f247865d;
                    objArr[1] = Boolean.valueOf(i19 == 7);
                    objArr[2] = Integer.valueOf(ssVar4.f410139e);
                    objArr[3] = h5_url;
                    arrayList3.add(companion.fromList(c0.k(objArr)));
                }
                arrayList2.add(PersonalCenterGroupInfo.INSTANCE.fromList(ph5.b0.c(arrayList3)));
            }
        }
        PersonalCenterTabInfo.Companion companion2 = PersonalCenterTabInfo.INSTANCE;
        Object[] objArr2 = new Object[2];
        objArr2[0] = arrayList2;
        objArr2[1] = Boolean.valueOf(n.f247871a.c().f397394m == 1);
        return companion2.fromList(c0.i(objArr2));
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void getPlayStatusReportInfo(String tid, String streamUrl, di5.l callback) {
        o.g(tid, "tid");
        o.g(streamUrl, "streamUrl");
        o.g(callback, "callback");
        Result.Companion companion = Result.INSTANCE;
        Map map = pv.g.f330874a;
        HashMap map2 = (HashMap) pv.g.f330874a;
        if (!map2.containsKey(tid)) {
            map2.put(tid, new HashMap());
        }
        Map map3 = (Map) map2.get(tid);
        if (map3 != null) {
            ((v52.x2) ((zb5.h0) n0.c(zb5.h0.class))).getClass();
            String strD = vi0.g0.f381988a.d(streamUrl);
            if (strD != null) {
                map3.put("streamid", strD);
            }
        }
        Object obj = (Map) map2.get(tid);
        if (obj == null) {
            obj = q0.f327432d;
        }
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(obj)));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getRecycleCardList(long j16, di5.l callback) {
        o.g(callback, "callback");
        Result.Companion companion = Result.INSTANCE;
        ArrayList arrayList = new ArrayList();
        LinkedList<v95> linkedListA = b.a(j16);
        ArrayList arrayList2 = new ArrayList(d0.q(linkedListA, 10));
        for (v95 v95Var : linkedListA) {
            arrayList2.add(new RecycleCardPigeon(v95Var.f412358d, Long.valueOf(v95Var.f412359e), Long.valueOf(v95Var.f412360f), v95Var.f412361g, v95Var.f412362h));
        }
        arrayList.addAll(arrayList2);
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void getSessionJumpPaths(long j16, di5.l callback) {
        o.g(callback, "callback");
        cv.w0 w0Var = cv.w0.f206343a;
        if (cv.w0.f206354l <= 0) {
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl("")));
            return;
        }
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        final int i16 = (int) j16;
        final pv.a2 a2Var = new pv.a2(this, callback);
        final kq1.a aVar = (kq1.a) vVar;
        if (aVar.Ta()) {
            m2.j("Amoeba.DataReportService", "[obtainPagePaths]", null);
            zr1.i.b(new Runnable() { // from class: kq1.a$$h
                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    List list = aVar.f293567m.f447002z;
                    if (list == null) {
                        string = null;
                    } else if (((ArrayList) list).size() <= 0) {
                        string = null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        int size = ((ArrayList) list).size();
                        while (true) {
                            size--;
                            if (size < 0) {
                                break;
                            } else {
                                arrayList.add((String) ((ArrayList) list).get(size));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int i17 = 0;
                        while (true) {
                            string = "";
                            if (i17 >= i16) {
                                break;
                            }
                            if (arrayList.size() > i17) {
                                arrayList2.add((String) arrayList.get(i17));
                            } else {
                                arrayList2.add("");
                            }
                            i17++;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList2.size();
                        while (true) {
                            size2--;
                            if (size2 < 0) {
                                break;
                            } else {
                                arrayList3.add((String) arrayList2.get(size2));
                            }
                        }
                        StringBuilder sb6 = new StringBuilder();
                        if (arrayList3.size() > 0) {
                            for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                                sb6.append((String) arrayList3.get(i18));
                                if (i18 != arrayList3.size() - 1) {
                                    sb6.append("&");
                                }
                            }
                        }
                        if (!ym5.l.c(sb6.toString().replace("&", ""), "")) {
                            string = sb6.toString();
                        }
                    }
                    if (ym5.l.e(string)) {
                        return;
                    }
                    a2Var.a(string);
                }
            });
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public long getUnReadCount() {
        long j16;
        h1 h1VarRa = x2.Ra();
        synchronized (h1VarRa) {
            j16 = h1VarRa.f183426h;
        }
        return x2.Ra().G1(j16 << 32);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void gotoBizAudioPlayerWithUrls(List urls, long j16, long j17, di5.l callback) {
        o.g(urls, "urls");
        o.g(callback, "callback");
        ArrayList arrayList = new ArrayList();
        Iterator it = urls.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            lw lwVar = new lw();
            lwVar.j(str);
            fz fzVar = new fz();
            fzVar.A(2);
            fzVar.p(lwVar);
            arrayList.add(fzVar);
        }
        vc0 vc0Var = vc0.TingScene_UnDefined;
        int i16 = 0;
        x74.e eVar = new x74.e(null, 0, 1210, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388601, null);
        eVar.f421313s.f421319b = true;
        a0 a0Var = (a0) ((e0) ((k2) n0.c(k2.class))).fa();
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            kb0 kb0Var = new kb0();
            kb0Var.j((fz) next);
            kb0Var.g("ting_" + i16);
            arrayList2.add(kb0Var);
            i16 = i17;
        }
        jx jxVar = new jx();
        jxVar.j("1018");
        jxVar.k(2);
        jxVar.m(16);
        nb0 nb0Var = new nb0();
        mb0 mb0Var = new mb0();
        mb0Var.f242294e.addAll(arrayList);
        mb0Var.f242295f[2] = true;
        nb0Var.f242728o = mb0Var;
        nb0Var.D[9] = true;
        UR_882D.UR_57FF(((do5.i) if1.h.f269747a.b()).getCppPointer());
        if (ph5.n0.X(arrayList2) != null) {
            ((e0) ((k2) n0.c(k2.class))).Ba((kb0) ph5.n0.V(arrayList2), arrayList2, jxVar, nb0Var, eVar);
        } else {
            m2.j("MicroMsg.BizAudioRouter", "playAndOpenFocusUpdateWithContexts fail: tingItemList.first is empty!", null);
        }
        kotlinx.coroutines.l.d(a0Var, null, null, new x(a0Var, "1018", nb0Var, null), 3, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoBizTestUI() {
        Activity activity;
        if (!xi1.a0.f423968a.a() || (activity = this.f62150m) == null) {
            return;
        }
        l.h(activity, "brandservice", ".ui.timeline.BizTestUI");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoChattingUI(BizChattingJumpInfo jumpInfo) {
        o.g(jumpInfo, "jumpInfo");
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        boolean z16 = jumpInfo.getUserName().length() == 0;
        String str = this.f62144d;
        if (z16) {
            m2.e(str, "userName should not be null", null);
            return;
        }
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(jumpInfo.getUserName());
        if (p3VarP == null) {
            m2.e(str, "conversation is null. username: %s", jumpInfo.getUserName());
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", jumpInfo.getUserName());
        intent.putExtra("finish_direct", true);
        intent.putExtra("biz_click_item_unread_count", p3VarP != null ? p3VarP.g1() : 0);
        Long clickPos = jumpInfo.getClickPos();
        intent.putExtra("biz_click_item_position", (clickPos != null ? clickPos.longValue() : 0L) + 1);
        intent.putExtra("KOpenArticleSceneFromScene", jumpInfo.getChattingSubScene());
        Long openChattingFromScene = jumpInfo.getOpenChattingFromScene();
        intent.putExtra("specific_chat_from_scene", openChattingFromScene != null ? (int) openChattingFromScene.longValue() : 0);
        l.u(context, ".ui.chatting.ChattingUI", intent, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gotoFinder(com.tencent.pigeon.biz_base.BizFinderJumpInfo r22) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin.gotoFinder(com.tencent.pigeon.biz_base.BizFinderJumpInfo):void");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoFinderPaywall(FinderPageJumpInfo jumpInfo) {
        o.g(jumpInfo, "jumpInfo");
        Intent intent = new Intent();
        intent.putExtra("key_member_inlet_source", 18);
        if (jumpInfo.getFinderUsername() != null) {
            ((f5) n0.c(f5.class)).getClass();
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            String finderUsername = jumpInfo.getFinderUsername();
            o.d(finderUsername);
            ((j0) ((na) n0.c(na.class))).Sf(context, intent, finderUsername, 26, 2);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoFinderProfile(FinderPageJumpInfo jumpInfo) {
        o.g(jumpInfo, "jumpInfo");
        if (jumpInfo.getFinderUsername() == null) {
            return;
        }
        Intent intent = new Intent();
        String finderUsername = jumpInfo.getFinderUsername();
        o.d(finderUsername);
        intent.putExtra("finder_username", finderUsername);
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        a1Var.t(context, intent);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoOldList(long j16, long j17) {
        cv.w0 w0Var = cv.w0.f206343a;
        if (!((Boolean) ((oh5.n) cv.w0.f206345c).getValue()).booleanValue()) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            intent.putExtra("biz_from_scene", 2);
            intent.putExtra("biz_time_line_line_session_id", (int) j16);
            intent.putExtra("biz_enter_source", (int) j17);
            Context context = this.f62150m;
            if (context == null) {
                context = a3.f181960a;
            }
            l.u(context, ".ui.conversation.NewBizConversationUI", intent, null);
            return;
        }
        Intent intent2 = new Intent();
        intent2.addFlags(67108864);
        intent2.putExtra("biz_from_scene", 2);
        intent2.putExtra("biz_time_line_line_session_id", j16);
        intent2.putExtra("biz_enter_source", j17);
        Context context2 = this.f62150m;
        if (context2 != null && (context2 instanceof MMActivity)) {
            l.w((MMActivity) context2, "com.tencent.mm.plugin.brandservice.ui.personalcenter.BizPersonalCenterActivity", intent2, this.f62151n, new f2(this));
        } else {
            if (context2 == null) {
                context2 = a3.f181960a;
            }
            l.j(context2, "brandservice", ".ui.personalcenter.BizPersonalCenterActivity", intent2, null);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoProfile(BizProfileJumpInfo info) {
        o.g(info, "info");
        Intent intent = new Intent();
        Long enterTarget = info.getEnterTarget();
        boolean z16 = true;
        if ((enterTarget != null ? enterTarget.longValue() : 0L) == 1) {
            intent.putExtra("biz_profile_tab_type", 1);
        }
        intent.putExtra("Contact_User", info.getUserName());
        Long addContactScene = info.getAddContactScene();
        intent.putExtra("Contact_Scene", addContactScene != null ? (int) addContactScene.longValue() : 0);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("key_extra_info", info.getBizFinderExtraData());
        Long openArticleFromScene = info.getOpenArticleFromScene();
        intent.putExtra("KOpenArticleSceneFromScene", openArticleFromScene != null ? (int) openArticleFromScene.longValue() : 0);
        intent.putExtra("url", info.getArticleUrl());
        intent.putExtra("biz_from_scene", info.getBizFromScene());
        String userName = info.getUserName();
        if (userName != null && !wk5.n0.K(userName)) {
            z16 = false;
        }
        if (!z16) {
            ((u1) ((i3) j1.s(i3.class))).ga().d0(info.getUserName());
        }
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void gotoSettingUI() {
        m2.j(this.f62144d, "gotoSettingUI", null);
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        Intent intent = new Intent(context, (Class<?>) BizTimeLineSettingUI.class);
        Activity activity = this.f62150m;
        if (activity != null && (activity instanceof MMActivity)) {
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            l.w((MMActivity) activity, "com.tencent.mm.plugin.brandservice.ui.timeline.BizTimeLineSettingUI", intent, this.f62151n, new pv.h2(this));
        } else if (context != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.d(context, arrayList.toArray(), "com/tencent/mm/feature/brandservice/flutter/model/FlutterBizPlugin", "gotoSettingUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            a.f(context, "com/tencent/mm/feature/brandservice/flutter/model/FlutterBizPlugin", "gotoSettingUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoTingWithUrls(List urls, long j16, long j17) {
        o.g(urls, "urls");
        ArrayList arrayList = new ArrayList();
        Iterator it = urls.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            lw lwVar = new lw();
            lwVar.j(str);
            fz fzVar = new fz();
            fzVar.A(2);
            fzVar.p(lwVar);
            arrayList.add(fzVar);
        }
        vc0 vc0Var = vc0.TingScene_UnDefined;
        x74.e eVar = new x74.e(null, 0, 1210, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388601, null);
        eVar.f421313s.f421319b = true;
        ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).G(eVar, arrayList);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean hasMinimizeArticle(String url) {
        String strA;
        o.g(url, "url");
        if (!((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).da()) {
            return false;
        }
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        xi1.b0 b0VarA = xi1.a.f423967a.a(url);
        if (b0VarA != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(b0VarA.f423980c);
            sb6.append(b0VarA.f423978a);
            sb6.append(b0VarA.f423979b);
            strA = z2.a(sb6.toString());
            o.f(strA, "getMD5String(...)");
        } else {
            strA = "";
        }
        multiTaskInfo.field_id = strA;
        multiTaskInfo.field_type = 26;
        return ((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean hasMinimizeFinder(String finderObjectId) {
        o.g(finderObjectId, "finderObjectId");
        if (!((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).da()) {
            return false;
        }
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = finderObjectId;
        multiTaskInfo.field_type = 22;
        return ((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean isFinderContactFollow(String finderUsername) {
        o.g(finderUsername, "finderUsername");
        ((u12.h) ((m00.g0) n0.c(m00.g0.class))).getClass();
        b32.s1 s1VarB = b32.h.f11556a.b(finderUsername);
        return !((s1VarB == null || s1VarB.field_follow_Flag == b32.s1.G2) ? false : true);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean isLiveBarItemExposured(String userName, String finderId) {
        o.g(userName, "userName");
        o.g(finderId, "finderId");
        return com.tencent.mm.pluginsdk.model.z.f179182a.l(userName, finderId);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public long isOpenK1kLocation() {
        return ((yt4.e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439607r) ? 1L : 0L;
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public long isOpenSystemLocation() {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        ((f) jVar).getClass();
        return pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", true) ? 1L : 0L;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean isPaid(String url) {
        o.g(url, "url");
        return bk1.a.f16586a.b(url);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void launchBizFinderFeed(BizFinderPigeonInfo info) {
        long jY;
        int i16;
        o.g(info, "info");
        Intent intent = new Intent();
        String objectId = info.getObjectId();
        if (objectId == null || objectId.length() == 0) {
            jY = 0;
        } else {
            jY = ah0.v.Y(info.getObjectId());
            intent.putExtra("feed_object_id", jY);
        }
        if (jY == 0) {
            intent.putExtra("feedID", info.getExportId());
        }
        intent.putExtra("nonceID", info.getNonceId());
        intent.putExtra("key_session_id", info.getFromSessionIdInfo());
        intent.putExtra("from_user", info.getEncryptUsername());
        intent.putExtra("allow_pull_top", true);
        intent.putExtra("key_extra_info", info.getReportInfo());
        Long currentPlayMs = info.getCurrentPlayMs();
        if ((currentPlayMs != null ? currentPlayMs.longValue() : -1L) >= 0) {
            intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", info.getCurrentPlayMs());
        }
        ((dz0.w6) ((f5) n0.c(f5.class))).getClass();
        if (v52.p3.f378610a.e()) {
            intent.putExtra("key_enable_mixed_timeline_with_liveroom", true);
        }
        Long bizFromScene = info.getBizFromScene();
        if (bizFromScene != null && ((int) bizFromScene.longValue()) == 1) {
            intent.putExtra("key_reuqest_scene", 55);
            i16 = 40;
        } else {
            Long bizFromScene2 = info.getBizFromScene();
            if (bizFromScene2 != null && ((int) bizFromScene2.longValue()) == 2) {
                intent.putExtra("key_reuqest_scene", 37);
            } else {
                intent.putExtra("key_reuqest_scene", 27);
            }
            i16 = 2;
        }
        if (((f5) n0.c(f5.class)) != null) {
            a1 a1Var = a1.f11528a;
            Context context = this.f62150m;
            if (context == null) {
                context = a3.f181960a;
            }
            o.d(context);
            Boolean boolIsLandscapeVideo = info.isLandscapeVideo();
            a1Var.J(26, i16, 25, context, intent, null, boolIsLandscapeVideo != null ? boolIsLandscapeVideo.booleanValue() : false);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void launchMiniProgram(MiniProgramLaunchBundle bundle) {
        o.g(bundle, "bundle");
        w0 w0Var = new w0();
        w0Var.f275952b = bundle.getAppid();
        w0Var.f275950a = bundle.getUsername();
        w0Var.f275960f = bundle.getPath();
        Long scene = bundle.getScene();
        o.d(scene);
        w0Var.f275967k = (int) scene.longValue();
        w0Var.f275968l = bundle.getScene_note();
        w0Var.f275965i = new pv.k2(bundle);
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        w0Var.f275975s = appBrandLaunchReferrer;
        appBrandLaunchReferrer.f72895e = bundle.getAppid();
        w0Var.f275975s.f72896f = bundle.getReferrer_info_extra_data();
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f62150m, w0Var);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void loadLocalOftenReadInfo(di5.l callback) {
        byte[] bArrInitialProtobufBytes;
        o.g(callback, "callback");
        try {
            v86 v86VarA = nk1.a.a();
            if (v86VarA == null || (bArrInitialProtobufBytes = v86VarA.initialProtobufBytes()) == null) {
                bArrInitialProtobufBytes = new byte[0];
            }
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(bArrInitialProtobufBytes)));
        } catch (Exception unused) {
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new byte[0])));
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void markLiveBarItemExposured(String userName, String finderId) {
        o.g(userName, "userName");
        o.g(finderId, "finderId");
        if (com.tencent.mm.pluginsdk.model.z.f179182a.g().i("showLiveBarWhenExpose", false)) {
            return;
        }
        com.tencent.mm.pluginsdk.model.z.f179188g.put(userName, finderId);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void markOftenReadAccountExpiredIfNeed(String username) {
        o.g(username, "username");
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(username);
        if (p3VarP != null) {
            p3VarP.b2(0);
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, username);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void notifyRecycleCardResult(byte[] retBuffer, di5.l callback) {
        o.g(retBuffer, "retBuffer");
        o.g(callback, "callback");
        if (retBuffer.length == 0) {
            return;
        }
        try {
            aj ajVar = new aj();
            ajVar.parseFrom(retBuffer);
            g gVar = com.tencent.mm.storage.u0.f183807a;
            ((r4) ((oh5.n) com.tencent.mm.storage.u0.f183807a).getValue()).x("RecycleCardMaxMsgCount", ajVar.f394830e);
            ah0.v.K("MicroMsg.BizRecycleCardLogic", true, new lk1.a(ajVar));
        } catch (Exception e16) {
            m2.s(this.f62144d, "updateRecycleCardResult fail e:%s", e16.getMessage());
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        o.g(binding, "binding");
        m2.j(this.f62144d, "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        this.f62150m = activity;
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        cv.w0 w0Var = cv.w0.f206343a;
        ((t0) t0.f344539d).h(cv.u0.f206332d, "FlutterBizThread");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        BizBaseApi.Companion companion = BizBaseApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizBaseApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BizApi.Companion companion2 = BizApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        BizApi.Companion.setUp$default(companion2, binaryMessenger2, this, null, 4, null);
        BinaryMessenger binaryMessenger3 = binding.getBinaryMessenger();
        o.f(binaryMessenger3, "getBinaryMessenger(...)");
        this.f62145e = new BizBaseCallbackApi(binaryMessenger3, null, 2, null);
        BinaryMessenger binaryMessenger4 = binding.getBinaryMessenger();
        o.f(binaryMessenger4, "getBinaryMessenger(...)");
        this.f62146f = new BizCallbackApi(binaryMessenger4, null, 2, null);
        this.f62149i = new r0();
        BinaryMessenger binaryMessenger5 = binding.getBinaryMessenger();
        o.f(binaryMessenger5, "getBinaryMessenger(...)");
        this.f62147g = new BizPersonalCenterNativeToFlutterApi(binaryMessenger5, null, 2, null);
        BinaryMessenger binaryMessenger6 = binding.getBinaryMessenger();
        o.f(binaryMessenger6, "getBinaryMessenger(...)");
        this.f62148h = new BizPerformanceReportEvent(binaryMessenger6, null, 2, null);
        BinaryMessenger binaryMessenger7 = binding.getBinaryMessenger();
        o.f(binaryMessenger7, "getBinaryMessenger(...)");
        new BizInteractiveCallbackApi(binaryMessenger7, null, 2, null);
        x2.Sa().f183628e.a(this.f62157t, Looper.getMainLooper());
        this.f62155r.alive();
        this.f62156s.alive();
        this.f62154q.alive();
        this.f62161x.alive();
        this.f62162y.alive();
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
        m2.j(this.f62144d, "onAttachedToEngine callback:" + this.f62145e, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onClickNotifyTips() {
        if (n.f247871a.e()) {
            ((a2) ((h3) n0.c(h3.class))).ya(this.f62150m, 0);
            return;
        }
        com.tencent.mm.storage.y0 y0Var = null;
        Cursor cursorA = x2.Sa().f183627d.a("SELECT * FROM BizTimeLineSingleMsgInfo where status != 4 order by createTime DESC limit 1", null, 0);
        if (cursorA.moveToFirst()) {
            y0Var = new com.tencent.mm.storage.y0();
            y0Var.convertFrom(cursorA);
        }
        cursorA.close();
        if (y0Var != null) {
            d2.n(y0Var);
            d2.k(y0Var);
        }
        if (this.f62150m == null) {
            return;
        }
        Intent intent = new Intent(this.f62150m, (Class<?>) BizTimeLineNewMsgUI.class);
        intent.putExtra("biz_time_line_line_session_id", com.tencent.mm.storage.i1.f183472b);
        intent.putExtra("biz_time_line_line_enter_scene", 1);
        Activity activity = this.f62150m;
        if (activity != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.d(activity, arrayList.toArray(), "com/tencent/mm/feature/brandservice/flutter/model/FlutterBizPlugin", "onClickNotifyTips", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            a.f(activity, "com/tencent/mm/feature/brandservice/flutter/model/FlutterBizPlugin", "onClickNotifyTips", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onClickSearchBar() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        androidx.lifecycle.o lifecycle;
        com.tencent.wechat.mm.biz.c0 c0VarC;
        String str = this.f62144d;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        Activity activity = this.f62150m;
        sb6.append(activity != null ? Boolean.valueOf(activity.isFinishing()) : null);
        m2.j(str, sb6.toString(), null);
        Activity activity2 = this.f62150m;
        if (activity2 != null && activity2.isFinishing()) {
            cv.w0 w0Var = cv.w0.f206343a;
            ((t0) t0.f344539d).h(cv.u0.f206332d, "FlutterBizThread");
            com.tencent.mm.pluginsdk.model.z.f179182a.t();
            l1 l1Var = l1.f206256a;
            com.tencent.mm.storage.i1.f183474d = false;
            if (w0Var.j() && (c0VarC = cv.a3.f206169a.c()) != null) {
                c0VarC.s(cv.i1.f206240a);
            }
            l1.f206257b = true;
            l1.f206259d = System.currentTimeMillis();
            l1.f206260e = false;
            long jC = com.tencent.mm.storage.i1.c() * 1000;
            m2.j("MicroMsg.BizFlutterInstantsHelper", "onUIDestroy startTimer delay=" + jC, null);
            long j16 = l1.f206259d;
            rd5.u0 u0Var = t0.f344539d;
            cv.j1 j1Var = new cv.j1(j16);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.w(j1Var, jC, null);
            ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(l1.f206264i);
            bk1.e eVar = bk1.e.f16607a;
        }
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        ((t0) t0.f344539d).g(q.f179118d);
        Activity activity3 = this.f62150m;
        MMActivity mMActivity = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f62150m = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f62150m = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        BizBaseApi.Companion companion = BizBaseApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizBaseApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        BizApi.Companion companion2 = BizApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        BizApi.Companion.setUp$default(companion2, binaryMessenger2, null, null, 4, null);
        x2.Sa().f183628e.j(this.f62157t);
        this.f62155r.dead();
        this.f62156s.dead();
        this.f62154q.dead();
        this.f62161x.dead();
        this.f62162y.dead();
        ((u1) ((i3) j1.s(i3.class))).fa().e(this);
        this.f62145e = null;
        this.f62146f = null;
        this.f62147g = null;
        this.f62148h = null;
        r0 r0Var = this.f62149i;
        if (r0Var != null) {
            try {
                q2 q2Var = r0Var.f330981a;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                y0.e(r0Var.f330984d, null, 1, null);
                r0Var.f330983c = null;
                r0Var.f330982b = null;
            } catch (Exception e16) {
                m2.e("FlutterBizGetPOIHelper", "release failed: " + e16.getMessage(), null);
            }
        }
        this.f62149i = null;
        m2.j(this.f62144d, "onDetachedFromEngine", null);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void onExitPersonalCenter() {
        e eVar = e.f247856d;
        e.f247856d.f247857a = 0L;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean onExpand(long j16) {
        ((t0) t0.f344539d).h(new n2(j16), "FlutterBizThread");
        return true;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onExposed(long j16, String userName, boolean z16, boolean z17) {
        o.g(userName, "userName");
        ((t0) t0.f344539d).h(new pv.o2(z17, userName), "FlutterBizThread");
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void onInitPersonalCenter() {
        e eVar = e.f247856d;
        e eVar2 = e.f247856d;
        eVar2.getClass();
        eVar2.f247857a = System.currentTimeMillis() / 1000;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onMinimizeArticle(BizMinimizeInfo info) {
        String strA;
        o.g(info, "info");
        m2.j(this.f62144d, "onMinimizeArticle url = " + info.getUrl(), null);
        if (!((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).da()) {
            eg4 eg4Var = new eg4();
            p53.u0 u0Var = (p53.u0) n0.c(p53.u0.class);
            String userName = info.getUserName();
            ((o53.a) u0Var).getClass();
            String strC = x1.c(userName);
            ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(info.getUserName());
            String strD = q0VarQ0 != null ? q0VarQ0.d() : null;
            eg4Var.set(0, strC);
            eg4Var.set(1, info.getTitle());
            eg4Var.set(2, strD);
            eg4Var.set(5, strD);
            eg4Var.set(7, Boolean.FALSE);
            gx6 gx6Var = new gx6();
            gx6Var.set(2, info.getUrl());
            gx6Var.set(1, info.getUrl());
            gx6Var.set(13, 90);
            kotlinx.coroutines.l.d(y0.b(), null, null, new p2(eg4Var, info, this, gx6Var, null), 3, null);
            return;
        }
        qv.e eVar = new qv.e(new qv.f(this.f62150m));
        xi1.b0 b0VarA = xi1.a.f423967a.a(info.getUrl());
        if (b0VarA != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(b0VarA.f423980c);
            sb6.append(b0VarA.f423978a);
            sb6.append(b0VarA.f423979b);
            strA = z2.a(sb6.toString());
            o.f(strA, "getMD5String(...)");
        } else {
            strA = "";
        }
        eVar.y(26, strA);
        ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ02 = com.tencent.mm.modelavatar.b1.ma().q0(info.getUserName());
        String strD2 = q0VarQ02 != null ? q0VarQ02.d() : null;
        eg4 eg4Var2 = new eg4();
        eg4Var2.set(10, info.getUserName());
        eg4Var2.set(1, info.getTitle());
        p53.u0 u0Var2 = (p53.u0) n0.c(p53.u0.class);
        String userName2 = info.getUserName();
        ((o53.a) u0Var2).getClass();
        eg4Var2.set(0, x1.c(userName2));
        eg4Var2.set(2, strD2);
        eg4Var2.set(5, strD2);
        eg4Var2.set(7, Boolean.FALSE);
        gx6 gx6Var2 = new gx6();
        gx6Var2.set(2, info.getUrl());
        gx6Var2.set(1, info.getUrl());
        gx6Var2.set(13, 90);
        kotlinx.coroutines.l.d(y0.b(), null, null, new qv.c(eg4Var2, info, eVar, gx6Var2.toByteArray(), null), 3, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onMinimizeFinder(BizFinderPigeonInfo info) throws JSONException, Resources.NotFoundException {
        Bitmap bitmap;
        Bitmap bitmapC;
        o.g(info, "info");
        Rect rect = null;
        m2.j(this.f62144d, "doFinderMultiTask, objectId = " + info.getObjectId(), null);
        boolean zDa = ((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).da();
        if (!zDa || info.getAnimatedImage() == null) {
            bitmap = null;
        } else {
            try {
                bitmapC = com.tencent.mm.sdk.platformtools.x.C(info.getAnimatedImage());
            } catch (Exception e16) {
                m2.n("MicroMsg.BizMultiTaskHelper", e16, "onMinimizeFinder", new Object[0]);
                bitmapC = null;
            }
            bitmap = bitmapC;
        }
        if (zDa && info.getAnimatedImageRect() != null) {
            BizRect animatedImageRect = info.getAnimatedImageRect();
            o.d(animatedImageRect);
            Double left = animatedImageRect.getLeft();
            int iDoubleValue = left != null ? (int) left.doubleValue() : 0;
            BizRect animatedImageRect2 = info.getAnimatedImageRect();
            o.d(animatedImageRect2);
            Double top = animatedImageRect2.getTop();
            int iDoubleValue2 = top != null ? (int) top.doubleValue() : 0;
            BizRect animatedImageRect3 = info.getAnimatedImageRect();
            o.d(animatedImageRect3);
            Double right = animatedImageRect3.getRight();
            int iDoubleValue3 = right != null ? (int) right.doubleValue() : 0;
            BizRect animatedImageRect4 = info.getAnimatedImageRect();
            o.d(animatedImageRect4);
            Double bottom = animatedImageRect4.getBottom();
            rect = new Rect(iDoubleValue, iDoubleValue2, iDoubleValue3, bottom != null ? (int) bottom.doubleValue() : 0);
        }
        Rect rect2 = rect;
        if (zDa) {
            m mVarC = n0.c(f5.class);
            o.f(mVarC, "getService(...)");
            f5 f5Var = (f5) mVarC;
            Activity activity = this.f62150m;
            long jY = ah0.v.Y(info.getObjectId());
            String title = info.getTitle();
            String str = title == null ? "" : title;
            String coverImgUrl = info.getCoverImgUrl();
            String str2 = coverImgUrl == null ? "" : coverImgUrl;
            String nickName = info.getNickName();
            String str3 = nickName == null ? "" : nickName;
            String headImgUrl = info.getHeadImgUrl();
            String str4 = headImgUrl == null ? "" : headImgUrl;
            Long finderDuration = info.getFinderDuration();
            ((dz0.w6) f5Var).ga(activity, jY, str, str2, str3, str4, finderDuration != null ? finderDuration.longValue() : 0L, bitmap, rect2, 22, 0L, "");
            return;
        }
        m mVarC2 = n0.c(f5.class);
        o.f(mVarC2, "getService(...)");
        f5 f5Var2 = (f5) mVarC2;
        Activity activity2 = this.f62150m;
        long jY2 = ah0.v.Y(info.getObjectId());
        String title2 = info.getTitle();
        String str5 = title2 == null ? "" : title2;
        String coverImgUrl2 = info.getCoverImgUrl();
        String str6 = coverImgUrl2 == null ? "" : coverImgUrl2;
        String nickName2 = info.getNickName();
        String str7 = nickName2 == null ? "" : nickName2;
        String headImgUrl2 = info.getHeadImgUrl();
        String str8 = headImgUrl2 == null ? "" : headImgUrl2;
        Long finderDuration2 = info.getFinderDuration();
        f5.Y4(f5Var2, activity2, jY2, str5, str6, str7, str8, finderDuration2 != null ? finderDuration2.longValue() : 0L, 0, 0L, "", 384, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f62150m = binding.getActivity();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, androidx.lifecycle.m event) {
        o.g(source, "source");
        o.g(event, "event");
        m2.j(this.f62144d, "onStateChanged() event = " + event, null);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openBanWebPage(String url) {
        o.g(url, "url");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openBizFansHalfScreenProfile(BizInteractiveUserInfo userInfo) {
        o.g(userInfo, "userInfo");
        int i16 = z0.K;
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        String identityName = userInfo.getIdentityName();
        if (identityName == null || identityName.length() == 0) {
            return;
        }
        o3 o3Var = new o3(context, 0, 0);
        z0 z0Var = new z0(context, o3Var);
        z0.a(z0Var, userInfo);
        o3Var.k(z0Var, 0, 0);
        o3Var.A();
        uj1.k.b(userInfo, new yj1.j0(z0Var));
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openBusinessProfilePage(String userName) {
        o.g(userName, "userName");
        if (userName.length() == 0) {
            m2.j(this.f62144d, "openBusinessProfilePage: userName empty", null);
            return;
        }
        bu0.v0 v0Var = bu0.v0.f17957a;
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        v0Var.c(context, userName);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openFansMsg() {
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        l.h(context, "brandservice", ".conversation.ui.BizFansConversationListUI");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void openFinderContact(BizFinderPigeonInfo info) {
        o.g(info, "info");
        Intent intent = new Intent();
        intent.putExtra("finder_username", info.getEncryptUsername());
        ((dz0.w6) ((f5) n0.c(f5.class))).Rb(26, 2, 32, intent);
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        a1Var.t(context, intent);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void openFlowList(OpenFlowListParams params) {
        o.g(params, "params");
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openInteractiveUrl(String url) {
        o.g(url, "url");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openMpAppUrl(String url, BizOpenMpAppUrlScene scene) {
        o.g(url, "url");
        o.g(scene, "scene");
        int iOrdinal = scene.ordinal();
        yt.q2 q2Var = (yt.q2) n0.c(yt.q2.class);
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        ((xt.i) q2Var).aa(context, url, iOrdinal);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openPersonalCenterMiniAppPage(PersonalCenterJumpInfo jumpInfo) {
        o.g(jumpInfo, "jumpInfo");
        WeakReference weakReference = new WeakReference(this.f62147g);
        Boolean requestAcct = jumpInfo.getRequestAcct();
        pv.y2 y2Var = new pv.y2(requestAcct != null ? requestAcct.booleanValue() : false, weakReference);
        bu0.v0 v0Var = bu0.v0.f17957a;
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        v0Var.d(context, jumpInfo, y2Var);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void openRealNameAuthPage(String url) {
        o.g(url, "url");
        Intent intent = new Intent();
        StringBuilder sb6 = new StringBuilder(url);
        sb6.append("&wechat_real_lang=" + com.tencent.mm.sdk.platformtools.k2.d());
        intent.putExtra("rawUrl", sb6.toString());
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void openUrl(BizArticleInfo info) {
        o.g(info, "info");
        cv.w0 w0Var = cv.w0.f206343a;
        Context context = this.f62150m;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        w0Var.n(info, context);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void preloadEnvForPluginApp() {
        bu0.v0 v0Var = bu0.v0.f17957a;
        ((h4) n0.c(h4.class)).ze(r5.S);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void preloadFinderDataItems(List finderExportIdList, di5.l callback) {
        o.g(finderExportIdList, "finderExportIdList");
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void removeMinimizeArticle(String url) {
        o.g(url, "url");
        if (((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).da()) {
            MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
            qv.a aVar = qv.e.f340428x;
            multiTaskInfo.field_id = aVar.a(url);
            multiTaskInfo.field_type = 26;
            if (((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo)) {
                m mVarC = n0.c(com.tencent.mm.plugin.multitask.j0.class);
                o.f(mVarC, "getService(...)");
                com.tencent.mm.plugin.multitask.j0.Bd((com.tencent.mm.plugin.multitask.j0) mVarC, aVar.a(url), 26, false, 4, null);
                Activity activity = this.f62150m;
                int i16 = c4.f198366n;
                b4 b4Var = new b4(activity);
                b4Var.d(R.string.n4w);
                b4Var.c();
            }
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void removeMinimizeFinder(String finderObjectId) {
        o.g(finderObjectId, "finderObjectId");
        if (((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).da()) {
            MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
            multiTaskInfo.field_id = finderObjectId;
            multiTaskInfo.field_type = 22;
            if (((com.tencent.mm.plugin.multitask.p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo)) {
                m mVarC = n0.c(com.tencent.mm.plugin.multitask.j0.class);
                o.f(mVarC, "getService(...)");
                com.tencent.mm.plugin.multitask.j0.Bd((com.tencent.mm.plugin.multitask.j0) mVarC, finderObjectId, 22, false, 4, null);
                Activity activity = this.f62150m;
                int i16 = c4.f198366n;
                b4 b4Var = new b4(activity);
                b4Var.d(R.string.n4w);
                b4Var.c();
            }
        }
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void reportPersonalCenter(long j16, long j17, long j18, String biz, boolean z16) {
        o.g(biz, "biz");
        e eVar = e.f247856d;
        e eVar2 = e.f247856d;
        eVar2.getClass();
        byte[] bArrDecode = Base64.decode(biz, 0);
        o.f(bArrDecode, "decode(...)");
        long jU = x8.U(new String(bArrDecode, wk5.c.f393260a), 0L);
        ((e3) ((tb0.u0) n0.c(tb0.u0.class))).getClass();
        boolean zL = l2.l();
        long j19 = eVar2.f247857a;
        BizPersonalCenterReportStruct bizPersonalCenterReportStruct = new BizPersonalCenterReportStruct();
        bizPersonalCenterReportStruct.f52705d = j16;
        bizPersonalCenterReportStruct.f52706e = j17;
        bizPersonalCenterReportStruct.f52707f = j19;
        bizPersonalCenterReportStruct.f52708g = j18;
        bizPersonalCenterReportStruct.f52709h = jU;
        bizPersonalCenterReportStruct.f52710i = zL ? 1L : 0L;
        bizPersonalCenterReportStruct.f52711j = z16 ? 1L : 0L;
        bizPersonalCenterReportStruct.f52712k = com.tencent.mm.storage.i1.f183472b;
        bizPersonalCenterReportStruct.k();
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void requestFinderLiveStats(String finder_export_id, long j16, di5.l result) {
        o.g(finder_export_id, "finder_export_id");
        o.g(result, "result");
        m mVarC = n0.c(s00.x0.class);
        o.f(mVarC, "getService(...)");
        s00.x0.kf((s00.x0) mVarC, 0L, "", 65, 2, "", true, null, 0L, null, false, false, finder_export_id, null, (int) j16, Exif.PARSE_EXIF_ERROR_UNKNOWN_BYTEALIGN, null).j().K(new pv.z2(result, this));
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void requestLocationAuth(di5.l callback) {
        o.g(callback, "callback");
        Activity activity = this.f62150m;
        String str = this.f62144d;
        if (activity == null) {
            m2.j(str, "activity is null", null);
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
            return;
        }
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Activity activity2 = this.f62150m;
        ((f) jVar).getClass();
        if (!pp4.u.d(activity2, "android.permission.ACCESS_FINE_LOCATION", true)) {
            Result.Companion companion2 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
            m2.j(str, "missing system location permission", null);
            return;
        }
        yt4.n0 n0Var = (yt4.n0) n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.LOCAION;
        yt4.g0 g0Var = yt4.g0.f439607r;
        if (((yt4.e1) n0Var).sa(h0Var, g0Var)) {
            Result.Companion companion3 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
            m2.j(str, "already has business location permission", null);
        } else {
            ((yt4.e1) ((yt4.n0) n0.c(yt4.n0.class))).fa(this.f62150m, h0Var, g0Var, new pv.a3(this, callback));
        }
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void requestWCPayIsReg() {
        j1.d().a(385, new c3(this, new WeakReference(this.f62147g)));
        ((d73.g) ((mq4.r) n0.c(mq4.r.class))).getClass();
        j1.i();
        j1.n().f345592b.g(new jf4.e0(null, 0));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void resetRedDot() {
        cv.w0 w0Var = cv.w0.f206343a;
        ((t0) t0.f344539d).h(cv.u0.f206332d, "FlutterBizThread");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void saveFinderLivesInfoBatch(List infos, di5.l callback) {
        du6 du6Var;
        o.g(infos, "infos");
        o.g(callback, "callback");
        m2.j(this.f62144d, "saveFinderLivesInfoBatch infos size=" + infos.size(), null);
        Iterator it = infos.iterator();
        while (it.hasNext()) {
            BizFinderLiveInfo bizFinderLiveInfo = (BizFinderLiveInfo) it.next();
            com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
            cj cjVar = new cj();
            cjVar.f396447d = bizFinderLiveInfo.getBizusername();
            cjVar.f396448e = bizFinderLiveInfo.getFinder_feed_export_id();
            Long refresh_interval = bizFinderLiveInfo.getRefresh_interval();
            cjVar.f396449f = refresh_interval != null ? (int) refresh_interval.longValue() : 0;
            cjVar.f396450g = bizFinderLiveInfo.getTitle();
            Long live_scene = bizFinderLiveInfo.getLive_scene();
            cjVar.f396451h = live_scene != null ? (int) live_scene.longValue() : 0;
            cjVar.f396452i = bizFinderLiveInfo.getCover();
            Boolean use_weapp = bizFinderLiveInfo.getUse_weapp();
            cjVar.f396453m = use_weapp != null ? use_weapp.booleanValue() : false;
            WeApp_Data weapp_data = bizFinderLiveInfo.getWeapp_data();
            if (weapp_data != null) {
                du6Var = new du6();
                du6Var.f397646d = weapp_data.getAppid();
                Long version_type = weapp_data.getVersion_type();
                du6Var.f397647e = version_type != null ? (int) version_type.longValue() : 0;
                du6Var.f397648f = new com.tencent.mm.protobuf.g(weapp_data.getData_buffer());
                du6Var.f397649g = weapp_data.getPath();
            } else {
                du6Var = null;
            }
            cjVar.f396454n = du6Var;
            zVar.u(cjVar);
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void saveLocalOftenReadInfo(byte[] infoBuffer, di5.l callback) {
        o.g(infoBuffer, "infoBuffer");
        o.g(callback, "callback");
        try {
            v86 v86Var = new v86();
            v86Var.parseFrom(infoBuffer);
            nk1.a.b(v86Var);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void setPayStatus(String url, boolean z16) {
        o.g(url, "url");
        bk1.a.f16586a.e(url, z16);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void startPreRenderPluginApp(PersonalCenterJumpInfo jumpInfo) {
        o.g(jumpInfo, "jumpInfo");
        bu0.v0.f17957a.a(new bu0.u0(jumpInfo));
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        ah0.v.V(new v2(this));
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void triggerPreDownloadForPath(String appId, String path, long j16) {
        o.g(appId, "appId");
        o.g(path, "path");
        bu0.v0 v0Var = bu0.v0.f17957a;
        ((m5) n0.c(m5.class)).l4("", appId, path, (int) j16);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void tryPreloadFinderVideo(String exportId, String nonceId, String objectId, di5.l callback) {
        o.g(exportId, "exportId");
        o.g(nonceId, "nonceId");
        o.g(objectId, "objectId");
        o.g(callback, "callback");
        m mVarC = n0.c(d6.class);
        o.f(mVarC, "getService(...)");
        d6.lf((d6) mVarC, exportId, nonceId, 162, 1, 0, 16, null);
        m2.j(this.f62144d, "tryPreloadFinderVideo exportId=" + exportId + " nonceId=" + nonceId + " objectId=" + objectId, null);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void tryPreloadFinderVideoArray(List infoList, di5.l callback) {
        o.g(infoList, "infoList");
        o.g(callback, "callback");
        boolean zIsEmpty = infoList.isEmpty();
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str = this.f62144d;
        if (zIsEmpty) {
            m2.j(str, "batch preload finder video, info list is empty", null);
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(f0Var)));
            return;
        }
        ArrayList<BizFinderPreloadPigeonInfo> arrayList = new ArrayList();
        Iterator it = infoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String exportId = ((BizFinderPreloadPigeonInfo) next).getExportId();
            if (!(exportId == null || exportId.length() == 0)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        for (BizFinderPreloadPigeonInfo bizFinderPreloadPigeonInfo : arrayList) {
            String exportId2 = bizFinderPreloadPigeonInfo.getExportId();
            if (exportId2 == null) {
                exportId2 = "";
            }
            arrayList2.add(new oh5.l(exportId2, bizFinderPreloadPigeonInfo.getNonceId()));
        }
        List<oh5.l> listQ0 = ph5.n0.Q0(arrayList2);
        for (oh5.l lVar : listQ0) {
            m2.j(str, "batch preload finder video exportId=" + ((String) lVar.f319907d) + ", nonceId=" + ((String) lVar.f319908e), null);
        }
        com.tencent.mm.plugin.finder.service.m2 m2Var = (com.tencent.mm.plugin.finder.service.m2) ((d6) n0.c(d6.class));
        m2Var.getClass();
        ConcurrentHashMap concurrentHashMap = m2Var.f118698g;
        Long l16 = (Long) concurrentHashMap.get(3);
        if (l16 == null) {
            l16 = 0L;
        }
        long jLongValue = l16.longValue();
        Integer num = (Integer) m2Var.f118697f.get(3);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (jLongValue <= 0 || kc.c() - jLongValue >= iIntValue) {
            concurrentHashMap.put(3, Long.valueOf(kc.c()));
            LinkedList linkedList = new LinkedList();
            for (oh5.l lVar2 : listQ0) {
                yq0 yq0Var = new yq0();
                yq0Var.set(1, (String) lVar2.f319907d);
                yq0Var.set(2, (String) lVar2.f319908e);
                linkedList.add(yq0Var);
            }
            m2Var.fa(162, 3, linkedList, 1, true);
        } else {
            m2.j("FinderFeedDetailService", "preloadEncryptedFeedList skip, lastFetchTime:" + jLongValue + " intervalMs:" + iIntValue, null);
        }
        Result.Companion companion2 = Result.INSTANCE;
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(f0Var)));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void unfollowFinderContact(BizFinderPigeonInfo info) {
        o.g(info, "info");
        String objectId = info.getObjectId();
        long jY = !(objectId == null || objectId.length() == 0) ? ah0.v.Y(info.getObjectId()) : 0L;
        String encryptUsername = info.getEncryptUsername();
        if (x8.K0(encryptUsername)) {
            m2.s(this.f62144d, "unfollow finder contact fail, encryptUsername is empty!", null);
            return;
        }
        f5 f5Var = (f5) n0.c(f5.class);
        o.d(encryptUsername);
        ((dz0.w6) f5Var).jh(encryptUsername, jY);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void updateBizFinderLivesInfo(List usernameList, di5.l callback) {
        o.g(usernameList, "usernameList");
        o.g(callback, "callback");
        ArrayList arrayList = new ArrayList();
        for (Object obj : usernameList) {
            if (com.tencent.mm.pluginsdk.model.z.f179182a.x((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listT0 = ph5.n0.T0(arrayList);
        kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new n1(this, this.f62153p, false, callback, listT0, null), 2, null);
    }

    @Override // com.tencent.pigeon.biz.BizApi
    public void tryPreloadFinderVideo(BizFinderPreloadPigeonInfo info, di5.l callback) {
        o.g(info, "info");
        o.g(callback, "callback");
        m mVarC = n0.c(d6.class);
        o.f(mVarC, "getService(...)");
        d6 d6Var = (d6) mVarC;
        String exportId = info.getExportId();
        String str = exportId == null ? "" : exportId;
        String nonceId = info.getNonceId();
        d6.lf(d6Var, str, nonceId == null ? "" : nonceId, 162, 1, 0, 16, null);
        m2.j(this.f62144d, "tryPreloadFinderVideo exportId=" + info.getExportId() + " nonceId=" + info.getNonceId() + " objectId=" + info.getObjectId(), null);
    }
}
