package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderEnterSharedCardStruct;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import gf5.kb0;
import gf5.vc0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import wq4.a72;
import wq4.a96;
import wq4.bx3;
import wq4.ev6;
import wq4.jp1;
import wq4.kw5;
import wq4.l94;
import wq4.m52;
import wq4.nm2;
import wq4.o15;
import wq4.po0;
import wq4.q84;
import wq4.r50;
import wq4.rm2;
import wq4.s12;
import wq4.sv5;
import wq4.um2;
import wq4.z04;
import wq4.zg0;
import wq4.zx3;

/* loaded from: classes4.dex */
public class rw {
    public static int A;
    public static com.tencent.mm.plugin.sns.model.k4 B;
    public static long C;
    public static final View.OnClickListener D = new ox();

    /* renamed from: a */
    public final yx f160488a;

    /* renamed from: b */
    public final Context f160489b;

    /* renamed from: c */
    public com.tencent.mm.ui.widget.dialog.r3 f160490c;

    /* renamed from: d */
    public final View.OnClickListener f160491d = new sx(this);

    /* renamed from: e */
    public final View.OnClickListener f160492e = new tx(this);

    /* renamed from: f */
    public final View.OnClickListener f160493f = new ux(this);

    /* renamed from: g */
    public final View.OnClickListener f160494g = new wx(this);

    /* renamed from: h */
    public final View.OnClickListener f160495h = new xx(this);

    /* renamed from: i */
    public final View.OnClickListener f160496i = new sw(this);

    /* renamed from: j */
    public final View.OnClickListener f160497j = new tw(this);

    /* renamed from: k */
    public final View.OnClickListener f160498k = new uw(this);

    /* renamed from: l */
    public final View.OnClickListener f160499l;

    /* renamed from: m */
    public final View.OnClickListener f160500m;

    /* renamed from: n */
    public final View.OnClickListener f160501n;

    /* renamed from: o */
    public final View.OnClickListener f160502o;

    /* renamed from: p */
    public final View.OnClickListener f160503p;

    /* renamed from: q */
    public final View.OnClickListener f160504q;

    /* renamed from: r */
    public final View.OnClickListener f160505r;

    /* renamed from: s */
    public final View.OnClickListener f160506s;

    /* renamed from: t */
    public final View.OnClickListener f160507t;

    /* renamed from: u */
    public final View.OnClickListener f160508u;

    /* renamed from: v */
    public final View.OnClickListener f160509v;

    /* renamed from: w */
    public final View.OnClickListener f160510w;

    /* renamed from: x */
    public final View.OnClickListener f160511x;

    /* renamed from: y */
    public final View.OnClickListener f160512y;

    /* renamed from: z */
    public final View.OnClickListener f160513z;

    public rw(Context context, yx yxVar, int i16, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        new xw(this);
        this.f160499l = new yw(this);
        this.f160500m = new zw(this);
        this.f160501n = new rw$$c();
        this.f160502o = new ax(this);
        this.f160503p = new bx(this);
        this.f160504q = new cx(this);
        this.f160505r = new dx(this);
        this.f160506s = new fx(this);
        this.f160507t = new gx(this);
        this.f160508u = new hx(this);
        new ix(this);
        this.f160509v = new jx(this);
        this.f160510w = new kx(this);
        this.f160511x = new lx(this);
        this.f160512y = new mx(this);
        this.f160513z = new qx(this);
        this.f160489b = context;
        this.f160488a = yxVar;
        A = i16;
        B = k4Var;
    }

    public static void A(View view) throws JSONException {
        String str;
        String strReplace;
        String string;
        SnsMethodCalculate.markStartTimeMs("jumpToFinderLivePage", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        if (view.getTag() != null && (view.getTag() instanceof TimeLineObject)) {
            final TimeLineObject timeLineObject = (TimeLineObject) view.getTag();
            Context context = view.getContext();
            final long jE0 = pw3.x0.E0(timeLineObject.ContentObj.f408758s.getString(0));
            final long jE02 = pw3.x0.E0(timeLineObject.ContentObj.f408758s.getString(2));
            if (jE0 != 0 && jE02 != 0) {
                ImageView imageView = (ImageView) view.findViewById(R.id.n8n);
                Boolean boolValueOf = Boolean.valueOf(((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).ma());
                if (boolValueOf.booleanValue()) {
                    s12 s12Var = timeLineObject.ContentObj.f408758s;
                    SnsMethodCalculate.markStartTimeMs("getStreamUrl", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                    if (((jp1) s12Var.getCustom(24)) == null || ((jp1) s12Var.getCustom(24)).getInteger(42) == 1 || s12Var.getInteger(13) != 1) {
                        SnsMethodCalculate.markEndTimeMs("getStreamUrl", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                        string = "";
                        str = string;
                    } else {
                        string = ((jp1) s12Var.getCustom(24)).getString(3) != null ? ((jp1) s12Var.getCustom(24)).getString(3) : "";
                        SnsMethodCalculate.markEndTimeMs("getStreamUrl", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                        str = string;
                    }
                } else {
                    str = "";
                }
                boolean zCa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ca(timeLineObject.ContentObj.f408758s.getString(1), view.findViewById(R.id.f4x), view.findViewById(R.id.f7y), jE0);
                boolean zJe = ((jp1) timeLineObject.ContentObj.f408758s.getCustom(24)) != null ? ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je((jp1) timeLineObject.ContentObj.f408758s.getCustom(24), "timeline") : ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).mc(jE0), "timeline");
                if (zCa && !zJe) {
                    SnsMethodCalculate.markStartTimeMs("jumpToReplayLive", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                    final Context context2 = view.getContext();
                    int integer = timeLineObject.ContentObj.f408758s.getInteger(22);
                    int i16 = ((integer == 2 || integer == 8 || integer == 16) || timeLineObject.ContentObj.f408758s.getInteger(22) == 6) ? 1 : 2;
                    final String str2 = oa.a.SHARE;
                    ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ba(false, jE02, oa.a.SHARE, i16, 3);
                    com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class));
                    oh5.o oVar = (oh5.o) v4Var.f63092g.get(Long.valueOf(jE0));
                    int i17 = pp2.r.f329564b;
                    if (i17 <= 0) {
                        i17 = x52.nl.E2;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "jumpToReplayLive fluentSwitch " + boolValueOf + " validStatus = " + Boolean.valueOf(v4Var.ge(oVar, i17 * 1000)), null);
                    if (imageView == null || !boolValueOf.booleanValue()) {
                        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                        ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).aa(v52.p3.f378610a.b(null, oa.a.SHARE, 3), context2, jE02, jE0, timeLineObject.ContentObj.f408758s.getString(1), timeLineObject.ContentObj.f408758s.getString(12), timeLineObject.ContentObj.f408758s.getString(4), "", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                    } else if (((f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class))).q9()) {
                        y00.n0 n0Var = (y00.n0) bv4.n0.c(y00.n0.class);
                        HashMap map = new HashMap();
                        map.put("key_enter_type", 1);
                        final s12 s12Var2 = timeLineObject.ContentObj.f408758s;
                        map.put("liveUrl", str);
                        f82.j0 j0Var = (f82.j0) n0Var;
                        map.put("liveSdkChannelParams", j0Var.fa((jp1) s12Var2.getCustom(24)));
                        map.put("playerInfoData", j0Var.ga(str, s12Var2.getString(3) == null ? "" : s12Var2.getString(3), jE0, jE02, (jp1) s12Var2.getCustom(24)));
                        j0Var.ma((AppCompatActivity) context2, jE02, imageView, new Rect(), map, new di5.p(str2, jE02, context2, jE0, s12Var2, timeLineObject) { // from class: com.tencent.mm.plugin.sns.ui.rw$$d

                            /* renamed from: d, reason: collision with root package name */
                            public final /* synthetic */ long f160519d;

                            /* renamed from: e, reason: collision with root package name */
                            public final /* synthetic */ Context f160520e;

                            /* renamed from: f, reason: collision with root package name */
                            public final /* synthetic */ long f160521f;

                            /* renamed from: g, reason: collision with root package name */
                            public final /* synthetic */ s12 f160522g;

                            /* renamed from: h, reason: collision with root package name */
                            public final /* synthetic */ TimeLineObject f160523h;

                            {
                                this.f160519d = jE02;
                                this.f160520e = context2;
                                this.f160521f = jE0;
                                this.f160522g = s12Var2;
                                this.f160523h = timeLineObject;
                            }

                            @Override // di5.p
                            public final Object invoke(Object obj, Object obj2) {
                                long j16 = this.f160519d;
                                Context context3 = this.f160520e;
                                long j17 = this.f160521f;
                                SnsMethodCalculate.markStartTimeMs("lambda$jumpToReplayLive$1", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                                Intent intentB = v52.p3.f378610a.b((Intent) obj2, oa.a.SHARE, 3);
                                intentB.putExtra("CURRENT_FEED_ID", j16);
                                intentB.putExtra("LAUNCH_WITH_ANIM", true);
                                zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
                                s12 s12Var3 = this.f160522g;
                                ((v52.y4) i0Var).aa(intentB, context3, j16, j17, s12Var3.getString(3) == null ? "" : s12Var3.getString(3), s12Var3.getString(12) == null ? "" : s12Var3.getString(12), this.f160523h.ContentObj.f408758s.getString(4), "", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                                SnsMethodCalculate.markEndTimeMs("lambda$jumpToReplayLive$1", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                                return null;
                            }
                        });
                    } else {
                        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                        final Intent intentB = v52.p3.f378610a.b(null, oa.a.SHARE, 3);
                        pp2.d7 d7Var = (pp2.d7) bv4.n0.c(pp2.d7.class);
                        up2.a aVar = up2.a.f374661o;
                        ViewGroup viewGroup = (ViewGroup) imageView.getParent();
                        pp2.d7 d7Var2 = (pp2.d7) bv4.n0.c(pp2.d7.class);
                        jp1 jp1Var = (jp1) timeLineObject.ContentObj.f408758s.getCustom(24);
                        ((dz0.m7) d7Var2).getClass();
                        up2.b bVarSa = ((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).sa(view.getContext(), ((dz0.m7) d7Var).aa(aVar, jE02, viewGroup, imageView, "", !((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(jp1Var), (jp1) timeLineObject.ContentObj.f408758s.getCustom(24), timeLineObject.ContentObj.f408758s.getString(25)));
                        if (bVarSa != null) {
                            ((y72.f) bVarSa).b(new di5.a() { // from class: com.tencent.mm.plugin.sns.ui.rw$$e
                                @Override // di5.a
                                public final Object invoke() {
                                    long j16 = jE02;
                                    Context context3 = context2;
                                    long j17 = jE0;
                                    SnsMethodCalculate.markStartTimeMs("lambda$jumpToReplayLive$2", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                                    Intent intent = intentB;
                                    intent.putExtra("CURRENT_FEED_ID", j16);
                                    intent.putExtra("LAUNCH_WITH_ANIM", true);
                                    zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
                                    TimeLineObject timeLineObject2 = timeLineObject;
                                    ((v52.y4) i0Var).aa(intent, context3, j16, j17, timeLineObject2.ContentObj.f408758s.getString(1), timeLineObject2.ContentObj.f408758s.getString(12), timeLineObject2.ContentObj.f408758s.getString(4), "", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                                    SnsMethodCalculate.markEndTimeMs("lambda$jumpToReplayLive$2", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                                    return null;
                                }
                            });
                        } else {
                            ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).aa(intentB, context2, jE02, jE0, timeLineObject.ContentObj.f408758s.getString(1), timeLineObject.ContentObj.f408758s.getString(12), timeLineObject.ContentObj.f408758s.getString(4), "", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("jumpToReplayLive", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                } else if (com.tencent.mm.sdk.platformtools.x8.D0(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(context), timeLineObject.ContentObj.f408758s.getString(1))) {
                    Intent intent = new Intent();
                    intent.putExtra("KEY_PARAMS_SOURCE_TYPE", timeLineObject.ContentObj.f408758s.getInteger(15));
                    ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ta(intent, context, jE02, Long.valueOf(jE0), timeLineObject.ContentObj.f408758s.getString(12), timeLineObject.ContentObj.f408758s.getString(4), "", "", "");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "finderLiveListener click fluentSwitch: " + boolValueOf + " streamUrl: " + str + " liveStatus = " + timeLineObject.ContentObj.f408758s.getInteger(13), null);
                    SnsMethodCalculate.markStartTimeMs("jumpToVisitorLive", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Context context3 = view.getContext();
                    ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                    ex1.a.f("temp_6");
                    KeyEvent.Callback callbackFindViewWithTag = view.findViewWithTag("nearby-live-preview-view-tag");
                    lf0.g gVar = new lf0.g();
                    if (callbackFindViewWithTag instanceof dc5.f) {
                        dc5.f fVar = (dc5.f) callbackFindViewWithTag;
                        int playStatus = fVar.getPlayStatus();
                        String streamId = fVar.getStreamId();
                        try {
                            gVar.s("playstatus", Integer.valueOf(playStatus));
                            if (streamId == null) {
                                streamId = "";
                            }
                            gVar.s("streamid", streamId);
                        } catch (lf0.f e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "enterFinderLiveVisitorUI: set json error", e16);
                        }
                    }
                    try {
                        gVar.s("share_scene", Integer.valueOf(timeLineObject.ContentObj.f408758s.getInteger(44)));
                        gVar.s("share_username", timeLineObject.UserName);
                        strReplace = gVar.toString().replace(",", ";");
                    } catch (lf0.f e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "enterFinderLiveVisitorUI: set share json error", e17);
                        strReplace = "";
                    }
                    pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
                    String string2 = timeLineObject.ContentObj.f408758s.getString(1);
                    int i18 = timeLineObject.ContentObj.f408758s.getInteger(13) == 1 ? 1 : 2;
                    ux1.k[] kVarArr = ux1.k.f376748d;
                    ((dz0.a8) i9Var).Ca(jE02, jE0, string2, -1, -1, 7L, "temp_6", i18, 3, ux1.o.f376765h, ux1.o.f376766i, System.currentTimeMillis(), 1, strReplace, "");
                    ((dz0.m7) ((pp2.d7) bv4.n0.c(pp2.d7.class))).fa(timeLineObject.ContentObj.f408758s, jE02, view, imageView, up2.a.f374660n, new vx(context3, timeLineObject, jE0, jE02, jElapsedRealtime, imageView));
                    SnsMethodCalculate.markEndTimeMs("jumpToVisitorLive", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                    HashMap map2 = new HashMap();
                    map2.put("view_id", "live_room_card_share");
                    map2.put("live_share_type", 2);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", view, map2, 26236);
                }
                SnsMethodCalculate.markEndTimeMs("jumpToFinderLivePage", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("jumpToFinderLivePage", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void B(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("liteAppClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "LiteApp Click", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1293L, 35L, 1L);
        TimeLineObject timeLineObject = i2Var.f158742a;
        bx3 bx3Var = timeLineObject.liteappInfo;
        if (bx3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "appbrandRedirectListener username is null", null);
        } else {
            String str = bx3Var.f395971d;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                r50 r50Var = timeLineObject.ContentObj;
                boolean z16 = true;
                boolean z17 = (r50Var == null || com.tencent.mm.sdk.platformtools.x8.K0(r50Var.f408749g)) ? false : true;
                if (z17 && !((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Mc(str)) {
                    z16 = false;
                }
                if (z16) {
                    I(i2Var);
                    g0Var.B(1293L, 85L, 1L);
                    i40.d0 d0Var = new i40.d0();
                    bx3 bx3Var2 = timeLineObject.liteappInfo;
                    d0Var.f266620a = bx3Var2.f395971d;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(bx3Var2.f395972e)) {
                        d0Var.f266621b = timeLineObject.liteappInfo.f395972e;
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(timeLineObject.liteappInfo.f395973f)) {
                        d0Var.f266622c = timeLineObject.liteappInfo.f395973f;
                    }
                    d0Var.f266623d = Boolean.valueOf(timeLineObject.liteappInfo.f395974g);
                    LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
                    liteAppReferrerInfo.scene = LiteAppOpenScene.TIMELINE;
                    d0Var.f266644y = liteAppReferrerInfo;
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(context, d0Var, new px(tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, true, new nx()), z17, context, i2Var));
                    SnsMethodCalculate.markEndTimeMs("liteAppClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                    return;
                }
                g0Var.B(1293L, 86L, 1L);
            }
        }
        View view = new View(context);
        view.setTag(i2Var);
        D.onClick(view);
        SnsMethodCalculate.markEndTimeMs("liteAppClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void C(Context context, i2 i2Var, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("mallClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        if (timeLineObject.ContentObj.f408750h.size() > 0) {
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
            if (K(k4Var)) {
                k4Var.a().v(snsInfoJ1);
            }
            String str = ((q84) timeLineObject.ContentObj.f408750h.get(0)).f408120u;
            Intent intent = new Intent();
            intent.putExtra("key_product_scene", 2);
            intent.putExtra("key_product_info", str);
            oq4.l.j(context, "product", ".ui.MallProductUI", intent, null);
        }
        I(i2Var);
        SnsMethodCalculate.markEndTimeMs("mallClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void D(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("musicTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        if (timeLineObject.ContentObj.f408764y == null) {
            SnsMethodCalculate.markEndTimeMs("musicTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_feed_id", ah0.v.Y(timeLineObject.ContentObj.f408764y.getString(7)));
        intent.putExtra("key_topic_title", timeLineObject.ContentObj.f408764y.getString(0));
        intent.putExtra("key_topic_type", timeLineObject.ContentObj.f408764y.getInteger(1));
        a72 a72Var = new a72();
        rm2 rm2Var = (rm2) timeLineObject.ContentObj.f408764y.getCustom(4);
        if (rm2Var != null) {
            a72Var.set(5, rm2Var.getString(0));
            a72Var.set(0, Float.valueOf(rm2Var.getFloat(1)));
            a72Var.set(1, Float.valueOf(rm2Var.getFloat(2)));
        }
        try {
            intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "location toByteArray exception", null);
        }
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_from_user", timeLineObject.UserName);
        intent.putExtra("key_report_scene", 3);
        intent.putExtra("KEY_TAB_TYPE", 5);
        po0 po0Var = (po0) timeLineObject.ContentObj.f408764y.getCustom(6);
        if (po0Var != null) {
            intent.putExtra("key_activity_id", ah0.v.Y(po0Var.getString(0)));
        }
        intent.putExtra("key_activity_name", timeLineObject.ContentObj.f408764y.getString(0));
        intent.putExtra("key_cover_url", timeLineObject.ContentObj.f408764y.getString(2));
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 138, intent);
        intent.putExtra("key_entrance_type", 0);
        intent.putExtra("key_source_postion", 7);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg()) {
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.plugin.finder.assist.j0.og((com.tencent.mm.plugin.finder.assist.j0) mVarC, context, intent, false, 4, null);
        } else {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
        }
        SnsMethodCalculate.markEndTimeMs("musicTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void E(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("noteLinkClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        r50 r50Var = timeLineObject.ContentObj;
        int i16 = r50Var.f408747e;
        String str = i2Var.f158743b;
        if (i16 == 26) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(r50Var.f408752m)) {
                SnsMethodCalculate.markEndTimeMs("noteLinkClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            }
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            dl.ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 37;
            TimeLineObject timeLineObject2 = i2Var.f158742a;
            r50 r50Var2 = timeLineObject2.ContentObj;
            baVar.f212392c = r50Var2.f408752m;
            LinkedList linkedList = r50Var2.f408750h;
            String str2 = "";
            if (linkedList != null && linkedList.size() >= 1) {
                String strD = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), ((q84) timeLineObject2.ContentObj.f408750h.get(0)).f408099d);
                String strW = pw3.x0.W((q84) timeLineObject2.ContentObj.f408750h.get(0));
                if (com.tencent.mm.vfs.w6.k(strD + strW)) {
                    str2 = strD + strW;
                }
            }
            Intent intent = new Intent();
            intent.putExtra("serverMsgID", timeLineObject.Id);
            intent.putExtra("geta8key_username", timeLineObject.UserName);
            baVar.f212396g = intent;
            baVar.f212404o = str2;
            baVar.f212391b = str;
            baVar.f212397h = context;
            favoriteOperationEvent.e();
        }
        J(timeLineObject.UserName, str, i2Var.f158744c);
        SnsMethodCalculate.markEndTimeMs("noteLinkClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void F(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("paidCollectionClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        if (timeLineObject.ContentObj.E == null) {
            SnsMethodCalculate.markEndTimeMs("paidCollectionClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.r(context, timeLineObject.ContentObj.E, 4);
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        String strB = fk2.j0.f230371d.b(3);
        FinderEnterSharedCardStruct finderEnterSharedCardStruct = new FinderEnterSharedCardStruct();
        finderEnterSharedCardStruct.f53865d = finderEnterSharedCardStruct.b("SessionId", strB, true);
        finderEnterSharedCardStruct.f53866e = 3;
        finderEnterSharedCardStruct.f53867f = 7L;
        finderEnterSharedCardStruct.f53868g = finderEnterSharedCardStruct.b("SourceUsr", timeLineObject.UserName, true);
        finderEnterSharedCardStruct.f53882u = finderEnterSharedCardStruct.b("collection_id", com.tencent.mm.sdk.platformtools.x8.q0(timeLineObject.ContentObj.E.getLong(0)), true);
        finderEnterSharedCardStruct.f53883v = timeLineObject.CreateTime;
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
        if (snsInfoJ1 != null) {
            finderEnterSharedCardStruct.f53884w = finderEnterSharedCardStruct.b("messageid", String.valueOf(snsInfoJ1.field_snsId), true);
        }
        finderEnterSharedCardStruct.k();
        SnsMethodCalculate.markEndTimeMs("paidCollectionClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void G(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("poiPageClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        if (timeLineObject.ContentObj.f408763x == null) {
            SnsMethodCalculate.markEndTimeMs("poiPageClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        Intent intent = new Intent();
        kw5 kw5Var = new kw5();
        kw5Var.set(5, timeLineObject.ContentObj.f408763x.getString(6));
        kw5Var.set(0, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1(timeLineObject.ContentObj.f408763x.getString(1))));
        kw5Var.set(1, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1(timeLineObject.ContentObj.f408763x.getString(0))));
        kw5Var.set(3, timeLineObject.ContentObj.f408763x.getString(2));
        kw5Var.set(7, timeLineObject.ContentObj.f408763x.getString(5));
        kw5Var.set(4, timeLineObject.ContentObj.f408763x.getString(4));
        kw5Var.set(8, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1(timeLineObject.ContentObj.f408763x.getString(3), 0)));
        kw5Var.set(6, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1(timeLineObject.ContentObj.f408763x.getString(7), 0)));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        g0Var.z(1663L, 1L);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        com.tencent.mm.plugin.finder.service.p3.f118731a.b(context, kw5Var, pp2.l8.f329501e, 7, timeLineObject.Id, new ex(kw5Var, intent, context, timeLineObject));
        SnsMethodCalculate.markEndTimeMs("poiPageClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void H(i2 i2Var, Context context, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("productClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        int size = timeLineObject.ContentObj.f408750h.size();
        String str = i2Var.f158743b;
        if (size > 0) {
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
            if (K(k4Var)) {
                k4Var.a().v(snsInfoJ1);
            }
            String str2 = ((q84) timeLineObject.ContentObj.f408750h.get(0)).f408120u;
            Intent intent = new Intent();
            intent.putExtra("key_Product_xml", str2);
            intent.putExtra("key_ProductUI_getProductInfoScene", 2);
            oq4.l.j(context, "scanner", ".ui.ProductUI", intent, null);
        }
        J(timeLineObject.UserName, str, i2Var.f158744c);
        SnsMethodCalculate.markEndTimeMs("productClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void I(i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        J(timeLineObject.UserName, i2Var.f158743b, i2Var.f158744c);
        SnsMethodCalculate.markEndTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void J(final String str, final String str2, final int i16) {
        SnsMethodCalculate.markStartTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        com.tencent.mm.plugin.sns.model.l4.xd().post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.rw$$b
            @Override // java.lang.Runnable
            public final void run() {
                SnsMethodCalculate.markStartTimeMs("lambda$publicClickEvent$4", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                int i17 = i16;
                if (!SnsInfo.isPhotoType(i17) && i17 != 3 && i17 != 15) {
                    SnsMethodCalculate.markEndTimeMs("lambda$publicClickEvent$4", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                    return;
                }
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str2);
                if (snsInfoJ1 == null) {
                    SnsMethodCalculate.markEndTimeMs("lambda$publicClickEvent$4", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                    return;
                }
                nf0.i.d(str, snsInfoJ1.getSnsId(), i17);
                SnsMethodCalculate.markEndTimeMs("lambda$publicClickEvent$4", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            }
        });
        SnsMethodCalculate.markEndTimeMs("publicClickEvent", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static boolean K(com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("reportCheck", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        boolean z16 = (k4Var == null || k4Var.a() == null) ? false : true;
        SnsMethodCalculate.markEndTimeMs("reportCheck", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        return z16;
    }

    public static void L(Context context, i2 i2Var, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("singlePageClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
        if (K(k4Var)) {
            k4Var.a().v(snsInfoJ1);
        }
        ev6 ev6Var = timeLineObject.weappInfo;
        if (ev6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "appbrandSingePageListener weappInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("singlePageClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 6;
        appBrandLaunchReferrer.f72898h = ev6Var.f398546m;
        j11.w0 w0Var = new j11.w0();
        ev6 ev6Var2 = timeLineObject.weappInfo;
        w0Var.f275950a = ev6Var2.f398540d;
        w0Var.f275960f = ev6Var2.f398541e;
        w0Var.f275954c = ev6Var2.f398543g;
        w0Var.f275956d = ev6Var2.f398542f;
        String str = timeLineObject.ContentObj.f408748f;
        w0Var.f275982z = 1;
        w0Var.f275967k = 1154;
        w0Var.f275968l = timeLineObject.weappInfo.f398544h + ":" + timeLineObject.UserName;
        w0Var.f275978v = timeLineObject.Id;
        w0Var.f275981y = 2;
        w0Var.f275979w = timeLineObject.UserName;
        w0Var.f275975s = appBrandLaunchReferrer;
        if (timeLineObject.weappInfo.f398548o != null) {
            try {
                lf0.e eVar = new lf0.e(timeLineObject.weappInfo.f398548o);
                w0Var.F = new ArrayList();
                for (int i16 = 0; i16 < eVar.length(); i16++) {
                    w0Var.F.add(eVar.getString(i16));
                }
            } catch (lf0.f unused) {
            }
        }
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
        I(i2Var);
        SnsMethodCalculate.markEndTimeMs("singlePageClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void M(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("templateTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        if (timeLineObject.ContentObj.C == null) {
            SnsMethodCalculate.markEndTimeMs("templateTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_feed_id", ah0.v.Y(timeLineObject.ContentObj.C.getString(7)));
        intent.putExtra("key_topic_title", timeLineObject.ContentObj.C.getString(0));
        intent.putExtra("key_topic_type", timeLineObject.ContentObj.C.getInteger(1));
        a72 a72Var = new a72();
        rm2 rm2Var = (rm2) timeLineObject.ContentObj.C.getCustom(4);
        if (rm2Var != null) {
            a72Var.set(5, rm2Var.getString(0));
            a72Var.set(0, Float.valueOf(rm2Var.getFloat(1)));
            a72Var.set(1, Float.valueOf(rm2Var.getFloat(2)));
        }
        try {
            intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "location toByteArray exception", null);
        }
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_from_user", timeLineObject.UserName);
        intent.putExtra("key_report_scene", 3);
        intent.putExtra("KEY_TAB_TYPE", 5);
        z04 z04Var = (z04) timeLineObject.ContentObj.C.getCustom(8);
        if (z04Var != null) {
            intent.putExtra("key_activity_id", ah0.v.Y(z04Var.getString(0)));
        }
        intent.putExtra("key_entrance_type", 0);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Yg(context, intent);
        SnsMethodCalculate.markEndTimeMs("templateTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x07fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void N(android.content.Context r41, com.tencent.mm.plugin.sns.ui.i2 r42, android.view.View r43, com.tencent.mm.plugin.sns.model.k4 r44, int r45) {
        /*
            Method dump skipped, instructions count: 2072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.rw.N(android.content.Context, com.tencent.mm.plugin.sns.ui.i2, android.view.View, com.tencent.mm.plugin.sns.model.k4, int):void");
    }

    public static void O(i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("urlLickClickHeader", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
        if (K(B)) {
            B.a().v(snsInfoJ1);
        }
        SnsMethodCalculate.markEndTimeMs("urlLickClickHeader", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static /* synthetic */ int a() {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        int i16 = A;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        return i16;
    }

    public static /* synthetic */ Context b(rw rwVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        Context context = rwVar.f160489b;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        return context;
    }

    /* JADX WARN: Removed duplicated region for block: B:296:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0956  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.view.View r49, int r50) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.rw.c(android.view.View, int):void");
    }

    public static void d(Context context, i2 i2Var, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("cardClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        if (timeLineObject.ContentObj.f408750h.size() > 0) {
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
            if (K(k4Var)) {
                k4Var.a().v(snsInfoJ1);
            }
            String str = ((q84) timeLineObject.ContentObj.f408750h.get(0)).f408120u;
            Intent intent = new Intent();
            intent.putExtra("key_from_scene", 12);
            if (TextUtils.isEmpty(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "cardRediretListener userData is empty", null);
            } else {
                String[] strArrSplit = str.split("#");
                if (strArrSplit.length >= 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "cardRediretListener userData[0]:" + strArrSplit[0], null);
                    intent.putExtra("key_card_id", strArrSplit[0]);
                    intent.putExtra("key_card_ext", strArrSplit[1]);
                    oq4.l.j(context, "card", ".ui.CardDetailUI", intent, null);
                } else if (strArrSplit.length == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "cardRediretListener userData not include cardExt", null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "cardRediretListener card_id :".concat(str), null);
                    intent.putExtra("key_card_id", strArrSplit[0]);
                    intent.putExtra("key_card_ext", "");
                    oq4.l.j(context, "card", ".ui.CardDetailUI", intent, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "cardRediretListener userData not include card_id and cardExt", null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineClickEvent", "cardRediretListener userData :".concat(str), null);
                }
            }
        }
        I(i2Var);
        SnsMethodCalculate.markEndTimeMs("cardClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void e(View view, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        l94 l94Var;
        um2 um2Var;
        SnsMethodCalculate.markStartTimeMs("clickFinderMedia", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        if (view.getTag() == null || !(view.getTag() instanceof TimeLineObject)) {
            str2 = "clickFinderMedia";
            str3 = "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent";
        } else {
            if (!com.tencent.mm.sdk.platformtools.i9.MomentChannels.k(view.getContext(), null)) {
                SnsMethodCalculate.markEndTimeMs("clickFinderMedia", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            }
            if (K(B) && view.getTag(R.id.lzc) != null) {
                B.a().v((SnsInfo) view.getTag(R.id.lzc));
            }
            final Context context = view.getContext();
            TimeLineObject timeLineObject = (TimeLineObject) view.getTag();
            r50 r50Var = timeLineObject.ContentObj;
            if (r50Var == null || (um2Var = r50Var.f408754o) == null) {
                str4 = "clickFinderMedia";
                str5 = "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent";
                if (r50Var != null && (l94Var = r50Var.f408759t) != null) {
                    long jE0 = pw3.x0.E0(l94Var.getString(0));
                    if (jE0 != 0) {
                        Intent intent = new Intent();
                        intent.putExtra("report_scene", 3);
                        intent.putExtra("from_user", timeLineObject.UserName);
                        intent.putExtra("feed_object_id", jE0);
                        intent.putExtra("feed_object_nonceId", timeLineObject.ContentObj.f408759t.getString(7));
                        intent.putExtra("business_type", 1);
                        intent.putExtra("key_from_user_name", timeLineObject.UserName);
                        intent.putExtra("key_ec_source", timeLineObject.ContentObj.f408754o.getString(24));
                        intent.putExtra("tab_type", 5);
                        intent.putExtra("key_comment_scene", 53);
                        if (str != null) {
                            intent.putExtra("KEY_FINDER_SNS_ID", str);
                            intent.putExtra("KEY_FINDER_SHARE_SUC_TIME", timeLineObject.CreateTime);
                        }
                        intent.putExtra("key_finder_teen_mode_check", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                        intent.putExtra("key_finder_teen_mode_scene", 3);
                        intent.putExtra("key_finder_teen_mode_user_name", timeLineObject.ContentObj.f408759t.getString(2));
                        intent.putExtra("key_finder_teen_mode_user_id", timeLineObject.ContentObj.f408759t.getString(1));
                        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 38, intent);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        b32.a1.f11528a.w(context, intent, false);
                    }
                }
            } else {
                long jE02 = pw3.x0.E0(um2Var.getString(0));
                str4 = "clickFinderMedia";
                str5 = "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent";
                long j16 = timeLineObject.ContentObj.f408754o.getLong(9);
                if (jE02 != 0 || j16 != 0) {
                    final Intent intent2 = new Intent();
                    String strLc = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).lc(timeLineObject.Id, timeLineObject.CreateTime);
                    o15 o15Var = new o15();
                    o15Var.set(0, Long.valueOf(jE02));
                    ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zb(intent2, strLc, o15Var);
                    intent2.putExtra("report_scene", 3);
                    intent2.putExtra("from_user", timeLineObject.UserName);
                    intent2.putExtra("feed_object_id", jE02);
                    intent2.putExtra("feed_object_nonceId", timeLineObject.ContentObj.f408754o.getString(8));
                    intent2.putExtra("business_type", 0);
                    intent2.putExtra("finder_user_name", timeLineObject.ContentObj.f408754o.getString(1));
                    intent2.putExtra("key_from_user_name", timeLineObject.UserName);
                    intent2.putExtra("key_ec_source", timeLineObject.ContentObj.f408754o.getString(24));
                    intent2.putExtra("tab_type", 5);
                    intent2.putExtra("key_comment_scene", 38);
                    intent2.putExtra("feed_local_id", j16);
                    intent2.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(x(timeLineObject.ContentObj.f408754o), null, null));
                    intent2.putExtra("KEY_FINDER_FORWARD_SOURCE", timeLineObject.ContentObj.f408754o.getString(22));
                    if (str != null) {
                        intent2.putExtra("KEY_FINDER_SNS_ID", str);
                        intent2.putExtra("KEY_FINDER_SHARE_SUC_TIME", timeLineObject.CreateTime);
                    }
                    intent2.putExtra("key_finder_teen_mode_check", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
                    intent2.putExtra("key_finder_teen_mode_scene", 3);
                    intent2.putExtra("key_finder_teen_mode_user_name", pw3.x0.A(timeLineObject.ContentObj.f408754o));
                    intent2.putExtra("key_finder_teen_mode_user_id", timeLineObject.ContentObj.f408754o.getString(1));
                    if (jE02 == 0 && j16 != 0) {
                        intent2.putExtra("key_posting_scene", true);
                    }
                    if ((timeLineObject.ContentObj.f408754o.getInteger(25) & 4) > 0) {
                        intent2.putExtra("member_username", timeLineObject.ContentObj.f408754o.getString(1));
                    }
                    intent2.putExtra("key_source_comment_scene", timeLineObject.ContentObj.f408754o.getInteger(29));
                    ((z22.u) ((a32.e) bv4.n0.c(a32.e.class))).Na(intent2, view, 280L);
                    wi2.o oVar = (wi2.o) ((pp2.y9) bv4.n0.c(pp2.y9.class));
                    if (oVar.aa() && oVar.da()) {
                        intent2.putExtra("KEY_OBJECT_ID", ah0.v.Y(timeLineObject.ContentObj.f408754o.getString(0)));
                        intent2.putExtra("KEY_OBJECT_NONCE_ID", timeLineObject.ContentObj.f408754o.getString(8));
                        intent2.putExtra("FROM_SCENE_KEY", 6);
                        intent2.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
                        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 20, intent2);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        b32.a1.f11528a.y(context, intent2);
                    } else {
                        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 38, intent2);
                        SystemClock.elapsedRealtime();
                        ((dz0.w8) ((y00.v0) bv4.n0.c(y00.v0.class))).ga(intent2, jE02, view, (ImageView) view.findViewById(R.id.n8n), up2.a.f374660n, new di5.l() { // from class: com.tencent.mm.plugin.sns.ui.rw$$a
                            @Override // di5.l
                            public final Object invoke(Object obj) {
                                SnsMethodCalculate.markStartTimeMs("lambda$clickFinderMedia$0", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                                b32.a1.f11528a.w(context, intent2, true);
                                SnsMethodCalculate.markEndTimeMs("lambda$clickFinderMedia$0", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                                return null;
                            }
                        });
                    }
                }
            }
            str2 = str4;
            str3 = str5;
        }
        SnsMethodCalculate.markEndTimeMs(str2, str3);
    }

    public static void f(View view, int i16, yx yxVar) {
        SnsMethodCalculate.markStartTimeMs("clickMediaIcon", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        if (!(view.getTag() instanceof i2)) {
            SnsMethodCalculate.markEndTimeMs("clickMediaIcon", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        i2 i2Var = (i2) view.getTag();
        Context context = view.getContext();
        SnsMethodCalculate.markStartTimeMs("playMusic", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        vk.e(i2Var.f158742a, context, i16);
        SnsMethodCalculate.markEndTimeMs("playMusic", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        SnsMethodCalculate.markEndTimeMs("clickMediaIcon", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void g(View view) {
        r50 r50Var;
        a96 a96Var;
        SnsMethodCalculate.markStartTimeMs("clickTingCategoryItem", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        if (view.getTag() != null && (view.getTag() instanceof i2)) {
            Context context = view.getContext();
            TimeLineObject timeLineObject = ((i2) view.getTag()).f158742a;
            SnsMethodCalculate.markStartTimeMs("goTingAlbum", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            if (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null || (a96Var = r50Var.A) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "goTingAlbum fail tingAlbumShareObject null", null);
                SnsMethodCalculate.markEndTimeMs("goTingAlbum", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            } else {
                gf5.jx jxVarU = x74.d.u(a96Var.f394558e);
                if (jxVarU != null) {
                    x74.e eVar = new x74.e();
                    vc0 vc0Var = vc0.TingScene_Moment;
                    eVar.f421297c = dx0.j.CTRL_INDEX;
                    String str = timeLineObject.Id;
                    eVar.f421305k = str;
                    x74.f fVar = eVar.f421313s;
                    Map map = fVar.f421321d;
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    map.put("sns", str);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(timeLineObject.UserName)) {
                        fVar.f421321d.put("sourceuser", timeLineObject.UserName);
                    }
                    ((f74.u7) ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka()).o(context, jxVarU, vc0Var, eVar, null);
                    SnsMethodCalculate.markEndTimeMs("goTingAlbum", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "goTingAlbum categoryItem null", null);
                    SnsMethodCalculate.markEndTimeMs("goTingAlbum", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("clickTingCategoryItem", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void h(View view) {
        SnsMethodCalculate.markStartTimeMs("clickTingMusicItem", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        if (view.getTag() != null && (view.getTag() instanceof i2)) {
            TimeLineObject tlObj = ((i2) view.getTag()).f158742a;
            int i16 = A;
            SnsMethodCalculate.markStartTimeMs("gotoTingPlayerPage", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
            kotlin.jvm.internal.o.g(tlObj, "tlObj");
            kb0 kb0VarD = vk.d(tlObj);
            bv4.m mVarC = bv4.n0.c(vj.o6.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            vj.o6 o6Var = (vj.o6) mVarC;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            vc0 vc0Var = vc0.TingScene_Moment;
            x74.e eVar = new x74.e(null, 0, dx0.j.CTRL_INDEX, false, null, null, 0, 0, false, i16 == 0, tlObj.Id + "", null, null, null, null, null, false, false, null, null, false, null, false, 8387059, null);
            Map map = eVar.f421313s.f421321d;
            String str = eVar.f421305k;
            if (str != null) {
                map.put("sns", str);
            }
            String str2 = tlObj.UserName;
            if (str2 != null) {
                map.put("sourceuser", str2);
            }
            if (tlObj.ContentObj.f408747e != 47) {
                map.put("baseidissharedfrom3rd", 1);
            }
            vj.o6.y7(o6Var, context, true, kb0VarD, eVar, null, null, vc0Var, null, null, null, null, 1968, null);
            ((f74.b6) ((vj.g9) bv4.n0.c(vj.g9.class))).ma(kb0VarD, vc0Var);
            SnsMethodCalculate.markEndTimeMs("gotoTingPlayerPage", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
            oz3.b0 b0Var = oz3.b0.f323496a;
            b0Var.b(tlObj.Id);
            b0Var.c(tlObj.Id, 1);
        }
        SnsMethodCalculate.markEndTimeMs("clickTingMusicItem", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void i(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("collectionClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        if (timeLineObject.ContentObj.E == null) {
            SnsMethodCalculate.markEndTimeMs("collectionClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.l(context, timeLineObject.ContentObj.E, 4);
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        String strB = fk2.j0.f230371d.b(3);
        FinderEnterSharedCardStruct finderEnterSharedCardStruct = new FinderEnterSharedCardStruct();
        finderEnterSharedCardStruct.f53865d = finderEnterSharedCardStruct.b("SessionId", strB, true);
        finderEnterSharedCardStruct.f53866e = 3;
        finderEnterSharedCardStruct.f53867f = 8L;
        finderEnterSharedCardStruct.f53868g = finderEnterSharedCardStruct.b("SourceUsr", timeLineObject.UserName, true);
        finderEnterSharedCardStruct.f53882u = finderEnterSharedCardStruct.b("collection_id", com.tencent.mm.sdk.platformtools.x8.q0(timeLineObject.ContentObj.E.getLong(0)), true);
        finderEnterSharedCardStruct.f53883v = timeLineObject.CreateTime;
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
        if (snsInfoJ1 != null) {
            finderEnterSharedCardStruct.f53884w = finderEnterSharedCardStruct.b("messageid", String.valueOf(snsInfoJ1.field_snsId), true);
        }
        finderEnterSharedCardStruct.k();
        SnsMethodCalculate.markEndTimeMs("collectionClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void j(i2 i2Var, Context context, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("designerClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        if (timeLineObject.ContentObj.f408750h.size() > 0) {
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
            if (K(k4Var)) {
                k4Var.a().v(snsInfoJ1);
            }
            String str = ((q84) timeLineObject.ContentObj.f408750h.get(0)).f408120u;
            vj.v vVar = new vj.v();
            if (str == null) {
                str = "";
            }
            vVar.f383016h = str;
            vVar.f383170a = 13;
            vVar.f383022n = true;
            vVar.f383171b = true;
            vVar.f383030v = true;
            com.tencent.mm.feature.emoji.api.q6 q6Var = (com.tencent.mm.feature.emoji.api.q6) bv4.n0.c(com.tencent.mm.feature.emoji.api.q6.class);
            if (q6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "emoticon page service not found", null);
                SnsMethodCalculate.markEndTimeMs("designerClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            }
            ((com.tencent.mm.feature.emoji.v3) q6Var).aa(context, vVar);
        }
        I(i2Var);
        SnsMethodCalculate.markEndTimeMs("designerClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void k(i2 i2Var, Context context, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("ecsClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        sv5 sv5Var = i2Var.f158742a.ContentObj.G;
        if (sv5Var != null) {
            String str = sv5Var.f410237d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "ecsClick ecsJumpInfoBase64 nil", null);
            } else {
                ((hy.e) ((np.m) bv4.n0.c(np.m.class))).da(new np.a(context), str, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("ecsClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void l(i2 i2Var, Context context, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("emojiListClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        if (timeLineObject.ContentObj.f408750h.size() > 0) {
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
            if (K(k4Var)) {
                k4Var.a().v(snsInfoJ1);
            }
            String str = ((q84) timeLineObject.ContentObj.f408750h.get(0)).f408120u;
            Intent intent = new Intent();
            intent.putExtra("sns_object_data", str);
            oq4.l.j(context, "emoji", ".ui.v2.EmojiStoreV2SingleProductUI", intent, null);
        }
        I(i2Var);
        SnsMethodCalculate.markEndTimeMs("emojiListClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void m(i2 i2Var, Context context, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("emojiShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        if (timeLineObject.ContentObj.f408750h.size() > 0) {
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
            if (K(k4Var)) {
                k4Var.a().v(snsInfoJ1);
            }
            String str = ((q84) timeLineObject.ContentObj.f408750h.get(0)).f408120u;
            vj.c0 c0Var = new vj.c0("");
            if (str == null) {
                str = "";
            }
            c0Var.f382973p = str;
            c0Var.f383223f = 10;
            c0Var.f383170a = 13;
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "emoticon liteapp service not found", null);
                SnsMethodCalculate.markEndTimeMs("emojiShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            }
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(context, c0Var);
        }
        I(i2Var);
        SnsMethodCalculate.markEndTimeMs("emojiShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void n(com.tencent.mm.plugin.sns.ui.i2 r10, android.content.Context r11, com.tencent.mm.plugin.sns.model.k4 r12) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.rw.n(com.tencent.mm.plugin.sns.ui.i2, android.content.Context, com.tencent.mm.plugin.sns.model.k4):void");
    }

    public static void o(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("finderAgreeClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        r50 r50Var = timeLineObject.ContentObj;
        int i16 = r50Var.f408760u;
        if (i16 != 3) {
            if (i16 != 100000000) {
                SnsMethodCalculate.markEndTimeMs("finderAgreeClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            }
            if (r50Var.f408755p != null) {
                Intent intent = new Intent();
                intent.putExtra("key_topic_title", timeLineObject.ContentObj.f408755p.getString(0));
                intent.putExtra("key_topic_type", timeLineObject.ContentObj.f408755p.getInteger(1));
                a72 a72Var = new a72();
                a72Var.set(5, ((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getString(0));
                a72Var.set(0, Float.valueOf(((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getFloat(1)));
                a72Var.set(1, Float.valueOf(((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getFloat(2)));
                try {
                    intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
                } catch (IOException unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "location toByteArray exception", null);
                }
                intent.putExtra("key_from_user", timeLineObject.UserName);
                intent.putExtra("key_report_scene", 3);
                intent.putExtra("KEY_TAB_TYPE", 5);
                UUID.randomUUID().toString();
                intent.putExtra("key_finder_teen_mode_check", true);
                intent.putExtra("key_finder_teen_mode_scene", 3);
                intent.putExtra("key_finder_teen_mode_user_name", "");
                intent.putExtra("key_finder_teen_mode_user_id", "");
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, timeLineObject.ContentObj.f408755p.getInteger(1) == 1 ? 22 : 26, intent);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                kotlin.jvm.internal.o.g(context, "context");
                if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg()) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).jh(context, intent);
                } else {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
                }
                SnsMethodCalculate.markEndTimeMs("finderAgreeClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            }
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_topic_title", timeLineObject.ContentObj.f408761v.getString(0));
        intent2.putExtra("key_topic_type", timeLineObject.ContentObj.f408761v.getInteger(1));
        a72 a72Var2 = new a72();
        a72Var2.set(5, ((rm2) timeLineObject.ContentObj.f408761v.getCustom(4)).getString(0));
        a72Var2.set(0, Float.valueOf(((rm2) timeLineObject.ContentObj.f408761v.getCustom(4)).getFloat(1)));
        a72Var2.set(1, Float.valueOf(((rm2) timeLineObject.ContentObj.f408761v.getCustom(4)).getFloat(2)));
        try {
            intent2.putExtra("key_topic_poi_location", a72Var2.toByteArray());
        } catch (IOException unused2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "location toByteArray exception", null);
        }
        intent2.putExtra("key_finder_teen_mode_check", true);
        intent2.putExtra("key_from_user", timeLineObject.UserName);
        intent2.putExtra("key_report_scene", 3);
        intent2.putExtra("KEY_TAB_TYPE", 5);
        UUID.randomUUID().toString();
        po0 po0Var = (po0) timeLineObject.ContentObj.f408761v.getCustom(6);
        intent2.putExtra("key_activity_id", ah0.v.Y(po0Var.getString(0)));
        intent2.putExtra("key_activity_name", po0Var.getString(1));
        intent2.putExtra("key_nick_name", po0Var.getString(2));
        intent2.putExtra("key_display_mask", po0Var.getLong(4));
        intent2.putExtra("key_cover_url", timeLineObject.ContentObj.f408761v.getString(2));
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 59, intent2);
        intent2.putExtra("key_activity_profile_src_type", "3");
        intent2.putExtra("key_entrance_type", 0);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.k(context, intent2, 4);
        SnsMethodCalculate.markEndTimeMs("finderAgreeClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void p(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("finderColumnCardClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        nm2 nm2Var = timeLineObject.ContentObj.f408757r;
        if (nm2Var == null) {
            SnsMethodCalculate.markEndTimeMs("finderColumnCardClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("TITLE_WORDING", nm2Var.getString(1));
        intent.putExtra("AUTO_REFRESH", true);
        try {
            intent.putExtra("FINDER_SHARE_ALBUM", nm2Var.toByteArray());
        } catch (IOException unused) {
        }
        intent.putExtra("STREAM_CARD_BUFFER", nm2Var.getByteString(5).g());
        intent.putExtra("GET_REL_SCENE", 14);
        intent.putExtra("COMMENT_SCENE", 51);
        intent.putExtra("CARD_ID", pw3.x0.E0(nm2Var.getString(0)));
        intent.putExtra("SHARED_USERNAME", timeLineObject.UserName);
        intent.putExtra("FROM_SHARE_SCENE", 3);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("FinderRouterApi", "[enterRelatedTimelineUI] ".concat(context.getClass().getName()), null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ma(context, intent);
        SnsMethodCalculate.markEndTimeMs("finderColumnCardClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void q(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("finderFollowTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        if (timeLineObject.ContentObj.f408755p == null) {
            SnsMethodCalculate.markEndTimeMs("finderFollowTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_topic_title", timeLineObject.ContentObj.f408755p.getString(0));
        intent.putExtra("KEY_FOLLOW_ID", timeLineObject.ContentObj.f408755p.getString(5));
        intent.putExtra("key_topic_type", timeLineObject.ContentObj.f408755p.getInteger(1));
        a72 a72Var = new a72();
        a72Var.set(5, ((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getString(0));
        a72Var.set(0, Float.valueOf(((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getFloat(1)));
        a72Var.set(1, Float.valueOf(((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getFloat(2)));
        try {
            intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "location toByteArray exception", null);
        }
        intent.putExtra("key_from_user", timeLineObject.UserName);
        intent.putExtra("key_report_scene", 3);
        intent.putExtra("KEY_TAB_TYPE", 5);
        UUID.randomUUID().toString();
        int integer = timeLineObject.ContentObj.f408755p.getInteger(1);
        int i16 = 22;
        if (integer != 1) {
            if (integer == 2) {
                i16 = 26;
            } else if (integer == 4) {
                i16 = 49;
            }
        }
        intent.putExtra("key_finder_teen_mode_scene", 3);
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_finder_teen_mode_user_name", "");
        intent.putExtra("key_finder_teen_mode_user_id", "");
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, i16, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg()) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).jh(context, intent);
        } else {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
        }
        SnsMethodCalculate.markEndTimeMs("finderFollowTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void r(Context context, i2 i2Var, View view) {
        int i16;
        boolean zCa;
        SnsMethodCalculate.markStartTimeMs("finderLiveShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        long jE0 = pw3.x0.E0(timeLineObject.ContentObj.f408758s.getString(0));
        long jE02 = pw3.x0.E0(timeLineObject.ContentObj.f408758s.getString(2));
        if (jE0 == 0 || jE02 == 0) {
            SnsMethodCalculate.markEndTimeMs("finderLiveShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        boolean zJe = ((jp1) timeLineObject.ContentObj.f408758s.getCustom(24)) != null ? ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je((jp1) timeLineObject.ContentObj.f408758s.getCustom(24), "timelineshare") : false;
        if (view != null) {
            i16 = 1;
            zCa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ca(timeLineObject.ContentObj.f408758s.getString(1), view.findViewById(R.id.f4x), view.findViewById(R.id.f7y), jE0);
        } else {
            i16 = 1;
            zCa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ca(timeLineObject.ContentObj.f408758s.getString(1), null, null, jE0);
        }
        if (zCa && !zJe) {
            int i17 = xb5.g.f422276a;
            int integer = timeLineObject.ContentObj.f408758s.getInteger(22);
            ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ba(false, jE02, oa.a.SHARE, (((integer == 2 || integer == 8 || integer == 16) ? i16 : 0) != 0 || timeLineObject.ContentObj.f408758s.getInteger(22) == 6) ? i16 : 2, 3);
            zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            ((v52.y4) i0Var).aa(v52.p3.f378610a.b(null, oa.a.SHARE, 3), context, jE02, jE0, timeLineObject.ContentObj.f408758s.getString(i16), timeLineObject.ContentObj.f408758s.getString(12), timeLineObject.ContentObj.f408758s.getString(4), "", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(context), timeLineObject.ContentObj.f408758s.getString(i16))) {
            Intent intent = new Intent();
            intent.putExtra("KEY_PARAMS_SOURCE_TYPE", timeLineObject.ContentObj.f408758s.getInteger(15));
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ta(intent, context, jE02, Long.valueOf(jE0), timeLineObject.ContentObj.f408758s.getString(12), timeLineObject.ContentObj.f408758s.getString(4), "", "", "");
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("key_enter_live_param_visitor_enter_scene", 2);
            intent2.putExtra("key_enter_live_param_ecsource", timeLineObject.ContentObj.f408758s.getString(16) == null ? "" : timeLineObject.ContentObj.f408758s.getString(16));
            int i18 = xb5.z.f422320a;
            intent2.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_SOURCE", 4);
            zx3 zx3Var = new zx3();
            zx3Var.set(0, Long.valueOf(jE02));
            zx3Var.set(i16, Long.valueOf(jE0));
            zx3Var.set(2, timeLineObject.ContentObj.f408758s.getString(12));
            zx3Var.set(3, timeLineObject.ContentObj.f408758s.getString(i16));
            zx3Var.set(4, "");
            zx3Var.set(5, timeLineObject.ContentObj.f408758s.getString(4));
            zx3Var.set(6, null);
            zg0 zg0Var = new zg0();
            zg0Var.set(0, "");
            zg0Var.set(i16, "");
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, Integer.valueOf(i16));
            ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).sa(context, intent2, zx3Var, true, zg0Var, null);
        }
        SnsMethodCalculate.markEndTimeMs("finderLiveShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void s(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("finderLiveThemeClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        m52 m52Var = timeLineObject.ContentObj.f408765z;
        if (m52Var != null) {
            String string = m52Var.getString(3);
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "finderLiveThemeClick: error, themeId is empty", null);
                SnsMethodCalculate.markEndTimeMs("finderLiveThemeClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
                return;
            } else {
                Intent intent = new Intent();
                intent.putExtra("KEY_SHARE_TYPE", 3);
                ((v00.s) ((bc.n) bv4.n0.c(bc.n.class))).fa(context, intent, string);
            }
        }
        SnsMethodCalculate.markEndTimeMs("finderLiveThemeClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void t(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("finderMegaShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        long jE0 = pw3.x0.E0(timeLineObject.ContentObj.f408759t.getString(0));
        if (jE0 == 0) {
            SnsMethodCalculate.markEndTimeMs("finderMegaShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("report_scene", 3);
        intent.putExtra("from_user", timeLineObject.UserName);
        intent.putExtra("feed_object_id", jE0);
        intent.putExtra("feed_object_nonceId", timeLineObject.ContentObj.f408759t.getString(7));
        intent.putExtra("business_type", 1);
        intent.putExtra("key_from_user_name", timeLineObject.UserName);
        intent.putExtra("key_ec_source", timeLineObject.ContentObj.f408754o.getString(24));
        intent.putExtra("tab_type", 5);
        intent.putExtra("KEY_FINDER_SNS_ID", i2Var.f158743b);
        intent.putExtra("KEY_FINDER_SHARE_SUC_TIME", timeLineObject.CreateTime);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 53, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.w(context, intent, false);
        SnsMethodCalculate.markEndTimeMs("finderMegaShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void u(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("finderShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        long jE0 = pw3.x0.E0(timeLineObject.ContentObj.f408754o.getString(0));
        long j16 = timeLineObject.ContentObj.f408754o.getLong(9);
        if (jE0 != 0 || j16 != 0) {
            Intent intent = new Intent();
            intent.putExtra("report_scene", 3);
            intent.putExtra("from_user", timeLineObject.UserName);
            intent.putExtra("feed_object_id", jE0);
            intent.putExtra("feed_object_nonceId", timeLineObject.ContentObj.f408754o.getString(8));
            intent.putExtra("business_type", 0);
            intent.putExtra("finder_user_name", timeLineObject.ContentObj.f408754o.getString(1));
            intent.putExtra("key_from_user_name", timeLineObject.UserName);
            intent.putExtra("key_ec_source", timeLineObject.ContentObj.f408754o.getString(24));
            intent.putExtra("tab_type", 5);
            intent.putExtra("feed_local_id", j16);
            intent.putExtra("KEY_FINDER_SNS_ID", i2Var.f158743b);
            intent.putExtra("KEY_FINDER_SHARE_SUC_TIME", timeLineObject.CreateTime);
            intent.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(x(timeLineObject.ContentObj.f408754o), null, null));
            intent.putExtra("KEY_FINDER_FORWARD_SOURCE", timeLineObject.ContentObj.f408754o.getString(22));
            intent.putExtra("key_finder_teen_mode_check", ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
            intent.putExtra("key_finder_teen_mode_scene", 3);
            intent.putExtra("key_finder_teen_mode_user_name", pw3.x0.A(timeLineObject.ContentObj.f408754o));
            intent.putExtra("key_finder_teen_mode_user_id", timeLineObject.ContentObj.f408754o.getString(1));
            if ((timeLineObject.ContentObj.f408754o.getInteger(25) & 4) > 0) {
                intent.putExtra("member_username", timeLineObject.ContentObj.f408754o.getString(1));
            }
            intent.putExtra("key_source_comment_scene", timeLineObject.ContentObj.f408754o.getInteger(29));
            if (jE0 == 0 && j16 != 0) {
                intent.putExtra("key_posting_scene", true);
            }
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 25, intent);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.w(context, intent, true);
        }
        SnsMethodCalculate.markEndTimeMs("finderShareClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    public static void v(Context context, i2 i2Var) {
        SnsMethodCalculate.markStartTimeMs("finderTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        O(i2Var);
        if (timeLineObject.ContentObj.f408755p == null) {
            SnsMethodCalculate.markEndTimeMs("finderTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_topic_title", timeLineObject.ContentObj.f408755p.getString(0));
        intent.putExtra("key_topic_type", timeLineObject.ContentObj.f408755p.getInteger(1));
        a72 a72Var = new a72();
        a72Var.set(5, ((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getString(0));
        a72Var.set(0, Float.valueOf(((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getFloat(1)));
        a72Var.set(1, Float.valueOf(((rm2) timeLineObject.ContentObj.f408755p.getCustom(4)).getFloat(2)));
        try {
            intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "location toByteArray exception", null);
        }
        intent.putExtra("key_from_user", timeLineObject.UserName);
        intent.putExtra("key_report_scene", 3);
        intent.putExtra("KEY_TAB_TYPE", 5);
        UUID.randomUUID().toString();
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_finder_teen_mode_scene", 3);
        intent.putExtra("key_finder_teen_mode_user_name", "");
        intent.putExtra("key_finder_teen_mode_user_id", "");
        intent.putExtra("key_entrance_type", 0);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, timeLineObject.ContentObj.f408755p.getInteger(1) == 1 ? 22 : 26, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg()) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).jh(context, intent);
        } else {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
        }
        SnsMethodCalculate.markEndTimeMs("finderTopicClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void w(android.content.Context r20, com.tencent.mm.plugin.sns.ui.i2 r21) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.rw.w(android.content.Context, com.tencent.mm.plugin.sns.ui.i2):void");
    }

    public static rn0.q x(um2 um2Var) {
        SnsMethodCalculate.markStartTimeMs("getAppMsgContent", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        rn0.q qVar = new rn0.q();
        pp2.i iVar = new pp2.i();
        kotlin.jvm.internal.o.g(um2Var, "<set-?>");
        iVar.f329481b = um2Var;
        qVar.f(iVar);
        qVar.f347435i = 51;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        SnsMethodCalculate.markEndTimeMs("getAppMsgContent", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        return qVar;
    }

    public static String y(Context context, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getReditectUrl", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(str, "timeline");
        SnsMethodCalculate.markEndTimeMs("getReditectUrl", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        return strAa;
    }

    public static void z(i2 i2Var, Context context, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("hardTvClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        TimeLineObject timeLineObject = i2Var.f158742a;
        if (timeLineObject.ContentObj.f408750h.size() > 0) {
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(i2Var.f158743b);
            if (K(k4Var)) {
                k4Var.a().v(snsInfoJ1);
            }
            String str = ((q84) timeLineObject.ContentObj.f408750h.get(0)).f408120u;
            Intent intent = new Intent();
            intent.putExtra("key_TV_xml", str);
            intent.putExtra("key_TV_getProductInfoScene", 2);
            oq4.l.j(context, "shake", ".ui.TVInfoUI", intent, null);
        }
        I(i2Var);
        SnsMethodCalculate.markEndTimeMs("hardTvClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
    }
}
