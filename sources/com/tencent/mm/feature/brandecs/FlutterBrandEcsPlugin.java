package com.tencent.mm.feature.brandecs;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import b32.a1;
import b32.s1;
import bu0.m1;
import bu0.x2;
import bv4.n0;
import bz.c;
import com.google.android.gms.common.Scopes;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.AppMsgRelatedInfoUpdateEvent;
import com.tencent.mm.autogen.events.BizRecommandDeleteCardEvent;
import com.tencent.mm.autogen.events.BrandEcsDeleteUserNotifyEvent;
import com.tencent.mm.autogen.events.BrandEcsTmplMsgChangeEvent;
import com.tencent.mm.autogen.events.EcsTLMockRecCanvasCardEvent;
import com.tencent.mm.autogen.events.FinderLiveSwitchEvent;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.biz.a;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.repairer.config.ecs.RepairerConfigEcsDestroyFlutterImmediately;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h1;
import com.tencent.mm.storage.i1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.u0;
import com.tencent.pigeon.biz_base.BizArticleInfo;
import com.tencent.pigeon.biz_base.BizBaseApi;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizChattingJumpInfo;
import com.tencent.pigeon.biz_base.BizEnterStatusInfo;
import com.tencent.pigeon.biz_base.BizFinderPigeonInfo;
import com.tencent.pigeon.biz_base.BizMinimizeInfo;
import com.tencent.pigeon.biz_base.BizNotifyTipsInfo;
import com.tencent.pigeon.biz_base.BizPerformanceReportEvent;
import com.tencent.pigeon.biz_base.BizProfileJumpInfo;
import com.tencent.pigeon.biz_base.BizRecFollowActionInfo;
import com.tencent.pigeon.biz_base.ContactInfo;
import com.tencent.pigeon.biz_base.FinderPageJumpInfo;
import com.tencent.pigeon.biz_base.MiniProgramLaunchBundle;
import com.tencent.pigeon.biz_base.NativeBizCreationInfo;
import com.tencent.pigeon.biz_base.NetworkInfo;
import com.tencent.pigeon.biz_base.OpenFlowListParams;
import com.tencent.pigeon.biz_base.RecycleCardPigeon;
import com.tencent.pigeon.brand_service.BrandEcsProductCommentDetailItem;
import com.tencent.pigeon.brand_service.BrandServiceApi;
import com.tencent.pigeon.brand_service.BrandServiceCallbackApi;
import com.tencent.pigeon.ecs.EcsAddressStruct;
import com.tencent.pigeon.ecs.EcsAppPayInfo;
import com.tencent.pigeon.ecs.EcsGiftStatusInfoForUpdate;
import com.tencent.pigeon.ecs.EcsNativeApi;
import com.tencent.pigeon.ecs.EcsNativeGiftResendResult;
import com.tencent.pigeon.ecs.EcsNativeRouterRequest;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.cc;
import dz0.na;
import dz0.w6;
import f74.k8;
import f74.u7;
import gf5.fz;
import gf5.lw;
import gf5.vc0;
import gu.b3;
import gu.c0;
import gu.e3;
import gu.f0;
import gu.f3;
import gu.g3;
import gu.i3;
import gu.k3;
import gu.l2;
import gu.l3;
import gu.m;
import gu.m3;
import gu.n2;
import gu.n3;
import gu.o2;
import gu.o3;
import gu.q2;
import gu.q3;
import gu.r;
import gu.s2;
import gu.s3;
import gu.t3;
import gu.u2;
import gu.u3;
import gu.v2;
import gu.v3;
import gu.w2;
import gu.y2;
import gu.z2;
import ht4.x0;
import ht4.y0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import j11.w0;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import mh4.e2;
import nt0.x1;
import oh5.g;
import oh5.h;
import oh5.k;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import ox.d2;
import ph5.d0;
import pp2.d6;
import pp2.f5;
import rd5.t0;
import rg0.j1;
import sb0.a2;
import sn0.g0;
import sx.j;
import tb0.v0;
import v55.c1;
import vj.i9;
import vj.r6;
import vr.b2;
import vu.p;
import wq4.ae0;
import wq4.al6;
import wq4.eg4;
import wq4.gx6;
import wq4.v86;
import wq4.v95;
import wq4.zd0;
import wu.b;
import wu.d;
import x74.e;
import xi1.a0;
import yt4.e1;
import zu.l;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\bB\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/feature/brandecs/FlutterBrandEcsPlugin;", "Lcom/tencent/pigeon/brand_service/BrandServiceApi;", "Lcom/tencent/pigeon/biz_base/BizBaseApi;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lht4/x0;", "Landroidx/lifecycle/v;", "Lcom/tencent/mm/sdk/platformtools/i7;", "Lcom/tencent/pigeon/ecs/EcsNativeApi;", "<init>", "()V", "plugin-brandecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterBrandEcsPlugin implements BrandServiceApi, BizBaseApi, FlutterPlugin, ActivityAware, x0, v, i7, EcsNativeApi {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f62085w = {i0.d(new u(FlutterBrandEcsPlugin.class, "isUserRejectPoiPopup", "isUserRejectPoiPopup()Z", 0))};

    /* renamed from: e, reason: collision with root package name */
    public BizBaseCallbackApi f62087e;

    /* renamed from: f, reason: collision with root package name */
    public BrandServiceCallbackApi f62088f;

    /* renamed from: g, reason: collision with root package name */
    public Activity f62089g;

    /* renamed from: h, reason: collision with root package name */
    public l f62090h;

    /* renamed from: i, reason: collision with root package name */
    public final IListener f62091i;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f62092m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f62093n;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f62094o;

    /* renamed from: p, reason: collision with root package name */
    public final x0 f62095p;

    /* renamed from: q, reason: collision with root package name */
    public final IListener f62096q;

    /* renamed from: r, reason: collision with root package name */
    public final g f62097r;

    /* renamed from: s, reason: collision with root package name */
    public final g f62098s;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f62099t;

    /* renamed from: u, reason: collision with root package name */
    public final IListener f62100u;

    /* renamed from: d, reason: collision with root package name */
    public final String f62086d = "MicroMsg.FlutterBrandServicePlugin";

    /* renamed from: v, reason: collision with root package name */
    public final c f62101v = new c(Boolean.FALSE, "key_ecs_timeline_user_reject_poi_popup");

    public FlutterBrandEcsPlugin() {
        final b0 b0Var = b0.f50648d;
        this.f62091i = new IListener<FinderLiveSwitchEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin$finderLiveSwitchEventListener$1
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
                m2.j(this.f62106d.f62086d, "on FinderLiveSwitchEvent %s", ccVar.f212485b);
                ((t0) t0.f344539d).B(new u2(this.f62106d, event));
                return false;
            }
        };
        this.f62092m = new IListener<AppMsgRelatedInfoUpdateEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin$appMsgRelatedInfoUpdateEventListener$1
            {
                this.__eventId = -1315546616;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppMsgRelatedInfoUpdateEvent event = (AppMsgRelatedInfoUpdateEvent) iEvent;
                o.g(event, "event");
                if (f0.f255902a.a("notifyRelatedInfo") || f0.f255904c) {
                    return false;
                }
                FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f62102d;
                m2.j(flutterBrandEcsPlugin.f62086d, "AppMsgRelatedInfoUpdateEvent scene %d", Integer.valueOf(event.f51335g.f212455a));
                ah0.v.V(new l2(flutterBrandEcsPlugin));
                return false;
            }
        };
        this.f62093n = new IListener<FollowUserEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin$finderFollowUserEventIListener$1
            {
                this.__eventId = 398763182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FollowUserEvent event = (FollowUserEvent) iEvent;
                o.g(event, "event");
                if (f0.f255902a.a("notifyFinderInfo") || f0.f255904c) {
                    return false;
                }
                FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f62105d;
                m2.j(flutterBrandEcsPlugin.f62086d, "FollowUserEvent scene %d", Integer.valueOf(event.f51691g.f214636b));
                ah0.v.V(new s2(flutterBrandEcsPlugin));
                return false;
            }
        };
        this.f62094o = new IListener<BrandEcsTmplMsgChangeEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin$brandEscTmplMsgChangeListener$1
            {
                this.__eventId = -1204934276;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BrandEcsTmplMsgChangeEvent event = (BrandEcsTmplMsgChangeEvent) iEvent;
                o.g(event, "event");
                FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f62103d;
                String str = flutterBrandEcsPlugin.f62086d;
                BizNotifyTipsInfo bizNotifyTipsInfoA = r.f256012a.a();
                if (bizNotifyTipsInfoA == null) {
                    return false;
                }
                ah0.v.V(new n2(flutterBrandEcsPlugin, bizNotifyTipsInfoA));
                return false;
            }
        };
        this.f62095p = new k3(this);
        this.f62096q = new IListener<BrandEcsDeleteUserNotifyEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin$onDeleteUserListener$1
            {
                this.__eventId = 2094704829;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BrandEcsDeleteUserNotifyEvent event = (BrandEcsDeleteUserNotifyEvent) iEvent;
                o.g(event, "event");
                String str = event.f51359g.f212535a;
                boolean z16 = str == null || str.length() == 0;
                FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f62108d;
                if (z16) {
                    m2.e(flutterBrandEcsPlugin.f62086d, "onDeleteUserListener, username is null", null);
                    return false;
                }
                BrandServiceCallbackApi brandServiceCallbackApi = flutterBrandEcsPlugin.f62088f;
                if (brandServiceCallbackApi != null) {
                    o.d(str);
                    brandServiceCallbackApi.onNotifyFlutterDelete(str, new l3(flutterBrandEcsPlugin, str));
                }
                return true;
            }
        };
        this.f62097r = h.a(new e3(this));
        this.f62098s = h.a(new f3(this));
        this.f62099t = new IListener<EcsTLMockRecCanvasCardEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin$mockRecCanvasEventListener$1
            {
                this.__eventId = -1761743767;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EcsTLMockRecCanvasCardEvent event = (EcsTLMockRecCanvasCardEvent) iEvent;
                o.g(event, "event");
                String frameSetName = event.f51446g.f213571a;
                o.f(frameSetName, "frameSetName");
                if (frameSetName.length() > 0) {
                    String frameSetData = event.f51446g.f213572b;
                    o.f(frameSetData, "frameSetData");
                    if (frameSetData.length() > 0) {
                        String str = this.f62107d.f62086d;
                        String str2 = event.f51446g.f213571a;
                        ((t0) t0.f344539d).B(new i3(event, this.f62107d));
                    }
                }
                return false;
            }
        };
        this.f62100u = new IListener<BizRecommandDeleteCardEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin$deleteRecBrandCardListener$1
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
                    m2.j(this.f62104d.f62086d, "deleteRecBrandCard,cardId:".concat(str), null);
                    ((t0) t0.f344539d).B(new q2(this.f62104d, str));
                }
                return true;
            }
        };
    }

    public final void a(String str, long j16) {
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        p3 p3VarP = ((u1) ((r53.i3) j1.s(r53.i3.class))).ga().p(str);
        if (p3VarP == null) {
            m2.e(this.f62086d, "Conversation is null. Username: " + str, null);
            c(j16);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str);
        intent.putExtra("finish_direct", true);
        intent.putExtra("biz_click_item_unread_count", p3VarP.g1());
        intent.putExtra("msg_local_id", j16);
        intent.putExtra("from_global_search", true);
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void addNewAddress(boolean z16, di5.l callback) {
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void addToGeneralPreload(String url, long j16, long j17, long j18) {
        o.g(url, "url");
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).b(url, (int) j16, (int) j17, (int) j18, new Object[0]);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void addToPreload(String url, long j16, long j17, String str) {
        o.g(url, "url");
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).c(url, (int) j16, (int) j17, str, new Object[0]);
    }

    public final void b(String str, long j16) {
        i8 i8VarN = g0.U0.n(str, j16);
        if (i8VarN == null) {
            return;
        }
        String strJ = i8VarN.j();
        String str2 = this.f62086d;
        if (strJ == null) {
            m2.j(str2, "msgInfo.content is null", null);
            c(j16);
            return;
        }
        String strJ2 = i8VarN.j();
        o.f(strJ2, "getContent(...)");
        m1 m1Var = new m1(0, strJ2, i8VarN.P0(), i8VarN.getMsgId(), str, str);
        int iAa = ((a) ((ui1.l) n0.c(ui1.l.class))).aa(a3.f181960a, m1Var);
        if (iAa == 1) {
            m2.j(str2, "Message handled successfully.", null);
            return;
        }
        if (iAa == 2) {
            c(j16);
            m2.j(str2, "No handle for the message", null);
        } else if (iAa == 3) {
            m2.j(str2, "No handle or action for the message. Proceeding to fallback method.", null);
            c(j16);
        }
    }

    public final void c(long j16) {
        if (this.f62089g != null) {
            boolean z16 = false;
            if (-10 <= j16 && j16 < 100000001) {
                z16 = true;
            }
            if (z16) {
                Intent intent = new Intent();
                intent.putExtra("Chat_User", "BrandEcsTemplateMsg@fakeuser");
                intent.putExtra("finish_direct", true);
                intent.putExtra("key_brand_ecs_template_msg", true);
                intent.putExtra("msg_local_id", j16);
                oq4.l.u(this.f62089g, ".ui.chatting.ChattingUI", intent, null);
            }
        }
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void callAppPay(EcsAppPayInfo payInfo, di5.l callback) {
        o.g(payInfo, "payInfo");
        o.g(callback, "callback");
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void createMagicAdBrandService(long j16) {
        String str = z.f182616a;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void createMagicBrandService(long j16) {
        String str = z.f182616a;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean deleteByMsgId(long j16) {
        ((t0) t0.f344539d).h(new o2(this, j16), "FlutterBizThread");
        return true;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean deleteByTalker(String userName) {
        o.g(userName, "userName");
        d3 d3VarN = ((u1) ((r53.i3) j1.s(r53.i3.class))).fa().n(userName, true);
        vj.o oVarG1 = x2.Ka().g1(userName);
        m2.j(this.f62086d, "deleteByTalker, username = ".concat(userName), null);
        r6 r6Var = (r6) n0.c(r6.class);
        Activity activity = this.f62089g;
        ((f7) r6Var).getClass();
        u0.a(oVarG1, activity, d3VarN, false, 0);
        return true;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void doSearch() {
        r rVar = r.f256012a;
        Context context = a3.f181960a;
        if (!o1.g(0)) {
            m2.e("MicroMsg.BrandEcsFlutterHelper", "fts h5 template not avail", null);
            return;
        }
        boolean zAa = ((a2) ((v0) n0.c(v0.class))).aa(179, 0);
        ((sb0.e3) ((tb0.u0) n0.c(tb0.u0.class))).getClass();
        Intent intentA = mh4.l2.a();
        intentA.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getString(R.string.f48019fh4));
        intentA.putExtra("searchbar_tips", context.getString(R.string.f48019fh4));
        intentA.putExtra("KRightBtn", true);
        intentA.putExtra("ftsneedkeyboard", !zAa);
        intentA.putExtra("publishIdPrefix", "bs");
        intentA.putExtra("ftsbizscene", 179);
        ((sb0.e3) ((tb0.u0) n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(179, true, 0);
        tb0.u0 u0Var = (tb0.u0) n0.c(tb0.u0.class);
        HashMap map = (HashMap) mapB;
        int iD1 = x8.D1((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        ((sb0.e3) u0Var).getClass();
        String strF = mh4.l2.f(iD1);
        map.put("sessionId", strF);
        intentA.putExtra("sessionId", strF);
        StringBuilder sb6 = new StringBuilder();
        ((sb0.e3) ((tb0.u0) n0.c(tb0.u0.class))).getClass();
        sb6.append(mh4.l2.e(mapB, 0));
        sb6.append("&openArticleScene=290");
        intentA.putExtra("rawUrl", sb6.toString());
        intentA.putExtra("ftsInitToSearch", true);
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("key_preload_biz", 4);
        intentA.addFlags(67108864);
        intentA.putExtra("KOpenArticleSceneFromScene", 90);
        oq4.l.y(context, intentA);
        e2.a(179, strF, strF, true, "", 0, "", false, "");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void editAddress(EcsAddressStruct address, boolean z16, di5.l callback) {
        o.g(address, "address");
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void enableGiftPageSwipe() {
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void fetchBEcsStrategy() {
        m2.j(this.f62086d, "fetchBEcsStrategy", null);
        d dVar = d.f417245a;
        m2.j("MicroMsg.BrandServiceStrategyManager", "forceFetchBEcsStrategy, requestType: %d", 767);
        if (((j) ((d2) n0.c(d2.class))).aa()) {
            m2.j("MicroMsg.BrandServiceStrategyManager", "skip forceFetchBEcsStrategy isUseNewEcsInitCgi", null);
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new zd0();
        lVar.f66575b = new ae0();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec/timeline/strategy/ecs_strategy";
        lVar.f66577d = 29476;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        f fVar = oVarA.f66620a.f66594a;
        o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.EcsStrategyReq");
        ((zd0) fVar).f415946d = 767;
        c3.d(oVarA, b.f417243d, false);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void followBizContact(BizRecFollowActionInfo info, di5.l callback) {
        o.g(info, "info");
        o.g(callback, "callback");
        r rVar = r.f256012a;
        v2 v2Var = new v2(callback);
        Context context = a3.f181960a;
        gr.k kVar = (gr.k) n0.c(gr.k.class);
        m mVar = new m(v2Var);
        ((fr.a) kVar).getClass();
        xp4.a aVar = new xp4.a(context, mVar);
        LinkedList linkedList = new LinkedList();
        linkedList.add(261);
        al6 al6Var = new al6();
        String articleUrl = info.getArticleUrl();
        al6Var.f394886e = articleUrl;
        if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).n(info.getArticleUrl())) {
            try {
                al6Var.f394887f = x8.O(Uri.parse(articleUrl).getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 10000);
            } catch (Exception unused) {
            }
        }
        aVar.F = al6Var;
        aVar.b(info.getUsername(), linkedList, false, "");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10298, info.getUsername(), 261);
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            m2.j(this.f62086d, "onNotifyChange obj not String event:%d stg:%s obj:%s", Integer.valueOf(i16), y0Var, obj);
        } else {
            if (f0.f255902a.a("notifyInfo") || f0.f255904c) {
                return;
            }
            h0 h0Var = new h0();
            h0Var.f292782d = obj;
            ah0.v.V(new q3(this, h0Var));
        }
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void getAllAddress(boolean z16, di5.l callback) {
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void getBSPOIInfo(di5.l callback) {
        o.g(callback, "callback");
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        ((g70.f) jVar).getClass();
        boolean zD = pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", true);
        String str = this.f62086d;
        if (!zD) {
            m2.j(str, "getBSPOIInfo no system permission", null);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
            return;
        }
        if (((e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439607r)) {
            kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new w2(this, callback, null), 2, null);
        } else {
            m2.j(str, "getBSPOIInfo no business permission", null);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public BizEnterStatusInfo getBizEnterStatusInfo() {
        BizEnterStatusInfo bizEnterStatusInfo = gu.g0.f255914a;
        gu.g0.f255914a = null;
        gu.g0.f255915b = false;
        return bizEnterStatusInfo;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getBizFinderLivesInfo(boolean z16, di5.l result) {
        o.g(result, "result");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public String getBizImgCacheDirectory() {
        String str = (String) ((n) this.f62097r).getValue();
        o.f(str, "<get-imgCacheDirectory>(...)");
        return str;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public String getBizImgPreviewDirectory() {
        String str = (String) ((n) this.f62098s).getValue();
        o.f(str, "<get-imgPreviewCacheDirectory>(...)");
        return str;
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
        return r.f256012a.b(userName);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getContactInfoBatch(List userNames, di5.l callback) {
        o.g(userNames, "userNames");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new gu.x2(callback, userNames));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getContactInfoOrSync(String username, di5.l callback) {
        o.g(username, "username");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new y2(callback, username));
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public String getDigestContent(long j16) {
        return "";
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public String getEcsGiftImgCacheDirectory() {
        throw new k("An operation is not implemented: Not yet implemented");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd A[LOOP:0: B:11:0x0042->B:27:0x00cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3 A[EDGE_INSN: B:41:0x00d3->B:29:0x00d3 BREAK  A[LOOP:0: B:11:0x0042->B:27:0x00cd], SYNTHETIC] */
    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getFinderLiveInfo(java.util.List r23, boolean r24, di5.l r25) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin.getFinderLiveInfo(java.util.List, boolean, di5.l):void");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getMassSendData(long j16, boolean z16, boolean z17, di5.l callback) {
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new z2(callback, j16, z16, z17));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public NativeBizCreationInfo getNativeBizCreationInfo() {
        return new NativeBizCreationInfo(null, null, 3, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getNetWorkInfo(di5.l result) {
        o.g(result, "result");
        int iFa = ((d63.n) ((c63.f) n0.c(c63.f.class))).fa();
        Result.Companion companion = Result.INSTANCE;
        String strC = w4.c(a3.f181960a);
        Boolean boolValueOf = Boolean.valueOf(iFa == 3 || iFa == 4 || iFa == 5);
        Object objM = j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, Boolean.FALSE);
        o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        result.invoke(Result.m310boximpl(Result.m311constructorimpl(new NetworkInfo(strC, boolValueOf, (Boolean) objM))));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public BizNotifyTipsInfo getNotifyTipsInfo() {
        return r.f256012a.a();
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getOftenReadAccountInfo(String userName, di5.l callback) {
        o.g(userName, "userName");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new gu.a3(callback, userName));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getOftenReadAccountInfoBatch(List userNames, di5.l callback) {
        o.g(userNames, "userNames");
        o.g(callback, "callback");
        ((t0) t0.f344539d).g(new b3(callback, userNames));
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void getRecentBrandServiceInfo(long j16, di5.l callback) {
        o.g(callback, "callback");
        ((t0) t0.f344539d).p(new gu.c3(j16, callback));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void getRecycleCardList(long j16, di5.l callback) {
        o.g(callback, "callback");
        Result.Companion companion = Result.INSTANCE;
        ArrayList arrayList = new ArrayList();
        LinkedList<v95> linkedListA = lk1.b.a(j16);
        ArrayList arrayList2 = new ArrayList(d0.q(linkedListA, 10));
        for (v95 v95Var : linkedListA) {
            arrayList2.add(new RecycleCardPigeon(v95Var.f412358d, Long.valueOf(v95Var.f412359e), Long.valueOf(v95Var.f412360f), v95Var.f412361g, v95Var.f412362h));
        }
        arrayList.addAll(arrayList2);
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public String getSearchtExtraSessionData() {
        throw new k("An operation is not implemented: Not yet implemented");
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

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoBizTestUI() {
        Activity activity;
        if (!a0.f423968a.a() || (activity = this.f62089g) == null) {
            return;
        }
        oq4.l.h(activity, "brandecs", "com.tencent.mm.feature.brandecs.timeline.ui.EcsTLTestUI");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoChattingUI(BizChattingJumpInfo jumpInfo) {
        o.g(jumpInfo, "jumpInfo");
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        boolean z16 = jumpInfo.getUserName().length() == 0;
        String str = this.f62086d;
        if (z16) {
            m2.e(str, "userName should not be null", null);
            return;
        }
        p3 p3VarP = ((u1) ((r53.i3) j1.s(r53.i3.class))).ga().p(jumpInfo.getUserName());
        if (p3VarP == null) {
            m2.e(str, "conversation is null. username: %s", jumpInfo.getUserName());
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", jumpInfo.getUserName());
        intent.putExtra("finish_direct", true);
        intent.putExtra("biz_click_item_unread_count", p3VarP != null ? p3VarP.g1() : 0);
        Long clickPos = jumpInfo.getClickPos();
        intent.putExtra("biz_click_item_position", (clickPos != null ? clickPos.longValue() : 0L) + 1);
        Long chattingSubScene = jumpInfo.getChattingSubScene();
        intent.putExtra("KOpenArticleSceneFromScene", chattingSubScene != null ? (int) chattingSubScene.longValue() : 10000);
        Long openChattingFromScene = jumpInfo.getOpenChattingFromScene();
        intent.putExtra("specific_chat_from_scene", openChattingFromScene != null ? (int) openChattingFromScene.longValue() : 0);
        Long msgLocalId = jumpInfo.getMsgLocalId();
        if ((msgLocalId != null ? msgLocalId.longValue() : 0L) > 0) {
            intent.putExtra("msg_local_id", jumpInfo.getMsgLocalId());
            intent.putExtra("from_global_search", true);
        }
        oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void gotoChattingWithLocalId(String userName, long j16, long j17, boolean z16, di5.l callback) {
        o.g(userName, "userName");
        o.g(callback, "callback");
        try {
            if (((int) j17) == -1) {
                c(j16);
            } else if (z16) {
                a(userName, j16);
            } else {
                b(userName, j16);
            }
        } catch (Exception e16) {
            m2.n(this.f62086d, e16, "gotoChattingWithLocalId", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b8  */
    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gotoFinder(com.tencent.pigeon.biz_base.BizFinderJumpInfo r19) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin.gotoFinder(com.tencent.pigeon.biz_base.BizFinderJumpInfo):void");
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

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void gotoMyFollowBrandServiceList(long j16) {
        m2.j(this.f62086d, "gotoMyFollowBrandServiceList", null);
        Intent intent = new Intent();
        intent.putExtra("intent_service_type", 1);
        intent.putExtra("intent_should_show_search", true);
        intent.putExtra("intent_should_show_menu", false);
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        oq4.l.j(context, "brandservice", ".ui.BrandServiceIndexUI", intent, null);
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void gotoMyNotiList(long j16) {
        m2.j(this.f62086d, "gotoMyNotiList", null);
        Activity activity = this.f62089g;
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", "BrandEcsTemplateMsg@fakeuser");
        intent.putExtra("finish_direct", true);
        intent.putExtra("key_brand_ecs_template_msg", true);
        oq4.l.u(activity, ".ui.chatting.ChattingUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void gotoOldList(long j16, long j17) {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("biz_from_scene", 2);
        intent.putExtra("biz_time_line_line_session_id", (int) j16);
        intent.putExtra("biz_enter_source", (int) j17);
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        oq4.l.u(context, ".ui.brandservice.BrandServiceNotifyUI", intent, null);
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
        String userName = info.getUserName();
        if (userName != null && !wk5.n0.K(userName)) {
            z16 = false;
        }
        if (!z16) {
            ((u1) ((r53.i3) j1.s(r53.i3.class))).ga().d0(info.getUserName());
        }
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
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
        e eVar = new e(null, 0, 1210, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388601, null);
        eVar.f421313s.f421319b = true;
        ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).G(eVar, arrayList);
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void handlePreloadLivesData(List data) {
        o.g(data, "data");
        Iterator it = data.iterator();
        while (it.hasNext()) {
            String exportId = (String) it.next();
            av.r rVar = (av.r) n0.c(av.r.class);
            rVar.getClass();
            o.g(exportId, "exportId");
            if (((FinderObject) rVar.f9472d.get(exportId)) == null) {
                bv4.m mVarC = n0.c(s00.x0.class);
                o.f(mVarC, "getService(...)");
                s00.x0.kf((s00.x0) mVarC, 0L, "", 65, 2, "", true, null, 0L, null, false, false, exportId, null, 0, 10176, null).j().K(new gu.d3(exportId));
            }
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean hasMinimizeArticle(String url) {
        o.g(url, "url");
        return false;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean hasMinimizeFinder(String finderObjectId) {
        o.g(finderObjectId, "finderObjectId");
        return false;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean isFinderContactFollow(String finderUsername) {
        o.g(finderUsername, "finderUsername");
        ((u12.h) ((m00.g0) n0.c(m00.g0.class))).getClass();
        s1 s1VarB = b32.h.f11556a.b(finderUsername);
        return !((s1VarB == null || s1VarB.field_follow_Flag == s1.G2) ? false : true);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean isLiveBarItemExposured(String userName, String finderId) {
        o.g(userName, "userName");
        o.g(finderId, "finderId");
        String str = z.f182616a;
        return false;
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public long isOpenSceneLocation() {
        return ((e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439607r) ? 1L : 0L;
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public long isOpenSystemLocation() {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        ((g70.f) jVar).getClass();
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
        Long mediaType = info.getMediaType();
        intent.putExtra("key_need_related_list", (mediaType != null && mediaType.longValue() == 9) ? 1 : 0);
        intent.putExtra("from_user", info.getEncryptUsername());
        intent.putExtra("allow_pull_top", true);
        intent.putExtra("key_extra_info", info.getReportInfo());
        Long currentPlayMs = info.getCurrentPlayMs();
        if ((currentPlayMs != null ? currentPlayMs.longValue() : -1L) >= 0) {
            intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", info.getCurrentPlayMs());
        }
        if (((f5) n0.c(f5.class)) != null) {
            a1 a1Var = a1.f11528a;
            Context context = this.f62089g;
            if (context == null) {
                context = a3.f181960a;
            }
            o.d(context);
            Boolean boolIsLandscapeVideo = info.isLandscapeVideo();
            a1Var.J(26, 2, 25, context, intent, null, boolIsLandscapeVideo != null ? boolIsLandscapeVideo.booleanValue() : false);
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
        w0Var.f275965i = new g3(bundle);
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        w0Var.f275975s = appBrandLaunchReferrer;
        appBrandLaunchReferrer.f72895e = bundle.getAppid();
        w0Var.f275975s.f72896f = bundle.getReferrer_info_extra_data();
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f62089g, w0Var);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void launchSearch(String extData, di5.l callback) {
        o.g(extData, "extData");
        o.g(callback, "callback");
        throw new k("An operation is not implemented: Not yet implemented");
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

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void markBoxUnwrap(String str, long j16) {
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void markLiveBarItemExposured(String userName, String finderId) {
        o.g(userName, "userName");
        o.g(finderId, "finderId");
        String str = z.f182616a;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void markOftenReadAccountExpiredIfNeed(String username) {
        o.g(username, "username");
        p3 p3VarP = ((u1) ((r53.i3) j1.s(r53.i3.class))).ga().p(username);
        if (p3VarP != null) {
            p3VarP.b2(0);
            ((u1) ((r53.i3) j1.s(r53.i3.class))).ga().Y(p3VarP, username);
        }
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void nativeRouter(EcsNativeRouterRequest request, di5.l callback) {
        o.g(request, "request");
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void notifyRecycleCardResult(byte[] retBuffer, di5.l callback) {
        o.g(retBuffer, "retBuffer");
        o.g(callback, "callback");
        String str = z.f182616a;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        o.g(binding, "binding");
        m2.j(this.f62086d, "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        this.f62089g = activity;
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.a(this);
        }
        r rVar = r.f256012a;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        BizBaseApi.Companion companion = BizBaseApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizBaseApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BrandServiceApi.Companion companion2 = BrandServiceApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        BrandServiceApi.Companion.setUp$default(companion2, binaryMessenger2, this, null, 4, null);
        EcsNativeApi.Companion companion3 = EcsNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger3 = binding.getBinaryMessenger();
        o.f(binaryMessenger3, "getBinaryMessenger(...)");
        EcsNativeApi.Companion.setUp$default(companion3, binaryMessenger3, this, null, 4, null);
        BinaryMessenger binaryMessenger4 = binding.getBinaryMessenger();
        o.f(binaryMessenger4, "getBinaryMessenger(...)");
        this.f62087e = new BizBaseCallbackApi(binaryMessenger4, null, 2, null);
        BinaryMessenger binaryMessenger5 = binding.getBinaryMessenger();
        o.f(binaryMessenger5, "getBinaryMessenger(...)");
        this.f62088f = new BrandServiceCallbackApi(binaryMessenger5, null, 2, null);
        BinaryMessenger binaryMessenger6 = binding.getBinaryMessenger();
        o.f(binaryMessenger6, "getBinaryMessenger(...)");
        new BizPerformanceReportEvent(binaryMessenger6, null, 2, null);
        this.f62090h = new l();
        IListener iListener = this.f62094o;
        if (iListener != null) {
            iListener.alive();
        }
        ((u1) ((r53.i3) j1.s(r53.i3.class))).ga().a(this.f62095p);
        this.f62092m.alive();
        this.f62093n.alive();
        this.f62091i.alive();
        this.f62099t.alive();
        this.f62100u.alive();
        IListener iListener2 = this.f62096q;
        if (iListener2 != null) {
            iListener2.alive();
        }
        ((u1) ((r53.i3) j1.s(r53.i3.class))).fa().a(this);
        m2.j(this.f62086d, "onAttachedToEngine callback:" + this.f62087e + ", brandServiceCallback:" + this.f62088f, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onClickNotifyTips() {
        Activity activity = this.f62089g;
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", "BrandEcsTemplateMsg@fakeuser");
        intent.putExtra("finish_direct", true);
        intent.putExtra("key_brand_ecs_template_msg", true);
        oq4.l.u(activity, ".ui.chatting.ChattingUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onClickSearchBar() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        androidx.lifecycle.o lifecycle;
        com.tencent.wechat.aff.brand_service.u uVarB;
        String str = this.f62086d;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        Activity activity = this.f62089g;
        sb6.append(activity != null ? Boolean.valueOf(activity.isFinishing()) : null);
        m2.j(str, sb6.toString(), null);
        Activity activity2 = this.f62089g;
        if (activity2 != null && activity2.isFinishing()) {
            r rVar = r.f256012a;
            f0 f0Var = f0.f255902a;
            i1.f183475e = false;
            if (rVar.f() && (uVarB = cv.n2.f206282a.b()) != null) {
                uVarB.l(c0.f255881a);
            }
            f0.f255903b = true;
            f0.f255905d = System.currentTimeMillis();
            f0.f255906e = false;
            long jC = i1.c() * 1000;
            if (c1.f378898a.g(new RepairerConfigEcsDestroyFlutterImmediately()) == 1) {
                m2.j("MicroMsg.BrandServiceFlutterInstantsHelper", "onUIDestroy kill Flutter engine due to isEnableDestroyFlutterImmediately=true", null);
                jC = 0;
            }
            m2.j("MicroMsg.BrandServiceFlutterInstantsHelper", "onUIDestroy startTimer delay=" + jC, null);
            long j16 = f0.f255905d;
            rd5.u0 u0Var = t0.f344539d;
            gu.d0 d0Var = new gu.d0(j16, "Timer");
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.w(d0Var, jC, null);
            ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(f0.f255910i);
            d dVar = d.f417245a;
            this.f62089g = null;
        }
        Activity activity3 = this.f62089g;
        MMActivity mMActivity = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
        if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.c(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f62089g = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        BizBaseApi.Companion companion = BizBaseApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizBaseApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        BrandServiceApi.Companion companion2 = BrandServiceApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        BrandServiceApi.Companion.setUp$default(companion2, binaryMessenger2, null, null, 4, null);
        EcsNativeApi.Companion companion3 = EcsNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger3 = binding.getBinaryMessenger();
        o.f(binaryMessenger3, "getBinaryMessenger(...)");
        EcsNativeApi.Companion.setUp$default(companion3, binaryMessenger3, null, null, 4, null);
        IListener iListener = this.f62094o;
        if (iListener != null) {
            iListener.dead();
        }
        ((u1) ((r53.i3) j1.s(r53.i3.class))).ga().e(this.f62095p);
        this.f62092m.dead();
        this.f62093n.dead();
        this.f62091i.dead();
        this.f62099t.dead();
        this.f62100u.dead();
        IListener iListener2 = this.f62096q;
        if (iListener2 != null) {
            iListener2.dead();
        }
        ((u1) ((r53.i3) j1.s(r53.i3.class))).fa().e(this);
        this.f62087e = null;
        this.f62088f = null;
        l lVar = this.f62090h;
        if (lVar != null) {
            try {
                kotlinx.coroutines.q2 q2Var = lVar.f447459a;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                kotlinx.coroutines.y0.e(lVar.f447462d, null, 1, null);
                lVar.f447461c = null;
                lVar.f447460b = null;
            } catch (Exception e16) {
                m2.e("FlutterBSGetPoiHelper", "release failed: " + e16.getMessage(), null);
            }
        }
        this.f62090h = null;
        m2.j(this.f62086d, "onDetachedFromEngine", null);
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void onEcsGiftResendCompleted(EcsNativeGiftResendResult result) {
        o.g(result, "result");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public boolean onExpand(long j16) {
        ((t0) t0.f344539d).h(new m3(j16), "FlutterBizThread");
        return true;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onExposed(long j16, String userName, boolean z16, boolean z17) {
        o.g(userName, "userName");
        ((t0) t0.f344539d).h(new n3(z17, userName), "FlutterBizThread");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onMinimizeArticle(BizMinimizeInfo info) {
        o.g(info, "info");
        m2.j(this.f62086d, "onMinimizeArticle url = " + info.getUrl(), null);
        eg4 eg4Var = new eg4();
        p53.u0 u0Var = (p53.u0) n0.c(p53.u0.class);
        String userName = info.getUserName();
        ((o53.a) u0Var).getClass();
        String strC = x1.c(userName);
        ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        q0 q0VarQ0 = b1.ma().q0(info.getUserName());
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
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new o3(eg4Var, info, this, gx6Var, null), 3, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void onMinimizeFinder(BizFinderPigeonInfo info) throws JSONException, Resources.NotFoundException {
        o.g(info, "info");
        m2.j(this.f62086d, "doFinderMultiTask, objectId = " + info.getObjectId(), null);
        bv4.m mVarC = n0.c(f5.class);
        o.f(mVarC, "getService(...)");
        f5 f5Var = (f5) mVarC;
        Activity activity = this.f62089g;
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
        f5.Y4(f5Var, activity, jY, str, str2, str3, str4, finderDuration != null ? finderDuration.longValue() : 0L, 0, 0L, "", 384, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f62089g = binding.getActivity();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, androidx.lifecycle.m event) {
        Context context;
        Context context2;
        o.g(source, "source");
        o.g(event, "event");
        String str = this.f62086d;
        m2.j(str, "onStateChanged() event = " + event, null);
        if (event == androidx.lifecycle.m.ON_RESUME && (context2 = a3.f181960a) != null) {
            try {
                ((a15.c0) ((b2) n0.c(b2.class))).aa(context2, this);
            } catch (Exception e16) {
                m2.s(str, "registerScreenShotCallback fail e:%s", e16.getMessage());
            }
        }
        if (event != androidx.lifecycle.m.ON_PAUSE || (context = a3.f181960a) == null) {
            return;
        }
        try {
            ((a15.c0) ((b2) n0.c(b2.class))).fa(context, this);
        } catch (Exception e17) {
            m2.s(str, "unregisterScreenShotCallback fail e:%s", e17.getMessage());
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void openFinderContact(BizFinderPigeonInfo info) {
        o.g(info, "info");
        Intent intent = new Intent();
        intent.putExtra("finder_username", info.getEncryptUsername());
        ((w6) ((f5) n0.c(f5.class))).Rb(26, 2, 32, intent);
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        Context context = this.f62089g;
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

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void openPublishPage(byte[] jumpParams) throws JSONException {
        JSONObject jSONObject;
        o.g(jumpParams, "jumpParams");
        xj.k kVar = (xj.k) n0.c(xj.k.class);
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        t3 t3Var = new t3(this);
        sv.n nVar = (sv.n) kVar;
        nVar.getClass();
        try {
            jSONObject = new JSONObject(new String(jumpParams, wk5.c.f393260a));
        } catch (Exception e16) {
            m2.n("MircoMsg.BizPublishImageExternalService", e16, "makeWeAppOpenBundle parse error", new Object[0]);
            jSONObject = new JSONObject();
        }
        nVar.aa(context, jSONObject, null, t3Var);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void openUrl(BizArticleInfo info) {
        o.g(info, "info");
        r rVar = r.f256012a;
        Context context = this.f62089g;
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.BrandEcsFlutterHelper", "onWebViewClick = %d", Long.valueOf(jCurrentTimeMillis));
        Intent intent = new Intent();
        Long openScene = info.getOpenScene();
        o.d(openScene);
        int iLongValue = (int) openScene.longValue();
        Long subScene = info.getSubScene();
        o.d(subScene);
        int iLongValue2 = (int) subScene.longValue();
        intent.putExtra("message_id", info.getMsgId());
        intent.putExtra("srcUsername", info.getUserName());
        intent.putExtra("srcDisplayname", info.getNickName());
        intent.putExtra("geta8key_username", info.getUserName());
        intent.putExtra("geta8key_scene", 56);
        intent.putExtra(com.tencent.mm.ui.x2.f199141j, info.getItemShowType());
        intent.putExtra("start_activity_time", jCurrentTimeMillis);
        Bundle bundle = new Bundle();
        d3 d3VarN = ((u1) ((r53.i3) j1.s(r53.i3.class))).fa().n(info.getUserName(), true);
        bundle.putInt("snsWebSource", (d3VarN == null || !d3VarN.o2()) ? 0 : 4);
        intent.putExtra("msg_id", info.getMsgId());
        intent.putExtra("msg_talker", "talker-ignore");
        intent.putExtra("KPublisherId", "msg_" + info.getMsgId());
        intent.putExtra("pre_username", info.getUserName());
        intent.putExtra("prePublishId", "msg_" + info.getSvrId());
        intent.putExtra("preUsername", info.getUserName());
        intent.putExtra("preChatName", info.getUserName());
        intent.putExtra("preChatTYPE", 7);
        intent.putExtra("preMsgIndex", info.getPosInCard());
        String userName = info.getUserName();
        Bundle bundle2 = new Bundle();
        bundle2.putString("share_report_pre_msg_url", info.getUrl());
        bundle2.putString("share_report_pre_msg_title", info.getTitle());
        bundle2.putString("share_report_pre_msg_icon_url", info.getCoverUrl());
        bundle2.putString("share_report_pre_msg_appid", "");
        bundle2.putInt("share_report_from_scene", 5);
        bundle2.putString("share_report_biz_username", userName);
        intent.putExtras(bundle2);
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("message_index", info.getPosInCard());
        intent.putExtra("from_scence", 1);
        intent.putExtra("mode", 1);
        String rankSessionId = info.getRankSessionId();
        String url = info.getUrl();
        o.d(url);
        int i16 = (int) (jCurrentTimeMillis / 1000);
        Long pos = info.getPos();
        int iLongValue3 = pos != null ? (int) pos.longValue() : -1;
        Long bizFinderEnterId = info.getBizFinderEnterId();
        String strC = rn0.f0.c(url, iLongValue, iLongValue2, i16, null, "", iLongValue3, bizFinderEnterId != null ? (int) bizFinderEnterId.longValue() : -1, rankSessionId, "", 0);
        m2.j("MicroMsg.BrandEcsFlutterHelper", "openUrl:%s", strC);
        intent.putExtra("rawUrl", strC);
        intent.putExtra("webpageTitle", info.getTitle());
        intent.putExtra("thumbUrl", info.getCoverUrl());
        intent.addFlags(536870912);
        sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
        Long itemShowType = info.getItemShowType();
        o.d(itemShowType);
        if (((rj1.f0) uVar).M(context, strC, (int) itemShowType.longValue(), true, iLongValue, iLongValue2, intent)) {
            return;
        }
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void preloadFinderDataItems(List finderExportIdList, di5.l callback) {
        o.g(finderExportIdList, "finderExportIdList");
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void publishEcsGiftOpenEvent(long j16, String eventId, String str, di5.l callback) {
        o.g(eventId, "eventId");
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void publishEscGiftNotifyEvent(long j16, String str) {
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void quickShareEcsProductCommentDetail(BrandEcsProductCommentDetailItem item, String toUser) {
        o.g(item, "item");
        o.g(toUser, "toUser");
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void removeMinimizeArticle(String url) {
        o.g(url, "url");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void removeMinimizeFinder(String finderObjectId) {
        o.g(finderObjectId, "finderObjectId");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void requestFinderLiveStats(String finder_export_id, long j16, di5.l result) {
        o.g(finder_export_id, "finder_export_id");
        o.g(result, "result");
        bv4.m mVarC = n0.c(s00.x0.class);
        o.f(mVarC, "getService(...)");
        s00.x0.kf((s00.x0) mVarC, 0L, "", 65, 2, "", true, null, 0L, null, false, false, finder_export_id, null, 0, 10176, null).j().K(new u3(result, this));
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void requestLocationAuth(di5.l callback) {
        o.g(callback, "callback");
        Activity activity = this.f62089g;
        String str = this.f62086d;
        if (activity == null) {
            m2.j(str, "[BRS]requestLocationAuth, activity is null", null);
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
            return;
        }
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Activity activity2 = this.f62089g;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(activity2, "android.permission.ACCESS_FINE_LOCATION", true)) {
            Result.Companion companion2 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
            m2.j(str, "[BRS]requestLocationAuth missing system location permission", null);
            return;
        }
        yt4.n0 n0Var = (yt4.n0) n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.LOCAION;
        yt4.g0 g0Var = yt4.g0.f439607r;
        if (((e1) n0Var).sa(h0Var, g0Var)) {
            Result.Companion companion3 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
            m2.j(str, "[BRS]requestLocationAuth already has business location permission", null);
            return;
        }
        if (((Boolean) this.f62101v.b(this, f62085w[0])).booleanValue()) {
            m2.j(str, "[BRS]requestLocationAuth user rejected poi popup", null);
            Result.Companion companion4 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
        } else {
            ((e1) ((yt4.n0) n0.c(yt4.n0.class))).fa(this.f62089g, h0Var, g0Var, new v3(this, callback));
        }
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void resetRedDot() {
        r rVar = r.f256012a;
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void saveFinderLivesInfoBatch(List infos, di5.l callback) {
        o.g(infos, "infos");
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void saveLocalOftenReadInfo(byte[] infoBuffer, di5.l callback) {
        o.g(infoBuffer, "infoBuffer");
        o.g(callback, "callback");
        String str = z.f182616a;
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void selectAddress(boolean z16, di5.l callback) {
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void selectContact(di5.l callback) {
        o.g(callback, "callback");
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void sendLocalGiftMessage(String str, String str2, di5.l callback) {
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void setPayStatus(String url, boolean z16) {
        o.g(url, "url");
        bk1.a.f16586a.e(url, z16);
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void shareEcsProductCommentDetail(BrandEcsProductCommentDetailItem item) {
        o.g(item, "item");
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        ah0.v.V(new s3(this));
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void tryPreloadFinderVideo(String exportId, String nonceId, String objectId, di5.l callback) {
        o.g(exportId, "exportId");
        o.g(nonceId, "nonceId");
        o.g(objectId, "objectId");
        o.g(callback, "callback");
        bv4.m mVarC = n0.c(d6.class);
        o.f(mVarC, "getService(...)");
        d6.lf((d6) mVarC, exportId, nonceId, 162, 1, 0, 16, null);
        m2.j(this.f62086d, "tryPreloadFinderVideo exportId=" + exportId + " nonceId=" + nonceId + " objectId=" + objectId, null);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void unfollowFinderContact(BizFinderPigeonInfo info) {
        o.g(info, "info");
        String objectId = info.getObjectId();
        long jY = !(objectId == null || objectId.length() == 0) ? ah0.v.Y(info.getObjectId()) : 0L;
        String encryptUsername = info.getEncryptUsername();
        if (x8.K0(encryptUsername)) {
            m2.s(this.f62086d, "unfollow finder contact fail, encryptUsername is empty!", null);
            return;
        }
        f5 f5Var = (f5) n0.c(f5.class);
        o.d(encryptUsername);
        ((w6) f5Var).jh(encryptUsername, jY);
    }

    @Override // com.tencent.pigeon.biz_base.BizBaseApi
    public void updateBizFinderLivesInfo(List usernameList, di5.l callback) {
        o.g(usernameList, "usernameList");
        o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void updateEcsGiftMsgStatus(String giftMsgId, EcsGiftStatusInfoForUpdate statusInfo, di5.l callback) {
        o.g(giftMsgId, "giftMsgId");
        o.g(statusInfo, "statusInfo");
        o.g(callback, "callback");
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.brand_service.BrandServiceApi
    public void updateNotifyMsgDigest(long j16, List nativeLocalIdList) {
        boolean z16;
        o.g(nativeLocalIdList, "nativeLocalIdList");
        List list = p.f386170a;
        ((t0) t0.f344539d).A("BrandEcsNotifyTimerMgr");
        ((t0) t0.f344539d).h(new vu.o(nativeLocalIdList, j16), "BrandEcsNotifyTimerMgr");
        if (nativeLocalIdList.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = nativeLocalIdList.iterator();
            while (it.hasNext()) {
                if (!p.f386170a.contains((String) it.next())) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (z16) {
            m2.j("BrandEcsNotifyTimerMgr", "[BRS BSNotifyTimerMgr] scheduleNotifyMsg has same list, return", null);
            return;
        }
        Date date = new Date(System.currentTimeMillis() + (j16 * 60 * 1000));
        long time = date.getTime() - System.currentTimeMillis();
        m2.j("BrandEcsNotifyTimerMgr", "[BRS BSNotifyTimerMgr] interval: " + time + "\uff0cnewFireDate: " + date + " , nativeLocalIdList.count: " + nativeLocalIdList.size() + "\uff0c lastLocalIdList.count: " + p.f386170a.size(), null);
        p.f386170a = nativeLocalIdList;
        ((t0) t0.f344539d).A("BrandEcsNotifyTimerMgrUpdateDigest");
        ((t0) t0.f344539d).k(vu.m.f386165d, time, "BrandEcsNotifyTimerMgrUpdateDigest");
    }

    @Override // com.tencent.pigeon.ecs.EcsNativeApi
    public void openUrl(String str) {
        throw new k("An operation is not implemented: Not yet implemented");
    }
}
