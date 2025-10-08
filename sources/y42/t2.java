package y42;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandCustomLoadingConfig;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.feed.jumper.FinderWeAppHalfScreenHTListener;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorAffinityUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorWithoutAffinityUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorAffinityUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.highlight.FinderLiveHighlightDrawer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.v40;
import com.tencent.mm.plugin.finder.view.FinderWeAppHalfScreenScListener;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.b3;
import com.tencent.mm.plugin.finder.viewmodel.component.c3;
import com.tencent.mm.plugin.finder.viewmodel.component.f4;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.va;
import com.tencent.mm.plugin.finder.viewmodel.component.xa;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.protocal.protobuf.SchemaInfo;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.na;
import dz0.qa;
import dz0.w6;
import f74.k8;
import gf5.kb0;
import gf5.l20;
import gf5.m20;
import gf5.vc0;
import gf5.x5;
import gl.d4;
import h21.f3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import oe2.z3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.k9;
import pp2.m9;
import t42.j7;
import tw4.u7;
import vj.h9;
import vj.i9;
import wq4.ag2;
import wq4.al2;
import wq4.bb2;
import wq4.dj2;
import wq4.e71;
import wq4.ew0;
import wq4.i72;
import wq4.it3;
import wq4.jt3;
import wq4.kr2;
import wq4.nu0;
import wq4.rh4;
import wq4.ss0;
import wq4.tb2;
import wq4.v76;
import wq4.vt2;
import wq4.w26;
import wq4.xe2;
import wq4.zd2;
import x52.nl;

/* loaded from: classes9.dex */
public final class t2 {

    /* renamed from: b */
    public static ProgressDialog f429718b;

    /* renamed from: a */
    public static final t2 f429717a = new t2();

    /* renamed from: c */
    public static final Integer[] f429719c = {1, 94, 90};

    /* renamed from: d */
    public static final Integer[] f429720d = {36, 1};

    /* renamed from: e */
    public static final Integer[] f429721e = {36};

    /* JADX WARN: Removed duplicated region for block: B:290:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x03b0  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void I(y42.t2 r25, android.content.Context r26, y42.l0 r27, c75.s0 r28, com.tencent.mm.plugin.lite.s r29, android.os.Bundle r30, int r31, java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.I(y42.t2, android.content.Context, y42.l0, c75.s0, com.tencent.mm.plugin.lite.s, android.os.Bundle, int, java.lang.Object):void");
    }

    public static void L(t2 t2Var, Context context, l0 infoEx, int i16, boolean z16, c75.s0 s0Var, float f16, int i17, Object obj) {
        String path;
        String str;
        boolean z17;
        int type;
        t2 t2Var2;
        String str2;
        j11.w0 w0Var;
        FinderJumpInfo finderJumpInfo;
        String str3;
        String str4;
        int i18;
        j11.w0 w0Var2;
        String transit_common_ux_info;
        String open_extra_data;
        int i19;
        jt3 jt3Var;
        int i26;
        jt3 jt3Var2;
        com.tencent.mm.protobuf.g extra_data;
        String app_id;
        Integer num;
        int i27 = (i17 & 4) != 0 ? 0 : i16;
        boolean z18 = (i17 & 8) != 0 ? false : z16;
        c75.s0 s0Var2 = (i17 & 16) != 0 ? null : s0Var;
        float f17 = (i17 & 32) != 0 ? 0.0f : f16;
        t2Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        boolean z19 = z18 || ((num = infoEx.I) != null && num.intValue() == 1);
        FinderJumpInfo finderJumpInfo2 = infoEx.f429607a;
        MiniAppInfo mini_app_info = finderJumpInfo2.getMini_app_info();
        String str5 = (mini_app_info == null || (app_id = mini_app_info.getApp_id()) == null) ? "" : app_id;
        MiniAppInfo mini_app_info2 = finderJumpInfo2.getMini_app_info();
        if (mini_app_info2 == null || (path = mini_app_info2.getPath()) == null) {
            path = "";
        }
        MiniAppInfo mini_app_info3 = finderJumpInfo2.getMini_app_info();
        String fetch_info_id = mini_app_info3 != null ? mini_app_info3.getFetch_info_id() : null;
        MiniAppInfo mini_app_info4 = finderJumpInfo2.getMini_app_info();
        String request_id = mini_app_info4 != null ? mini_app_info4.getRequest_id() : null;
        MiniAppInfo mini_app_info5 = finderJumpInfo2.getMini_app_info();
        String appusername = mini_app_info5 != null ? mini_app_info5.getAppusername() : null;
        MiniAppInfo mini_app_info6 = finderJumpInfo2.getMini_app_info();
        String strI = (mini_app_info6 == null || (extra_data = mini_app_info6.getExtra_data()) == null) ? null : extra_data.i();
        MiniAppInfo mini_app_info7 = finderJumpInfo2.getMini_app_info();
        String scene_note = mini_app_info7 != null ? mini_app_info7.getScene_note() : null;
        MiniAppInfo mini_app_info8 = finderJumpInfo2.getMini_app_info();
        boolean z26 = !(mini_app_info8 != null ? mini_app_info8.getHide_drag_bar() : true);
        MiniAppInfo mini_app_info9 = finderJumpInfo2.getMini_app_info();
        Integer numValueOf = mini_app_info9 != null ? Integer.valueOf(mini_app_info9.getLaunch_animation_type()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 1)) {
            z17 = true;
            str = "";
        } else {
            str = "";
            z17 = false;
        }
        h21.z1 z1Var = (z17 || numValueOf == null || numValueOf.intValue() != 2) ? h21.z1.f258424d : h21.z1.f258425e;
        MiniAppInfo mini_app_info10 = finderJumpInfo2.getMini_app_info();
        if (mini_app_info10 != null) {
            t2Var2 = t2Var;
            type = mini_app_info10.getType();
        } else {
            type = 0;
            t2Var2 = t2Var;
        }
        int iJ = t2Var2.j(i27, finderJumpInfo2);
        String str6 = strI;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[jumpMiniApp] isHalf=" + z19 + " appId=" + str5 + " path=" + path + " appUsername=" + appusername + " fetchInfoId=" + fetch_info_id + " requestId=" + request_id + ", animType = " + z1Var + ", miniAppType=" + type + " appBrandScene:" + iJ, null);
        if (str5.length() == 0) {
            if (appusername == null || appusername.length() == 0) {
                return;
            }
        }
        if (2 == type) {
            R(t2Var, context, infoEx, s0Var2, iJ, z19, false, 32, null);
            return;
        }
        c75.c cVar = s0Var2 != null ? (c75.c) s0Var2.f20435i : null;
        BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        if (a3.q()) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Integer numValueOf2 = Integer.valueOf(((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3().getInteger(5));
            if (finderJumpInfo2.getBusiness_type() == 75 && itemId != 0) {
                ((w6) bv4.n0.c(w6.class)).getClass();
                b32.a1.f11529b = new Pair(Long.valueOf(itemId), numValueOf2);
            }
        }
        j11.w0 w0Var3 = infoEx.f429623m;
        if (w0Var3 == null) {
            w0Var3 = new j11.w0();
        }
        w0Var3.f275952b = str5;
        w0Var3.f275950a = appusername;
        w0Var3.f275960f = path;
        w0Var3.f275967k = iJ;
        t2 t2Var3 = f429717a;
        w0Var3.f275968l = t2Var3.k(infoEx.f429622l, infoEx.f429619i, scene_note);
        it3 it3Var = infoEx.f429611c;
        w0Var3.f275962g = it3Var != null ? it3Var.getBoolean(6) : false;
        w0Var3.f275965i = new t1(str6, infoEx);
        if (t2Var3.x(context.getClass().getName()) && w0Var3.H == f3.UNKNOWN) {
            w0Var3.H = f3.OPAQUE;
        }
        if (z19) {
            it3 it3Var2 = infoEx.f429611c;
            if (it3Var2 != null) {
                i19 = 2;
                jt3Var = (jt3) it3Var2.getCustom(2);
            } else {
                i19 = 2;
                jt3Var = null;
            }
            if (jt3Var != null) {
                jt3Var.set(1, Boolean.TRUE);
            }
            it3 it3Var3 = infoEx.f429611c;
            jt3 jt3Var3 = it3Var3 != null ? (jt3) it3Var3.getCustom(i19) : null;
            if (jt3Var3 != null) {
                jt3Var3.set(i19, Boolean.valueOf(infoEx.P));
            }
            it3 it3Var4 = infoEx.f429611c;
            if ((it3Var4 != null ? (jt3) it3Var4.getCustom(i19) : null) != null) {
                it3 it3Var5 = infoEx.f429611c;
                if (it3Var5 == null || (jt3Var2 = (jt3) it3Var5.getCustom(i19)) == null) {
                    str2 = str;
                    w0Var = w0Var3;
                    finderJumpInfo = finderJumpInfo2;
                    i26 = type;
                    str3 = str5;
                    str4 = "Finder.JumperUtils";
                } else {
                    str3 = str5;
                    str2 = str;
                    str4 = "Finder.JumperUtils";
                    j11.w0 w0Var4 = w0Var3;
                    finderJumpInfo = finderJumpInfo2;
                    i26 = type;
                    w0Var = w0Var4;
                    t(t2Var3, context, w0Var4, context.getClass().getName(), infoEx, s0Var2, jt3Var2.getBoolean(i19), finderJumpInfo2.getBusiness_type(), z26, z1Var, f17, false, jt3Var2.getBoolean(0), jt3Var2.getBoolean(1), jt3Var2.getInteger(3), false, 17408, null);
                }
            } else {
                str2 = str;
                w0Var = w0Var3;
                finderJumpInfo = finderJumpInfo2;
                i26 = type;
                h21.z1 z1Var2 = z1Var;
                str3 = str5;
                str4 = "Finder.JumperUtils";
                String name = context.getClass().getName();
                MiniAppInfo mini_app_info11 = finderJumpInfo.getMini_app_info();
                t(t2Var3, context, w0Var, name, infoEx, s0Var2, mini_app_info11 != null ? mini_app_info11.getHide_default_bar() : false, finderJumpInfo.getBusiness_type(), z26, z1Var2, f17, false, false, false, 0, false, 31744, null);
            }
            i18 = i26;
        } else {
            str2 = str;
            w0Var = w0Var3;
            finderJumpInfo = finderJumpInfo2;
            str3 = str5;
            str4 = "Finder.JumperUtils";
            i18 = type;
        }
        if (i18 == 1) {
            AppBrandCustomLoadingConfig appBrandCustomLoadingConfig = new AppBrandCustomLoadingConfig();
            MiniAppInfo mini_app_info12 = finderJumpInfo.getMini_app_info();
            if (mini_app_info12 == null || (open_extra_data = mini_app_info12.getOpen_extra_data()) == null) {
                open_extra_data = str2;
            }
            appBrandCustomLoadingConfig.f72775d = open_extra_data;
            w0Var2 = w0Var;
            w0Var2.X = appBrandCustomLoadingConfig;
        } else {
            w0Var2 = w0Var;
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        MiniAppInfo mini_app_info13 = finderJumpInfo.getMini_app_info();
        if (mini_app_info13 == null || (transit_common_ux_info = mini_app_info13.getTransit_common_ux_info()) == null) {
            transit_common_ux_info = str2;
        }
        persistableBundle.putString("commonUxInfo", transit_common_ux_info);
        w0Var2.f275966j = persistableBundle;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            int intExtra = mMActivity.getIntent().getIntExtra("report_scene", 0);
            String stringExtra = mMActivity.getIntent().getStringExtra("from_user");
            String stringExtra2 = mMActivity.getIntent().getStringExtra("key_from_user_name");
            com.tencent.mm.sdk.platformtools.m2.j(str4, "scene :" + intExtra + " fromUser:" + stringExtra + " fromUserName\uff1a" + stringExtra2, null);
            if (intExtra == 1 || intExtra == 2) {
                com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(str3, new WCPaySessionInfoRecorder$JsApiPayInfo(stringExtra, stringExtra2, 0, "", ""));
            } else if (intExtra == 3) {
                com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(str3, new WCPaySessionInfoRecorder$JsApiPayInfo(stringExtra, str2));
            }
        }
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:248:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x03fb  */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void R(y42.t2 r35, android.content.Context r36, y42.l0 r37, c75.s0 r38, int r39, boolean r40, boolean r41, int r42, java.lang.Object r43) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1031
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.R(y42.t2, android.content.Context, y42.l0, c75.s0, int, boolean, boolean, int, java.lang.Object):void");
    }

    public static final void c(t2 t2Var) {
        t2Var.getClass();
        ProgressDialog progressDialog = f429718b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        f429718b = null;
    }

    public static /* synthetic */ void g(t2 t2Var, Context context, l0 l0Var, int i16, c75.s0 s0Var, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            s0Var = null;
        }
        t2Var.f(context, l0Var, i16, s0Var);
    }

    public static void t(t2 t2Var, Context context, j11.w0 weAppOpenBundle, String activityClassName, l0 jumpInfoEx, c75.s0 s0Var, boolean z16, int i16, boolean z17, h21.z1 z1Var, float f16, boolean z18, boolean z19, boolean z26, int i17, boolean z27, int i18, Object obj) {
        h21.e2 e2Var;
        h21.c2 c2Var;
        boolean z28;
        boolean z29;
        boolean z36;
        h21.z1 z1Var2;
        w65.d dVarG3;
        String str;
        float fN;
        int i19;
        String tooltip_wording;
        MiniAppInfo mini_app_info;
        MiniAppInfo mini_app_info2;
        int i26 = (i18 & 64) != 0 ? 0 : i16;
        boolean z37 = (i18 & 128) != 0 ? false : z17;
        h21.z1 animType = (i18 & 256) != 0 ? h21.z1.f258424d : z1Var;
        float fA = (i18 & 512) != 0 ? 0.0f : f16;
        boolean z38 = (i18 & 1024) != 0 ? false : z18;
        boolean z39 = (i18 & 2048) != 0 ? true : z19;
        boolean z46 = (i18 & 4096) != 0 ? true : z26;
        int i27 = (i18 & 8192) != 0 ? 0 : i17;
        boolean z47 = (i18 & 16384) != 0 ? false : z27;
        t2Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(weAppOpenBundle, "weAppOpenBundle");
        kotlin.jvm.internal.o.g(activityClassName, "activityClassName");
        kotlin.jvm.internal.o.g(jumpInfoEx, "jumpInfoEx");
        kotlin.jvm.internal.o.g(animType, "animType");
        boolean z48 = !z16;
        boolean z49 = fA == 0.0f;
        eo2.a aVar = eo2.a.f222480a;
        if (z49) {
            fA = aVar.a(context);
        }
        boolean z56 = z46;
        boolean z57 = 2 == i26;
        h21.a2 a2Var = z48 ? h21.a2.f258100d : h21.a2.f258102f;
        h21.e2 e2Var2 = h21.e2.f258155d;
        h21.c2 c2Var2 = h21.c2.f258132e;
        MiniAppInfo mini_app_info3 = jumpInfoEx.f429607a.getMini_app_info();
        int type = mini_app_info3 != null ? mini_app_info3.getType() : 0;
        boolean z58 = z57 && 2 == type;
        boolean z59 = z37;
        boolean z66 = ph5.z.E(f429719c, Integer.valueOf(i26)) || z58;
        if (z66) {
            e2Var = e2Var2;
            c2Var = c2Var2;
            z28 = false;
            z29 = false;
        } else {
            e2Var = h21.e2.f258156e;
            c2Var = h21.c2.f258131d;
            z28 = true;
            z29 = true;
        }
        HalfScreenConfig.CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig = new HalfScreenConfig.CloseWhenClickEmptyAreaConfig(activityClassName, h21.z1.f258424d);
        HalfScreenConfig.BackgroundShapeConfig backgroundShapeConfig = new HalfScreenConfig.BackgroundShapeConfig(a3.f181960a.getResources().getDimension(R.dimen.c9), true, true, false, false, 24, null);
        if (s0Var != null) {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            z1Var2 = animType;
            d05.z zVar = d05.z.f207384a;
            z36 = z66;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            f4 f4Var = (f4) zVar.a((AppCompatActivity) context2).a(f4.class);
            Context context3 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Fragment fragment = ((j7) zVar.a((AppCompatActivity) context3).a(j7.class)).getFragment();
            BaseFinderFeed baseFinderFeed = jumpInfoEx.f429616f;
            if (baseFinderFeed == null) {
                baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
            }
            dVarG3 = f4Var.G3(fragment, baseFinderFeed, s0Var);
        } else {
            z36 = z66;
            z1Var2 = animType;
            dVarG3 = null;
        }
        FinderWeAppHalfScreenScListener finderWeAppHalfScreenScListener = new FinderWeAppHalfScreenScListener(true, dVarG3);
        int i28 = jumpInfoEx.f429628r;
        int i29 = (i28 == 1 || i28 == 2 || i28 == 5 || i28 == 15) ? 1 : ((i28 == 7 || i28 == 6) && jumpInfoEx.f429629s == 2) ? 2 : 3;
        BaseFinderFeed baseFinderFeed2 = jumpInfoEx.f429616f;
        Long lValueOf = baseFinderFeed2 != null ? Long.valueOf(baseFinderFeed2.getItemId()) : null;
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(context);
        String str2 = jzVarF != null ? jzVarF.f126832o : null;
        jz jzVarF2 = fzVar.f(context);
        String str3 = jzVarF2 != null ? jzVarF2.f126836q : null;
        jz jzVarF3 = fzVar.f(context);
        FinderWeAppHalfScreenHTListener finderWeAppHalfScreenHTListener = new FinderWeAppHalfScreenHTListener(lValueOf, str2, str3, jzVarF3 != null ? Integer.valueOf(jzVarF3.f126830m) : null, i29);
        boolean z67 = (!z57 || z58) && !jumpInfoEx.O;
        boolean z68 = jumpInfoEx.Q;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[initMiniAppHalfConfig] businessType:" + i26 + " showNavigationBar:" + z48 + " isAd:" + z57 + " miniAppType:" + type + " autoFullScreenWhenTap:" + z67, null);
        if (i27 != 0) {
            i19 = i27;
            str = null;
        } else {
            Point pointB = nk.b(a3.f181960a);
            int i36 = pointB.x;
            int i37 = pointB.y;
            System.nanoTime();
            boolean z69 = oj.y() || oj.Q() || oj.A();
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!z69) {
                if (i37 >= i36) {
                    i36 = i37;
                }
                i37 = i36;
            }
            str = null;
            if (fA == 0.0f) {
                fA = aVar.a(null);
            }
            if (t2Var.x(activityClassName)) {
                ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
                float f17 = nk.b(a3.f181960a).y;
                if (a3.f181964e.getConfiguration().orientation == 2) {
                    f17 = nk.b(a3.f181960a).x;
                }
                fA = f17;
                fN = nl.f420402a.n() / 100.0f;
            } else {
                fN = i37;
            }
            int dimensionPixelSize = (int) (fN * fA);
            if (!z36) {
                dimensionPixelSize += context.getResources().getDimensionPixelSize(R.dimen.aw);
            }
            i19 = dimensionPixelSize;
        }
        Point pointB2 = nk.b(a3.f181960a);
        int i38 = pointB2.x;
        int i39 = pointB2.y;
        System.nanoTime();
        boolean z76 = oj.y() || oj.Q() || oj.A();
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z76) {
            if (i39 >= i38) {
                i38 = i39;
            }
            i39 = i38;
        }
        int iH = ph5.z.E(f429721e, Integer.valueOf(i26)) ? (i39 - nk.h(a3.f181960a)) - ((int) a3.f181960a.getResources().getDimension(R.dimen.dj)) : -1;
        boolean z77 = !z48;
        h21.f2 f2Var = ph5.z.E(f429720d, Integer.valueOf(i26)) ? h21.f2.f258170e : h21.f2.f258169d;
        int dimension = (int) a3.f181960a.getResources().getDimension(R.dimen.d1);
        boolean z78 = t2Var.x(activityClassName) ? z59 : z56;
        FinderJumpInfo finderJumpInfo = jumpInfoEx.f429607a;
        if (finderJumpInfo == null || (mini_app_info2 = finderJumpInfo.getMini_app_info()) == null || (tooltip_wording = mini_app_info2.getTooltip_wording()) == null) {
            tooltip_wording = "";
        }
        boolean z79 = z57;
        String str6 = str;
        weAppOpenBundle.G = new HalfScreenConfig(true, i19, z1Var2, true, backgroundShapeConfig, true, closeWhenClickEmptyAreaConfig, a2Var, z39, z48, finderWeAppHalfScreenScListener, f2Var, z77, z68, null, true, 0, null, 0, 0, 0, z67, false, false, e2Var, false, null, dimension, z78, null, z38, iH, z79, z28, z79, z29, c2Var, tooltip_wording, finderWeAppHalfScreenHTListener, true, null, null, z47, 652165120, 768, null);
        FinderJumpInfo finderJumpInfo2 = jumpInfoEx.f429607a;
        String tooltip_wording2 = (finderJumpInfo2 == null || (mini_app_info = finderJumpInfo2.getMini_app_info()) == null) ? str6 : mini_app_info.getTooltip_wording();
        if (tooltip_wording2 == null || tooltip_wording2.length() == 0) {
            FinderJumpInfo finderJumpInfo3 = jumpInfoEx.f429607a;
            String open_popup_title = finderJumpInfo3 != null ? finderJumpInfo3.getOpen_popup_title() : str6;
            if (!(open_popup_title == null || open_popup_title.length() == 0)) {
                finderWeAppHalfScreenHTListener.f101290m = "statement_of_responsibility_pop_up";
                WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = new WeAppOpenDeclarePromptBundle(0, null, null, null, null, false, 63, null);
                weAppOpenDeclarePromptBundle.f70640d = 3;
                FinderJumpInfo finderJumpInfo4 = jumpInfoEx.f429607a;
                weAppOpenDeclarePromptBundle.f70642f = finderJumpInfo4 != null ? finderJumpInfo4.getOpen_popup_title() : str6;
                FinderJumpInfo finderJumpInfo5 = jumpInfoEx.f429607a;
                weAppOpenDeclarePromptBundle.f70643g = finderJumpInfo5 != null ? finderJumpInfo5.getOpen_popup_wording() : str6;
                weAppOpenDeclarePromptBundle.f70644h = context.getString(R.string.vi);
                weAppOpenDeclarePromptBundle.f70645i = false;
                weAppOpenBundle.B = weAppOpenDeclarePromptBundle;
            }
        } else {
            finderWeAppHalfScreenHTListener.f101290m = "statement_of_responsibility_banner";
        }
        weAppOpenBundle.K = new l1();
        cp.a.f204708b = true;
    }

    public static /* synthetic */ void z(t2 t2Var, Context context, l0 l0Var, c75.s0 s0Var, ss0 ss0Var, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            ss0Var = null;
        }
        t2Var.y(context, l0Var, s0Var, ss0Var);
    }

    public final void A(Context context, l0 infoEx, JSONObject necessaryParams, int i16) throws JSONException, Resources.NotFoundException {
        String string;
        String string2;
        JSONArray jSONArray;
        FinderItem feedObject;
        FinderItem feedObject2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        try {
            string = necessaryParams.has("song_id") ? necessaryParams.getString("song_id") : null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            string = null;
        }
        try {
            string2 = necessaryParams.has("song_name") ? necessaryParams.getString("song_name") : null;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
            string2 = null;
        }
        try {
            jSONArray = necessaryParams.has("singers") ? necessaryParams.getJSONArray("singers") : null;
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e18);
            jSONArray = null;
        }
        try {
            if (necessaryParams.has("audio_id")) {
                necessaryParams.getString("audio_id");
            }
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e19);
        }
        try {
            if (necessaryParams.has("miaojian_music_id")) {
                necessaryParams.getString("miaojian_music_id");
            }
        } catch (Exception e26) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e26);
        }
        try {
            if (necessaryParams.has("template_id")) {
                necessaryParams.getString("template_id");
            }
        } catch (Exception e27) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e27);
        }
        try {
            if (necessaryParams.has("template_type")) {
                necessaryParams.getInt("template_type");
            }
        } catch (Exception e28) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e28);
        }
        try {
            if (necessaryParams.has("post_to_comment")) {
                necessaryParams.getInt("post_to_comment");
            }
        } catch (Exception e29) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e29);
        }
        try {
            if (necessaryParams.has("button_action")) {
                necessaryParams.getInt("button_action");
            }
        } catch (Exception e36) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e36);
        }
        np2.c.e(context);
        try {
        } catch (Exception e37) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e37);
        }
        JSONArray jSONArray2 = necessaryParams.has("topics") ? necessaryParams.getJSONArray("topics") : null;
        if (jSONArray2 != null && jSONArray2.length() > 0) {
            jSONArray2.getString(0);
        }
        bb2 bb2Var = new bb2();
        bb2Var.set(12, string);
        if (string2 == null || string2.length() == 0) {
            Resources resources = context.getResources();
            Object[] objArr = new Object[1];
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            objArr[0] = (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null) ? null : feedObject2.getNickName();
            string2 = resources.getString(R.string.cxs, objArr);
        }
        bb2Var.set(2, string2);
        String strL = f429717a.l(context, jSONArray);
        if (strL.length() == 0) {
            BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
            strL = (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null) ? null : feedObject.getNickName();
        }
        bb2Var.set(3, strL);
        if (string == null || string.length() == 0) {
            BaseFinderFeed baseFinderFeed3 = infoEx.f429616f;
            bb2Var.set(1, baseFinderFeed3 != null ? baseFinderFeed3.n() : null);
        }
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return;
        }
        BaseFinderFeed baseFinderFeed4 = infoEx.f429616f;
        q52.h hVar = new q52.h(appCompatActivity, baseFinderFeed4 != null ? baseFinderFeed4.getFeedObject() : null, new m1(context, infoEx, necessaryParams, bb2Var));
        hVar.d(new bb2());
        if (hVar.e(context)) {
            return;
        }
        h(context, infoEx, hVar.b(), necessaryParams, bb2Var);
    }

    public final void B(Context context, Intent intent, BaseFinderFeed baseFinderFeed, String str, boolean z16) {
        nu0 nu0Var;
        FinderItem feedObject;
        FinderObject feedObject2;
        ag2 ag2Var = new ag2();
        nu0 nu0Var2 = new nu0();
        nu0Var2.fromJson(str);
        String string = nu0Var2.getString(14);
        if (!(string == null || string.length() == 0)) {
            nu0Var2.set(0, Long.valueOf(ah0.v.Y(nu0Var2.getString(14))));
        }
        ag2Var.set(0, nu0Var2);
        nu0 nu0Var3 = (nu0) ag2Var.getCustom(0);
        FinderContact contact = null;
        if ((nu0Var3 != null ? (FinderContact) nu0Var3.getCustom(11) : null) == null && (nu0Var = (nu0) ag2Var.getCustom(0)) != null) {
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null) {
                contact = feedObject2.getContact();
            }
            nu0Var.set(11, contact);
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Wd(context, intent, baseFinderFeed, ag2Var, true);
    }

    public final void C(Context context, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "jumpDefaultUrl: url = " + str, null);
        if (str == null || str.length() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:401:0x02c3 A[Catch: all -> 0x062c, TryCatch #14 {all -> 0x062c, blocks: (B:399:0x01ec, B:401:0x02c3, B:403:0x02c9, B:408:0x02e0, B:412:0x02f6, B:415:0x0304, B:420:0x0327, B:424:0x0384, B:427:0x039c, B:429:0x03aa, B:430:0x0400, B:410:0x02e8), top: B:581:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x02f6 A[Catch: all -> 0x062c, TryCatch #14 {all -> 0x062c, blocks: (B:399:0x01ec, B:401:0x02c3, B:403:0x02c9, B:408:0x02e0, B:412:0x02f6, B:415:0x0304, B:420:0x0327, B:424:0x0384, B:427:0x039c, B:429:0x03aa, B:430:0x0400, B:410:0x02e8), top: B:581:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x039c A[Catch: all -> 0x062c, TryCatch #14 {all -> 0x062c, blocks: (B:399:0x01ec, B:401:0x02c3, B:403:0x02c9, B:408:0x02e0, B:412:0x02f6, B:415:0x0304, B:420:0x0327, B:424:0x0384, B:427:0x039c, B:429:0x03aa, B:430:0x0400, B:410:0x02e8), top: B:581:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x06bc A[Catch: all -> 0x06e9, TRY_LEAVE, TryCatch #12 {all -> 0x06e9, blocks: (B:514:0x0681, B:515:0x068a, B:520:0x0695, B:529:0x06b2, B:534:0x06bc, B:525:0x06a2), top: B:577:0x0681, inners: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x06de A[Catch: all -> 0x06e7, TRY_LEAVE, TryCatch #9 {all -> 0x06e7, blocks: (B:536:0x06da, B:537:0x06de), top: B:571:0x06ba }] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0681 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:589:0x031d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(android.content.Context r52, c75.s0 r53, java.lang.String r54, y42.l0 r55, int r56) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.D(android.content.Context, c75.s0, java.lang.String, y42.l0, int):void");
    }

    public final void E(Context context, Intent intent, BaseFinderFeed baseFinderFeed, String str, boolean z16) {
        ew0 ew0Var;
        FinderItem feedObject;
        FinderObject feedObject2;
        ag2 ag2Var = new ag2();
        ew0 ew0Var2 = new ew0();
        ew0Var2.fromJson(str);
        String string = ew0Var2.getString(14);
        if (!(string == null || string.length() == 0)) {
            ew0Var2.set(0, Long.valueOf(ah0.v.Y(ew0Var2.getString(14))));
        }
        ag2Var.set(1, ew0Var2);
        ew0 ew0Var3 = (ew0) ag2Var.getCustom(1);
        FinderContact contact = null;
        if ((ew0Var3 != null ? (FinderContact) ew0Var3.getCustom(11) : null) == null && (ew0Var = (ew0) ag2Var.getCustom(1)) != null) {
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null) {
                contact = feedObject2.getContact();
            }
            ew0Var.set(11, contact);
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Wd(context, intent, baseFinderFeed, ag2Var, true);
    }

    public final void F(Context context, l0 l0Var, c75.s0 s0Var) {
        np.a aVar = new np.a(context);
        aVar.f313048d.f313049a = new q1(s0Var, l0Var);
        x5 ecs_jump_info = l0Var.f429607a.getEcs_jump_info();
        if (ecs_jump_info != null) {
            bv4.m mVarC = bv4.n0.c(np.m.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            np.m.Zg((np.m) mVarC, aVar, ecs_jump_info, null, 4, null);
        }
    }

    public final void G(Context context, l0 infoEx, c75.s0 s0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        Html5Info html5_info = infoEx.f429607a.getHtml5_info();
        H(context, infoEx, html5_info != null ? html5_info.getUrl() : null, s0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(android.content.Context r41, y42.l0 r42, java.lang.String r43, c75.s0 r44) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.H(android.content.Context, y42.l0, java.lang.String, c75.s0):void");
    }

    public final void J(Context context, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[jumpMember] necessaryParams:" + str, null);
        Intent intent = new Intent();
        intent.putExtra("key_member_inlet_source", 9);
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Sf(context, intent, str, 0, 0);
    }

    public final void K(Context context, JSONObject jSONObject) throws JSONException {
        Intent intent = new Intent();
        String string = null;
        boolean z16 = true;
        int i16 = 0;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("finderusername")) {
                    string = jSONObject.getString("finderusername");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
        }
        String str = string;
        if (jSONObject != null) {
            try {
                if (!jSONObject.has("inlet_source")) {
                    z16 = false;
                }
                if (z16) {
                    i16 = jSONObject.getInt("inlet_source");
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e17);
            }
        }
        if (str != null) {
            intent.putExtra("key_member_inlet_source", i16);
            ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Sf(context, intent, str, 0, 0);
        }
    }

    public final void M(Context context, Intent intent, String str, boolean z16, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        xe2 xe2Var;
        if (baseFinderFeed == null) {
            return;
        }
        tb2 tb2Var = new tb2();
        tb2Var.fromJson(str);
        r7.l lVarA = r7.a.a(str);
        if (lVarA instanceof r7.i) {
            tb2Var.set(0, Long.valueOf(ah0.v.Y(((r7.i) lVarA).j(d4.COL_ID).toString())));
        }
        long itemId = baseFinderFeed.getItemId();
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        Integer numValueOf = (object_extend == null || (xe2Var = (xe2) object_extend.getCustom(51)) == null) ? null : Integer.valueOf(xe2Var.getInteger(2));
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.b(context).a(com.tencent.mm.plugin.finder.drama.detail.s.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.drama.detail.s sVar = (com.tencent.mm.plugin.finder.drama.detail.s) c1VarA;
        if (z16 && s0Var != null) {
            ((f4) uVar.b(context).a(f4.class)).J3(((j7) uVar.b(context).a(j7.class)).getFragment(), baseFinderFeed, s0Var, sVar);
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ld(context, tb2Var, itemId, z16, numValueOf, jzVar != null ? jzVar.J3().getInteger(5) : -1);
    }

    public final void N(Context context, String str) {
        try {
            String str2 = String.format("weixin://dl/business/tempsession/?username=%s&appid=%s&sessionFrom=%s&showtype=%s&scene=%s", Arrays.copyOf(new Object[]{new JSONObject(str).optString(d4.COL_USERNAME)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(str2));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/JumperUtils", "jumpOnlineSurvice", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/feed/jumper/JumperUtils", "jumpOnlineSurvice", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.JumperUtils", th6, "jumpOnlineService failed", new Object[0]);
        }
    }

    public final void O(Context context, l0 infoEx) {
        boolean zAa;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        SchemaInfo schema_info = finderJumpInfo.getSchema_info();
        String universal_link = schema_info != null ? schema_info.getUniversal_link() : null;
        SchemaInfo schema_info2 = finderJumpInfo.getSchema_info();
        String android_universal_link = schema_info2 != null ? schema_info2.getAndroid_universal_link() : null;
        SchemaInfo schema_info3 = finderJumpInfo.getSchema_info();
        String android_package = schema_info3 != null ? schema_info3.getAndroid_package() : null;
        SchemaInfo schema_info4 = finderJumpInfo.getSchema_info();
        String android_app_public_key = schema_info4 != null ? schema_info4.getAndroid_app_public_key() : null;
        SchemaInfo schema_info5 = finderJumpInfo.getSchema_info();
        String download_app_Id = schema_info5 != null ? schema_info5.getDownload_app_Id() : null;
        if (x8.K0(android_package)) {
            zAa = false;
        } else {
            qc0.s sVar = (qc0.s) bv4.n0.c(qc0.s.class);
            String str = android_package == null ? "" : android_package;
            if (android_app_public_key == null) {
                android_app_public_key = "";
            }
            zAa = ((d80.j) sVar).aa(context, str, android_app_public_key);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "universalLink " + universal_link + " downloadAppId " + download_app_Id, null);
        if (!zAa) {
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = download_app_Id;
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
            return;
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.e1 e1Var = b32.e1.f11547a;
        if (android_universal_link == null) {
            android_universal_link = "";
        }
        if (android_package == null) {
            android_package = "";
        }
        e1Var.c(context, android_universal_link, android_package, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P(android.content.Context r14, long r15, org.json.JSONObject r17, int r18) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.P(android.content.Context, long, org.json.JSONObject, int):void");
    }

    public final void Q(Activity context, BaseFinderFeed feed, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        dj2 finder_promotion_jumpinfo = feed.getFeedObject().getFeedObject().getFinder_promotion_jumpinfo();
        if (finder_promotion_jumpinfo != null) {
            if (finder_promotion_jumpinfo.getBoolean(2)) {
                u7.makeText(context, finder_promotion_jumpinfo.getString(1), 0).show();
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long id6 = feed.getFeedObject().getId();
                String string = finder_promotion_jumpinfo.getString(1);
                if (string == null) {
                    string = "";
                }
                f3Var.tg(context, true, id6, 2, string, i16, finder_promotion_jumpinfo.getInteger(4), feed.getFeedObject().getFeedObject().getSessionBuffer());
                return;
            }
            if (feed.getFeedObject().isNotShare() || feed.getFeedObject().isPrivate()) {
                u7.makeText(context, context.getResources().getString(R.string.enl), 0).show();
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).tg(context, true, feed.getFeedObject().getId(), (16 & 8) != 0 ? 0 : 2, (16 & 16) != 0 ? "" : null, (16 & 32) != 0 ? 0 : i16, finder_promotion_jumpinfo.getInteger(4), feed.getFeedObject().getFeedObject().getSessionBuffer());
                return;
            }
            t2 t2Var = f429717a;
            com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
            sVar.f135536d = new i1(sVar, context, feed, z16);
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) finder_promotion_jumpinfo.getCustom(0);
            if (finderJumpInfo != null) {
                l0 l0Var = new l0(finderJumpInfo);
                l0Var.R = sVar;
                g(t2Var, context, l0Var, 0, null, 12, null);
            }
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((fk2.f3) mVarC2).tg(context, true, feed.getFeedObject().getId(), (16 & 8) != 0 ? 0 : 1, (16 & 16) != 0 ? "" : null, (16 & 32) != 0 ? 0 : i16, finder_promotion_jumpinfo.getInteger(4), feed.getFeedObject().getFeedObject().getSessionBuffer());
        }
    }

    public final void S(Context context, l0 l0Var, JSONObject jSONObject, boolean z16, c75.s0 s0Var) {
        String necessary_params;
        v76 v76Var;
        FinderItem feedObject;
        FinderObject feedObject2;
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = jSONObject.optString(d4.COL_ID);
        vt2Var.f412820e = jSONObject.optInt("type");
        vt2Var.f412825m = jSONObject.optString("music_id");
        vt2Var.f412821f = jSONObject.optInt("sdk_version");
        t2 t2Var = f429717a;
        NativeInfo native_info = l0Var.f429607a.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        vt2Var.f412828p = ah0.v.Y(t2Var.q(necessary_params));
        if (jSONObject.optJSONObject("music_info") != null) {
            v76Var = new v76();
            v76Var.f412329e = r4.optInt("fragment_start_time");
            v76Var.f412328d = r4.optInt("fragment_duration");
        } else {
            v76Var = null;
        }
        vt2Var.f412836x = v76Var;
        vt2Var.f412827o = jSONObject.optInt("camera_position");
        vt2Var.f412830r = jSONObject.optInt("client_camera_position");
        Intent intent = new Intent();
        if (s0Var != null) {
            intent.putExtra("KEY_FINDER_NEED_POST_TO_COMMENT", true);
            intent.putExtra("KEY_FINDER_TARGET_TEMPLATE_ID", vt2Var.f412819d);
            intent.putExtra("KEY_FINDER_TARGET_TEMPLATE_TYPE", vt2Var.f412820e);
            BaseFinderFeed baseFinderFeed = l0Var.f429616f;
            intent.putExtra("key_ref_feed_id", (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? 0L : feedObject2.getId());
        }
        int i16 = 54 == l0Var.f429607a.getBusiness_type() ? 50 : 20;
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w00.e eVar = (w00.e) mVarC;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        BaseFinderFeed baseFinderFeed2 = l0Var.f429616f;
        w00.e.m2(eVar, activity, vt2Var, baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L, i16, intent, null, 0, false, 224, null);
    }

    public final void T(Context context, int i16, String eventName, long j16, long j17, String templateId) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(templateId, "templateId");
        Intent intent = new Intent();
        intent.putExtra("key_activity_id", j16);
        intent.putExtra("key_video_template_id", templateId);
        intent.putExtra("key_activity_name", eventName);
        intent.putExtra("key_feed_id", j17);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        int integer = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0;
        intent.putExtra("key_ref_feed_id", j17);
        intent.putExtra("key_ref_comment_scene", integer);
        intent.putExtra("key_entrance_source_type", i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[jumpTemplateTopicCollection] eventTopicId:" + ah0.v.t(j16) + " eventName:" + eventName + " feedId:" + j17 + " commentScene:" + integer + " templateId:" + templateId + " sourceType:" + i16, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Yg(context, intent);
    }

    public final void U(Context context, l0 l0Var) {
        com.tencent.mm.protobuf.g necessary_params_bytes;
        NativeInfo native_info = l0Var.f429607a.getNative_info();
        if (native_info == null || (necessary_params_bytes = native_info.getNecessary_params_bytes()) == null) {
            return;
        }
        m20 m20Var = new m20();
        try {
            m20Var.parseFrom(necessary_params_bytes.g());
            h9.e(((k8) ((i9) bv4.n0.c(i9.class))).Ka(), context, x74.l.f421331a.a(m20Var, null), vc0.TingScene_FinderDetailPage, new x74.e(null, 0, 1614, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null), null, 16, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", "jumpTingListDetail fail, error=" + th6, null);
        }
    }

    public final void V(Context context, l0 l0Var) {
        com.tencent.mm.protobuf.g necessary_params_bytes;
        NativeInfo native_info = l0Var.f429607a.getNative_info();
        if (native_info == null || (necessary_params_bytes = native_info.getNecessary_params_bytes()) == null) {
            return;
        }
        try {
            l20 l20Var = new l20();
            l20Var.parseFrom(necessary_params_bytes.g());
            kb0 kb0Var = new kb0();
            kb0Var.j(x74.l.f421331a.s(l20Var, null));
            kb0Var.g(UUID.randomUUID().toString());
            h9.d(((k8) ((i9) bv4.n0.c(i9.class))).Ka(), context, true, kb0Var, new x74.e(null, 0, 1614, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388595, null), null, null, vc0.TingScene_FinderDetailPage, null, 176, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", "jumpTingPlayer fail, error=" + th6, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01e0  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(android.content.Context r17, y42.l0 r18, org.json.JSONObject r19, int r20, boolean r21, c75.s0 r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.W(android.content.Context, y42.l0, org.json.JSONObject, int, boolean, c75.s0):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:330|(5:629|331|(1:333)(1:334)|(1:336)(1:338)|339)|342|(3:639|343|(1:345)(1:346))|(1:348)(1:352)|353|(6:615|354|355|(1:357)(1:358)|(2:637|360)(1:364)|365)|(5:613|369|(1:371)(1:372)|(1:374)(1:376)|377)|(4:617|380|381|(1:383)(1:384))|(2:627|386)(1:393)|(4:(17:395|605|396|(1:398)(1:399)|(1:401)(1:403)|404|408|603|409|410|(1:412)(1:413)|(2:609|415)(1:422)|423|(1:425)(1:426)|(34:645|428|429|643|430|611|431|(1:433)(1:434)|(1:436)(1:440)|(6:442|619|443|(1:445)(1:446)|(1:448)(1:452)|(6:454|621|455|(1:457)(1:458)|(1:460)(1:464)|(7:466|623|467|(1:469)(1:470)|(1:472)(1:476)|(7:478|479|633|480|481|(1:483)(1:484)|485)|496)))|537|(1:539)(1:540)|541|(1:544)|545|(2:547|(1:549))|(1:551)|552|(1:554)|555|(1:557)(1:558)|(1:560)(1:561)|562|(1:564)(1:565)|(1:567)(1:568)|569|(3:571|(1:587)(2:574|(2:576|(2:578|(1:580)(2:581|582))(2:583|584))(2:585|586))|588)(1:589)|590|641|591|592|631|593|647)(1:494)|495|496)(1:502)|631|593|647)|625|503|(1:505)(1:506)|507|607|508|(1:510)(1:511)|(1:513)(1:517)|518|(4:520|(1:522)(1:523)|(1:527)|528)|529|537|(0)(0)|541|(0)|545|(0)|(0)|552|(0)|555|(0)(0)|(0)(0)|562|(0)(0)|(0)(0)|569|(0)(0)|590|641|591|592) */
    /* JADX WARN: Can't wrap try/catch for region: R(52:330|629|331|(1:333)(1:334)|(1:336)(1:338)|339|342|639|343|(1:345)(1:346)|(1:348)(1:352)|353|(6:615|354|355|(1:357)(1:358)|(2:637|360)(1:364)|365)|(5:613|369|(1:371)(1:372)|(1:374)(1:376)|377)|(4:617|380|381|(1:383)(1:384))|(2:627|386)(1:393)|(17:395|605|396|(1:398)(1:399)|(1:401)(1:403)|404|408|603|409|410|(1:412)(1:413)|(2:609|415)(1:422)|423|(1:425)(1:426)|(34:645|428|429|643|430|611|431|(1:433)(1:434)|(1:436)(1:440)|(6:442|619|443|(1:445)(1:446)|(1:448)(1:452)|(6:454|621|455|(1:457)(1:458)|(1:460)(1:464)|(7:466|623|467|(1:469)(1:470)|(1:472)(1:476)|(7:478|479|633|480|481|(1:483)(1:484)|485)|496)))|537|(1:539)(1:540)|541|(1:544)|545|(2:547|(1:549))|(1:551)|552|(1:554)|555|(1:557)(1:558)|(1:560)(1:561)|562|(1:564)(1:565)|(1:567)(1:568)|569|(3:571|(1:587)(2:574|(2:576|(2:578|(1:580)(2:581|582))(2:583|584))(2:585|586))|588)(1:589)|590|641|591|592|631|593|647)(1:494)|495|496)(1:502)|625|503|(1:505)(1:506)|507|607|508|(1:510)(1:511)|(1:513)(1:517)|518|(4:520|(1:522)(1:523)|(1:527)|528)|529|537|(0)(0)|541|(0)|545|(0)|(0)|552|(0)|555|(0)(0)|(0)(0)|562|(0)(0)|(0)(0)|569|(0)(0)|590|641|591|592|631|593|647) */
    /* JADX WARN: Can't wrap try/catch for region: R(64:330|629|331|(1:333)(1:334)|(1:336)(1:338)|339|342|639|343|(1:345)(1:346)|(1:348)(1:352)|353|615|354|355|(1:357)(1:358)|(2:637|360)(1:364)|365|613|369|(1:371)(1:372)|(1:374)(1:376)|377|617|380|381|(1:383)(1:384)|(2:627|386)(1:393)|(17:395|605|396|(1:398)(1:399)|(1:401)(1:403)|404|408|603|409|410|(1:412)(1:413)|(2:609|415)(1:422)|423|(1:425)(1:426)|(34:645|428|429|643|430|611|431|(1:433)(1:434)|(1:436)(1:440)|(6:442|619|443|(1:445)(1:446)|(1:448)(1:452)|(6:454|621|455|(1:457)(1:458)|(1:460)(1:464)|(7:466|623|467|(1:469)(1:470)|(1:472)(1:476)|(7:478|479|633|480|481|(1:483)(1:484)|485)|496)))|537|(1:539)(1:540)|541|(1:544)|545|(2:547|(1:549))|(1:551)|552|(1:554)|555|(1:557)(1:558)|(1:560)(1:561)|562|(1:564)(1:565)|(1:567)(1:568)|569|(3:571|(1:587)(2:574|(2:576|(2:578|(1:580)(2:581|582))(2:583|584))(2:585|586))|588)(1:589)|590|641|591|592|631|593|647)(1:494)|495|496)(1:502)|625|503|(1:505)(1:506)|507|607|508|(1:510)(1:511)|(1:513)(1:517)|518|(4:520|(1:522)(1:523)|(1:527)|528)|529|537|(0)(0)|541|(0)|545|(0)|(0)|552|(0)|555|(0)(0)|(0)(0)|562|(0)(0)|(0)(0)|569|(0)(0)|590|641|591|592|631|593|647) */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x026f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0270, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x02a9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x052c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x052d, code lost:
    
        r3 = "Finder.JumperUtils";
     */
    /* JADX WARN: Removed duplicated region for block: B:371:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x00c4 A[Catch: Exception -> 0x00cc, TRY_LEAVE, TryCatch #6 {Exception -> 0x00cc, blocks: (B:369:0x00b8, B:374:0x00c4), top: B:613:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x00f4 A[PHI: r27
  0x00f4: PHI (r27v8 int) = (r27v1 int), (r27v9 int) binds: [B:392:0x00ed, B:385:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x00f7 A[Catch: JSONException -> 0x02ab, TRY_LEAVE, TryCatch #17 {JSONException -> 0x02ab, blocks: (B:395:0x00f7, B:406:0x0111, B:392:0x00ed, B:396:0x00fc, B:401:0x0108), top: B:635:0x00ed, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x026a A[Catch: Exception -> 0x026f, TRY_LEAVE, TryCatch #3 {Exception -> 0x026f, blocks: (B:508:0x025e, B:513:0x026a), top: B:607:0x025e, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x027e A[Catch: JSONException -> 0x02a9, TryCatch #12 {JSONException -> 0x02a9, blocks: (B:503:0x0254, B:507:0x025b, B:518:0x0278, B:520:0x027e, B:522:0x0282, B:525:0x0295, B:528:0x02a1, B:529:0x02a4, B:516:0x0270, B:508:0x025e, B:513:0x026a), top: B:625:0x0254, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X(android.content.Context r34, y42.l0 r35, org.json.JSONObject r36, java.lang.String r37, int r38, long r39, boolean r41, c75.s0 r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.X(android.content.Context, y42.l0, org.json.JSONObject, java.lang.String, int, long, boolean, c75.s0):void");
    }

    public final void Y(Context context, l0 infoEx, JSONObject necessaryParams, int i16, boolean z16, String bypassData) throws JSONException, Resources.NotFoundException {
        String string;
        int i17;
        Object obj;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        try {
            string = necessaryParams.has(d4.COL_USERNAME) ? necessaryParams.getString(d4.COL_USERNAME) : null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            string = null;
        }
        try {
            i17 = necessaryParams.has("tab_type") ? necessaryParams.getInt("tab_type") : 0;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e17);
            i17 = 0;
        }
        try {
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e18);
        }
        int i18 = necessaryParams.has("is_set_flag") ? necessaryParams.getInt("is_set_flag") : 0;
        boolean z17 = z16 && ((Number) a20.f118939a.P().p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[jumpToUserProfile] userName=" + string + " openHalf:" + z17, null);
        Intent intent = new Intent();
        intent.putExtra("key_to_comment_scene", r(context, string, z17));
        intent.putExtra("finder_username", string);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_entrance_type", i16);
        if (i17 > 0) {
            intent.putExtra("key_enter_profile_tab", i17 != 5 ? i17 != 6 ? i17 != 7 ? 0 : 8 : 7 : 6);
        }
        if (i18 == 1 && j42.k.g(string)) {
            intent.putExtra("KEY_FINDER_SELF_FLAG", true);
        }
        try {
            if (!x8.K0(bypassData)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("commentAdInfo", bypassData);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                intent.putExtra("key_extra_info", wk5.i0.r(string2, ",", ";", false));
            }
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", "jumpProfile build finder buffer failed, error=" + e19, null);
        }
        int i19 = infoEx.f429607a.getBusiness_type() == 25 ? 39 : 0;
        fz fzVar = jz.f126821y1;
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        boolean z18 = z17;
        fz.e(fzVar, context, intent, baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L, null, 0, i19, false, i16, 64, null);
        if (!z18) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
            return;
        }
        BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
        if (baseFinderFeed2 == null) {
            return;
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i26 = jzVar != null ? jzVar.f126830m : 0;
        boolean z19 = (i26 == 1 && baseFinderFeed2.getFeedObject().getBizInfo() == null) || i26 == 8 || i26 == 120;
        String userName = baseFinderFeed2.getFeedObject().getUserName();
        d05.z zVar = d05.z.f207384a;
        boolean z26 = context instanceof AppCompatActivity;
        if (!z26) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        if (zVar.a(appCompatActivity).e(FinderProfileDrawerUIC.class) != null) {
            ((rd5.t0) rd5.t0.f344539d).g(new d1(userName, baseFinderFeed2));
            long jUptimeMillis = SystemClock.uptimeMillis();
            intent.putExtra("finder_read_feed_id", z19 ? 0L : baseFinderFeed2.getFeedObject().getId());
            if (!z26) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderProfileDrawerUIC finderProfileDrawerUIC = (FinderProfileDrawerUIC) zVar.a(appCompatActivity).e(FinderProfileDrawerUIC.class);
            if (finderProfileDrawerUIC != null) {
                finderProfileDrawerUIC.D3(intent, 0);
            }
            obj = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "profile updateData COST: " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", null);
        } else {
            obj = null;
        }
        if (!z26) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderProfileDrawerUIC finderProfileDrawerUIC2 = (FinderProfileDrawerUIC) zVar.a(appCompatActivity).e(FinderProfileDrawerUIC.class);
        if (finderProfileDrawerUIC2 != null) {
            finderProfileDrawerUIC2.f125616o = true;
            bo2.q qVar = finderProfileDrawerUIC2.f125610f;
            if (qVar != null) {
                FinderDraggableLayout.m(qVar, false, 1, obj);
            }
        }
    }

    public final void Z(Context context, JSONObject necessaryParams, l0 infoEx, int i16) throws JSONException {
        String string;
        String string2;
        int i17;
        String str = "";
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        Intent intent = new Intent();
        boolean z16 = true;
        try {
            string = necessaryParams.has("object_id") ? necessaryParams.getString("object_id") : null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            string = null;
        }
        try {
            string2 = necessaryParams.has("object_nonce_id") ? necessaryParams.getString("object_nonce_id") : null;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
            string2 = null;
        }
        try {
            i17 = necessaryParams.has("forbid_slide") ? necessaryParams.getInt("forbid_slide") : 0;
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e18);
            i17 = 0;
        }
        try {
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e19);
        }
        int i18 = necessaryParams.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) ? necessaryParams.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : -1;
        try {
        } catch (Exception e26) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e26);
        }
        String string3 = necessaryParams.has("jump_info_by_pass_info") ? necessaryParams.getString("jump_info_by_pass_info") : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[jumpToFinderVideo] objectId=" + string + " nonceId=" + string2 + " forbidSlide=" + i17 + " requestScene=" + i18, null);
        intent.putExtra("feed_object_id", ah0.v.Y(string));
        intent.putExtra("KEY_OBJECT_NONCE_ID", string2);
        if (i18 >= 0) {
            intent.putExtra("key_reuqest_scene", i18);
        }
        boolean z17 = i17 == 1;
        intent.putExtra("key_disable_load_more", z17);
        intent.putExtra("key_need_related_list", !z17);
        if (!(string3 == null || string3.length() == 0)) {
            intent.putExtra("key_jump_info_by_pass_last_buff", string3);
        }
        jz.f126821y1.c(context, intent);
        if (infoEx.f429617g != 0 && infoEx.f429616f != null) {
            try {
                String stringExtra = intent.getStringExtra("key_extra_info");
                if (stringExtra != null) {
                    str = stringExtra;
                }
                if (str.length() <= 0) {
                    z16 = false;
                }
                JSONObject jSONObject = z16 ? new JSONObject(str) : new JSONObject();
                jSONObject.put("comment_id", ah0.v.t(infoEx.f429617g));
                BaseFinderFeed baseFinderFeed = infoEx.f429616f;
                jSONObject.put("source_feedid", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
                String string4 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string4, "toString(...)");
                intent.putExtra("key_extra_info", wk5.i0.r(string4, ",", ";", false));
            } catch (JSONException e27) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", "jumpToFinderVideo: JSONException " + e27.getMessage(), null);
            }
        }
        int i19 = infoEx.f429627q;
        if (i19 != 0) {
            intent.putExtra("key_comment_scene", i19);
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        m9.c(b32.a1.f11528a, context, intent, false, 4, null);
    }

    public final void a(JSONObject jSONObject, c75.s0 s0Var) {
        c75.c cVar = s0Var != null ? (c75.c) s0Var.f20435i : null;
        BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
        boolean z16 = false;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("comment_id")) {
                    z16 = true;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
        }
        String string = z16 ? jSONObject.getString("comment_id") : null;
        if (baseFinderFeed == null) {
            return;
        }
        androidx.recyclerview.widget.c2 c2Var = s0Var != null ? s0Var.f20432f : null;
        WxRecyclerAdapter wxRecyclerAdapter = c2Var instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) c2Var : null;
        c75.r rVarS0 = wxRecyclerAdapter != null ? wxRecyclerAdapter.s0(s0Var.getItemViewType()) : null;
        od odVar = rVarS0 instanceof od ? (od) rVarS0 : null;
        if (odVar != null) {
            od.x0(odVar, s0Var, baseFinderFeed, false, ah0.v.Y(string), null, 0, 5, false, 1500L, 0, 5, 692, null);
        }
    }

    public final void a0(Context context, JSONObject necessaryParams, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = necessaryParams.has("topic_id") ? necessaryParams.getString("topic_id") : null;
        long jY = ah0.v.Y(string);
        try {
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
        }
        String string2 = necessaryParams.has("by_pass_info") ? necessaryParams.getString("by_pass_info") : null;
        try {
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e18);
        }
        String string3 = necessaryParams.has("follow_id") ? necessaryParams.getString("follow_id") : null;
        String str = string3 != null ? string3 : "";
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[jumpToFollowTopic] topicId=" + jY + " byPassInfo=" + string2 + " followId=" + str, null);
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", 4);
        intent.putExtra("key_by_pass_info", string2);
        intent.putExtra("KEY_TOPIC_ID", jY);
        intent.putExtra("key_entrance_type", i16);
        intent.putExtra("KEY_FOLLOW_ID", str);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).jh(context, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.content.Context r22, y42.l0 r23, org.json.JSONObject r24, c75.s0 r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.b(android.content.Context, y42.l0, org.json.JSONObject, c75.s0):void");
    }

    public final void b0(Context context, l0 l0Var, c75.s0 s0Var) {
        Object[] objArr;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        d05.v vVarA = zVar.a((AppCompatActivity) context);
        com.tencent.mm.plugin.finder.highlight.s sVar = (com.tencent.mm.plugin.finder.highlight.s) vVarA.e(com.tencent.mm.plugin.finder.highlight.s.class);
        BaseFinderFeed baseFinderFeed = l0Var.f429616f;
        if (baseFinderFeed == null || s0Var == null) {
            objArr = null;
        } else {
            androidx.lifecycle.c1 c1VarA = vVarA.a(f4.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            f4 f4Var = (f4) c1VarA;
            androidx.lifecycle.c1 c1VarA2 = vVarA.a(j7.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            objArr = null;
            f4.M3(f4Var, ((j7) c1VarA2).getFragment(), baseFinderFeed, s0Var, new com.tencent.mm.plugin.finder.viewmodel.component.a3(sVar), new b3(sVar), false, 32, null);
            if (sVar != null) {
                Activity context2 = f4Var.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                xa xaVar = (xa) zVar.a((AppCompatActivity) context2).a(xa.class);
                c3 c3Var = new c3(sVar);
                xaVar.getClass();
                sVar.f105633i.add(new va(c3Var, xaVar, 9, null));
            }
            f4Var.f126305y = new y1(new WeakReference(s0Var), s0Var);
        }
        if (sVar != null) {
            sVar.f105630f.f105620g = l0Var;
            com.tencent.mm.plugin.finder.highlight.p pVar = new com.tencent.mm.plugin.finder.highlight.p(sVar, s0Var, l0Var);
            if (sVar.f105629e == null) {
                int i16 = FinderLiveHighlightDrawer.f105585y;
                AppCompatActivity activity = sVar.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
                MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) activity;
                View decorView = sVar.getActivity().getWindow().getDecorView();
                kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
                com.tencent.mm.plugin.finder.highlight.j builder = sVar.f105631g;
                kotlin.jvm.internal.o.g(builder, "builder");
                FinderLiveHighlightDrawer finderLiveHighlightDrawer = new FinderLiveHighlightDrawer(mMFragmentActivity, null, 0, 6, null);
                finderLiveHighlightDrawer.setChangeBackgroundAlpha(false);
                finderLiveHighlightDrawer.setBackgroundColorRes(R.color.a9e);
                float fA = 1 - eo2.a.f222480a.a(mMFragmentActivity);
                Point pointB = nk.b(a3.f181960a);
                int i17 = pointB.x;
                int i18 = pointB.y;
                System.nanoTime();
                boolean z16 = oj.y() || oj.Q() || oj.A();
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (!z16) {
                    if (i18 >= i17) {
                        i17 = i18;
                    }
                    i18 = i17;
                }
                finderLiveHighlightDrawer.setTopOffset((int) (i18 * fA));
                Context context3 = finderLiveHighlightDrawer.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                builder.f105611o = context3;
                builder.f105604e = finderLiveHighlightDrawer;
                finderLiveHighlightDrawer.setId(R.id.sx9);
                finderLiveHighlightDrawer.setSquaresBackgroundResource(R.drawable.xo);
                finderLiveHighlightDrawer.setEnableClickBackgroundToCloseDrawer(true);
                finderLiveHighlightDrawer.h(builder);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                if (decorView instanceof FrameLayout) {
                    decorView.post(new com.tencent.mm.plugin.finder.highlight.h(decorView, finderLiveHighlightDrawer, layoutParams, builder, mMFragmentActivity, pVar));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveHighlightDrawer", "invalid frame layout", objArr);
                    pVar.invoke();
                }
                sVar.f105629e = finderLiveHighlightDrawer;
                finderLiveHighlightDrawer.h(new com.tencent.mm.plugin.finder.highlight.o(sVar));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveHighlightDrawerUIC", "add highlight drawer", objArr);
            } else {
                pVar.invoke();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.JumperUtils", "click on highlight drawer open", objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:225:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c0(android.content.Context r36, c75.s0 r37, y42.l0 r38, org.json.JSONObject r39, int r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.c0(android.content.Context, c75.s0, y42.l0, org.json.JSONObject, int):void");
    }

    public final String d(String str, String str2) {
        if (str != null) {
            if (!(str2 == null || str2.length() == 0)) {
                if (wk5.i0.l(str, "?", false)) {
                    str = str + str2;
                } else if (wk5.n0.y(str, "?", false)) {
                    str = str + '&' + str2;
                } else {
                    str = str + '?' + str2;
                }
            }
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final void d0(Context context, JSONObject necessaryParams, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        bb2 bb2Var = new bb2();
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = necessaryParams.has("doc_id") ? necessaryParams.getString("doc_id") : null;
        bb2Var.set(0, string);
        try {
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
        }
        String string2 = necessaryParams.has("album_thumb_url") ? necessaryParams.getString("album_thumb_url") : null;
        bb2Var.set(1, string2);
        try {
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e18);
        }
        String string3 = necessaryParams.has(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) ? necessaryParams.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) : null;
        bb2Var.set(2, string3);
        try {
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e19);
        }
        String string4 = necessaryParams.has(FFmpegMetadataRetriever.METADATA_KEY_ARTIST) ? necessaryParams.getString(FFmpegMetadataRetriever.METADATA_KEY_ARTIST) : null;
        bb2Var.set(3, string4);
        try {
        } catch (Exception e26) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e26);
        }
        String string5 = necessaryParams.has("media_streaming_url") ? necessaryParams.getString("media_streaming_url") : null;
        bb2Var.set(5, string5);
        rh4 rh4Var = new rh4();
        Intent intent = new Intent();
        intent.putExtra("key_mv_cover_url", bb2Var.getString(1));
        intent.putExtra("key_mv_poster", "");
        intent.putExtra("key_need_update_music_ball_url", true);
        intent.putExtra("key_mv_music_duration", bb2Var.getInteger(9));
        rh4Var.set(2, bb2Var.getString(1));
        rh4Var.set(3, "");
        rh4Var.set(4, bb2Var.getString(3));
        String string6 = bb2Var.getString(4);
        rh4Var.set(5, string6 == null || string6.length() == 0 ? bb2Var.getString(2) : bb2Var.getString(4));
        rh4Var.set(9, bb2Var.getString(3));
        rh4Var.set(10, Integer.valueOf(bb2Var.getInteger(9)));
        rh4Var.set(14, bb2Var.getString(2));
        rh4Var.set(16, bb2Var.getString(1));
        rh4Var.set(13, rh4Var.getString(2));
        rh4Var.set(11, bb2Var.getString(0));
        rh4Var.set(15, bb2Var.getString(14));
        rh4Var.set(9, bb2Var.getString(15));
        rh4Var.set(6, bb2Var.getString(16));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "jump to musicMvMainUI", null);
        i72 i72Var = new i72();
        i72Var.set(5, bb2Var.getString(0));
        i72Var.set(0, bb2Var.getString(2));
        i72Var.set(1, bb2Var.getString(3));
        i72Var.set(2, bb2Var.getString(5));
        i72Var.set(4, bb2Var.getString(5));
        i72Var.set(7, bb2Var.getString(4));
        i72Var.set(8, bb2Var.getString(1));
        i72Var.set(14, Integer.valueOf(bb2Var.getInteger(9)));
        i72Var.set(3, bb2Var.getString(6));
        v40 v40Var = v40.f120541a;
        String string7 = bb2Var.getString(0);
        if (string7 == null) {
            string7 = "";
        }
        v40Var.e(i72Var, string7, 13, rh4Var);
        String string8 = rh4Var.getString(14);
        if (string8 == null) {
            string8 = "";
        }
        intent.putExtra("key_mv_song_name", string8);
        String string9 = rh4Var.getString(15);
        if (string9 == null) {
            string9 = "";
        }
        intent.putExtra("key_mv_song_lyric", string9);
        String string10 = rh4Var.getString(4);
        if (string10 == null) {
            string10 = "";
        }
        intent.putExtra("key_mv_singer_name", string10);
        String string11 = rh4Var.getString(5);
        if (string11 == null) {
            string11 = "";
        }
        intent.putExtra("key_mv_album_name", string11);
        String string12 = rh4Var.getString(7);
        if (string12 == null) {
            string12 = "";
        }
        intent.putExtra("key_mv_music_genre", string12);
        intent.putExtra("key_mv_issue_date", String.valueOf(rh4Var.getLong(8)));
        String string13 = rh4Var.getString(16);
        if (string13 == null) {
            string13 = "";
        }
        intent.putExtra("key_mv_album_cover_url", string13);
        String string14 = rh4Var.getString(9);
        if (string14 == null) {
            string14 = "";
        }
        intent.putExtra("key_mv_identification", string14);
        String string15 = rh4Var.getString(6);
        intent.putExtra("key_mv_extra_info", string15 != null ? string15 : "");
        intent.putExtra("key_mv_music_duration", rh4Var.getInteger(10));
        intent.putExtra("key_mv_music_operation_url", rh4Var.getString(12));
        intent.putExtra("key_mv_song_mid", rh4Var.getString(11));
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Yf(context, intent);
    }

    public final void e(Intent intent, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_JUMP_INFO") : null;
        if (byteArrayExtra != null) {
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            finderJumpInfo.parseFrom(byteArrayExtra);
            callback.invoke(finderJumpInfo);
            return;
        }
        ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("FinderEntrance");
        if (raVarI0 != null) {
            kr2 kr2VarP0 = raVarI0.P0("FinderEntrance");
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) raVarI0.N.getCustom(20);
            if (kr2VarP0 == null || finderJumpInfo2 == null || finderJumpInfo2.getJumpinfo_type() != 3) {
                return;
            }
            callback.invoke(finderJumpInfo2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:340:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e0(android.content.Context r36, c75.s0 r37, y42.l0 r38, org.json.JSONObject r39, int r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 889
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.e0(android.content.Context, c75.s0, y42.l0, org.json.JSONObject, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:1009:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:1010:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:1014:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:1015:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x0693 A[PHI: r52
  0x0693: PHI (r52v4 java.lang.String) = (r52v2 java.lang.String), (r52v5 java.lang.String) binds: [B:1023:0x068c, B:1016:0x0680] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:1029:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:1033:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:1112:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x0819 A[Catch: Exception -> 0x081e, TRY_LEAVE, TryCatch #10 {Exception -> 0x081e, blocks: (B:1110:0x080d, B:1115:0x0819), top: B:1384:0x080d }] */
    /* JADX WARN: Removed duplicated region for block: B:1119:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:1122:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:1125:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:1126:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:1128:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:1141:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:1144:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:1156:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:1398:0x0682 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:889:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x0376 A[Catch: Exception -> 0x037b, TRY_LEAVE, TryCatch #12 {Exception -> 0x037b, blocks: (B:887:0x036a, B:892:0x0376), top: B:1388:0x036a }] */
    /* JADX WARN: Removed duplicated region for block: B:896:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:903:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:906:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:907:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:909:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:913:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:914:0x03bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(android.content.Context r51, y42.l0 r52, int r53, c75.s0 r54) {
        /*
            Method dump skipped, instructions count: 3384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.f(android.content.Context, y42.l0, int, c75.s0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:359:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x03cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f0(android.content.Context r27, y42.l0 r28, org.json.JSONObject r29, int r30, long r31, boolean r33, c75.s0 r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.f0(android.content.Context, y42.l0, org.json.JSONObject, int, long, boolean, c75.s0):void");
    }

    public final void g0(Context context, String str) throws Resources.NotFoundException {
        String string = js4.m.a(context).getString(R.string.zq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ProgressDialog progressDialog = f429718b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        f429718b = tw4.e1.P(context, "", string, true, true, new s2(null));
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new b2(str, new WeakReference(context), null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.content.Context r18, y42.l0 r19, java.lang.String r20, org.json.JSONObject r21, wq4.bb2 r22) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.h(android.content.Context, y42.l0, java.lang.String, org.json.JSONObject, wq4.bb2):void");
    }

    public final void h0(Context context, String str) {
        i9 i9Var = (i9) bv4.n0.c(i9.class);
        vc0 vc0Var = vc0.TingScene_FinderChat;
        k8 k8Var = (k8) i9Var;
        k8Var.vb(str, new x74.e(null, 0, 1613, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null));
        h9.d(k8Var.Ka(), context, false, null, null, null, null, vc0Var, null, 190, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List i(Context context, long j16, int i16) {
        int i17;
        if (context != 0) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            i17 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m;
        } else {
            i17 = 0;
        }
        i0 i0Var = (i0) d05.u.f207372a.e(f5.class).a(i0.class);
        if (context instanceof androidx.lifecycle.y) {
        }
        androidx.lifecycle.j0 j0VarI3 = i0Var.I3(j16, i17);
        StringBuilder sb6 = new StringBuilder("size=");
        Set set = (Set) j0VarI3.getValue();
        ArrayList arrayList = null;
        sb6.append(set != null ? Integer.valueOf(set.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", sb6.toString(), null);
        Set set2 = (Set) j0VarI3.getValue();
        if (set2 != null) {
            arrayList = new ArrayList();
            for (Object obj : set2) {
                if (((t) obj).f429707c == i16) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i0(android.content.Context r12, org.json.JSONObject r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.i0(android.content.Context, org.json.JSONObject, int, boolean):void");
    }

    public final int j(int i16, FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        MiniAppInfo mini_app_info = jumpInfo.getMini_app_info();
        int scene = mini_app_info != null ? mini_app_info.getScene() : 111166;
        if (i16 != 0) {
            return i16;
        }
        if (scene != 0) {
            return scene;
        }
        int business_type = jumpInfo.getBusiness_type();
        if (business_type == 1) {
            return s51.a.CTRL_INDEX;
        }
        if (business_type == 2) {
            return 1200;
        }
        if (business_type == 7) {
            return com.tencent.mm.plugin.appbrand.jsapi.profile.p.CTRL_INDEX;
        }
        if (business_type != 12) {
            return 111166;
        }
        return com.tencent.mm.plugin.appbrand.jsapi.contact.u0.CTRL_INDEX;
    }

    public final void j0(Context context, long j16, JSONObject necessaryParams, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        int i17 = 0;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = necessaryParams.has("query") ? necessaryParams.getString("query") : null;
        try {
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
        }
        String string2 = necessaryParams.has("session_buffer") ? necessaryParams.getString("session_buffer") : null;
        if (string2 == null) {
            string2 = "";
        }
        try {
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e18);
        }
        int i18 = necessaryParams.has("search_scene") ? necessaryParams.getInt("search_scene") : 0;
        try {
            if (necessaryParams.has("comment_scene")) {
                i17 = necessaryParams.getInt("comment_scene");
            }
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e19);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[jumpSearch] searchScene=" + i18 + " query=" + string + " sessionBuffer=" + string2 + " commentScene=" + i17, null);
        Intent intent = new Intent();
        if (!x8.K0(string)) {
            intent.putExtra("key_search_query", string != null ? string : "");
            byte[] bytes = string2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            intent.putExtra("key_search_session_buffer", bytes);
            intent.putExtra("key_search_is_from_feed_list", true);
            intent.putExtra("key_search_feed_id", j16);
            intent.putExtra("key_search_comment_scene", i17);
            intent.putExtra("key_search_request_scene", i18);
            intent.putExtra("key_search_ban_get_hot_search_list", true);
        }
        intent.putExtra("key_entrance_type", 1);
        intent.putExtra("key_entrance_type", i16);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jb(context, null, intent);
    }

    public final String k(String str, String str2, String str3) {
        int i16 = 1;
        if (!(str == null || str.length() == 0)) {
            return str;
        }
        if (!(str3 == null || str3.length() == 0)) {
            return str3;
        }
        if (kotlin.jvm.internal.o.b(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str2)) {
            i16 = 2;
        } else if (kotlin.jvm.internal.o.b("TWO_FLOW", str2)) {
            i16 = 4;
        } else if (kotlin.jvm.internal.o.b("single_comment", str2)) {
            i16 = 5;
        }
        return String.valueOf(i16);
    }

    public final void k0(Context context) {
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).i(context);
    }

    public final String l(Context context, JSONArray jSONArray) throws JSONException, Resources.NotFoundException {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        if (jSONArray != null) {
            int length = jSONArray.length();
            if (length > 0) {
                string = jSONArray.getString(0);
                if (length != 1) {
                    string = context.getResources().getString(R.string.eq9, string, Integer.valueOf(length));
                }
            } else {
                string = "";
            }
        } else {
            string = null;
        }
        return string == null ? "" : string;
    }

    public final void l0(Context context, l0 l0Var, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            e71 e71Var = new e71();
            e71Var.set(0, jSONObject.optString("icon_id"));
            e71Var.set(1, jSONObject.optString("description"));
            e71Var.set(2, jSONObject.optString("source_id"));
            r7 r7Var = r7.f97042a;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            r7Var.o((AppCompatActivity) context, l0Var.f429616f, e71Var);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.JumperUtils", th6, "jumpOnlineService failed", new Object[0]);
        }
    }

    public final int m(Context context, l0 l0Var) {
        BaseFinderFeed baseFinderFeed;
        List<t> listI = i(context, (l0Var == null || (baseFinderFeed = l0Var.f429616f) == null) ? 0L : baseFinderFeed.getItemId(), 15);
        if (listI == null) {
            return 0;
        }
        for (t tVar : listI) {
            StringBuilder sb6 = new StringBuilder("allJumpInfo ");
            sb6.append(tVar.f429708d.size());
            sb6.append(", ");
            List<FinderJumpInfo> list = tVar.f429708d;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((FinderJumpInfo) it.next()).getBusiness_type()));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", sb6.toString(), null);
            for (FinderJumpInfo finderJumpInfo : list) {
                t2 t2Var = f429717a;
                LinkedList<w26> style = finderJumpInfo.getStyle();
                kotlin.jvm.internal.o.f(style, "getStyle(...)");
                if (t2Var.s(style)) {
                    return finderJumpInfo.getBusiness_type();
                }
            }
        }
        return 0;
    }

    public final void m0(String str, WeImageView weImageView, View view) {
        if (x8.K0(str) || weImageView == null) {
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/JumperUtils", "loadImage", "(Ljava/lang/String;Lcom/tencent/mm/ui/widget/imageview/WeImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/jumper/JumperUtils", "loadImage", "(Ljava/lang/String;Lcom/tencent/mm/ui/widget/imageview/WeImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/JumperUtils", "loadImage", "(Ljava/lang/String;Lcom/tencent/mm/ui/widget/imageview/WeImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/jumper/JumperUtils", "loadImage", "(Ljava/lang/String;Lcom/tencent/mm/ui/widget/imageview/WeImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new z3(str, f40.f119622f), p1Var.h(oe2.o1.C));
        i2 i2Var = new i2(view);
        cVarB.getClass();
        cVarB.f247285d = i2Var;
        cVarB.f247291j = new j2(view);
        cVarB.f247290i = new k2(view);
        cVarB.c(weImageView);
    }

    public final int n(l0 l0Var) {
        Object next;
        LinkedList<w26> style = l0Var.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            w26 w26Var = (w26) next;
            boolean z16 = true;
            if (w26Var.getInteger(1) != l0Var.f429628r || w26Var.getInteger(2) != l0Var.f429629s) {
                z16 = false;
            }
            if (z16) {
                break;
            }
        }
        w26 w26Var2 = (w26) next;
        if (w26Var2 == null) {
            LinkedList<w26> style2 = l0Var.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style2, "getStyle(...)");
            w26Var2 = (w26) ph5.n0.X(style2);
        }
        if (w26Var2 != null) {
            return w26Var2.getInteger(0);
        }
        return 0;
    }

    public final String n0(String recommendReason, String recommendWording) {
        kotlin.jvm.internal.o.g(recommendReason, "recommendReason");
        kotlin.jvm.internal.o.g(recommendWording, "recommendWording");
        if (recommendReason.length() > 0) {
            if (recommendWording.length() > 0) {
                return recommendReason + ": " + recommendWording;
            }
        }
        if (recommendReason.length() > 0) {
            return recommendReason;
        }
        return recommendWording.length() > 0 ? recommendWording : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x003b A[PHI: r0 r1
  0x003b: PHI (r0v19 java.lang.String) = (r0v3 java.lang.String), (r0v10 java.lang.String), (r0v15 java.lang.String), (r0v22 java.lang.String) binds: [B:175:0x00ea, B:143:0x0091, B:128:0x0067, B:110:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x003b: PHI (r1v9 java.lang.String) = (r1v1 java.lang.String), (r1v5 java.lang.String), (r1v7 java.lang.String), (r1v10 java.lang.String) binds: [B:175:0x00ea, B:143:0x0091, B:128:0x0067, B:110:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String o(wq4.w26 r9) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.t2.o(wq4.w26):java.lang.String");
    }

    public final void o0(l0 jumpInfoEx) {
        String app_id;
        String appusername;
        kotlin.jvm.internal.o.g(jumpInfoEx, "jumpInfoEx");
        FinderJumpInfo finderJumpInfo = jumpInfoEx.f429607a;
        MiniAppInfo mini_app_info = finderJumpInfo.getMini_app_info();
        String str = "";
        if (mini_app_info == null || (app_id = mini_app_info.getApp_id()) == null) {
            app_id = "";
        }
        MiniAppInfo mini_app_info2 = finderJumpInfo.getMini_app_info();
        if (mini_app_info2 != null && (appusername = mini_app_info2.getAppusername()) != null) {
            str = appusername;
        }
        if (app_id.length() == 0) {
            if (str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[preloadMiniApp] both appId and appUserName is empty", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[preloadMiniApp] appId:" + app_id + " , appUserName:" + str, null);
        ((m5) bv4.n0.c(m5.class)).M7(str, app_id, 11);
        ((h4) bv4.n0.c(h4.class)).ng(r5.K);
    }

    public final String p(Context context, FinderJumpInfo info) {
        String string;
        String necessary_params;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        String recommend_reason = info.getRecommend_reason();
        if ((recommend_reason == null || recommend_reason.length() == 0) && 6 == info.getBusiness_type()) {
            Resources resources = context.getResources();
            recommend_reason = resources != null ? resources.getString(R.string.d16) : null;
        }
        String str = "";
        if (recommend_reason == null || recommend_reason.length() == 0) {
            recommend_reason = info.getWording();
            if (recommend_reason == null) {
                recommend_reason = "";
            }
        } else {
            String wording = info.getWording();
            if (!(wording == null || wording.length() == 0)) {
                recommend_reason = recommend_reason + ": " + info.getWording();
            }
        }
        kotlin.jvm.internal.o.d(recommend_reason);
        int business_type = info.getBusiness_type();
        if (business_type == 18 || business_type == 21) {
            NativeInfo native_info = info.getNative_info();
            if (native_info != null && (necessary_params = native_info.getNecessary_params()) != null) {
                str = necessary_params;
            }
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("singers");
                if (jSONArrayOptJSONArray == null) {
                    return recommend_reason;
                }
                int length = jSONArrayOptJSONArray.length();
                if (length == 1) {
                    Resources resources2 = context.getResources();
                    string = resources2 != null ? resources2.getString(R.string.eqk, recommend_reason, jSONArrayOptJSONArray.get(0)) : null;
                    if (string == null) {
                        return recommend_reason;
                    }
                } else {
                    if (length <= 1) {
                        return recommend_reason;
                    }
                    Resources resources3 = context.getResources();
                    string = resources3 != null ? resources3.getString(R.string.eqi, recommend_reason, jSONArrayOptJSONArray.get(0), Integer.valueOf(length)) : null;
                    if (string == null) {
                        return recommend_reason;
                    }
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e16.getMessage(), null);
                return recommend_reason;
            }
        } else {
            if (business_type != 39) {
                return recommend_reason;
            }
            Resources resources4 = context.getResources();
            string = resources4 != null ? resources4.getString(R.string.ckw) : null;
            if (string == null) {
                return recommend_reason;
            }
        }
        return string;
    }

    public final void p0(WeImageView weImageView, k0 k0Var) {
        int i16 = k0Var.f429596d;
        if (i16 > 0) {
            weImageView.setImageResource(i16);
        }
        if (k0Var.f429597e > 0) {
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(k0Var.f429597e));
        }
    }

    public final String q(String necessaryParams) {
        kotlin.jvm.internal.o.g(necessaryParams, "necessaryParams");
        int I = wk5.n0.I(necessaryParams, "\"tmpl_topic_id\":", 0, false, 6, null) + 16;
        int I2 = wk5.n0.I(necessaryParams, ",", I, false, 4, null);
        boolean z16 = false;
        if (I >= 0 && I < I2) {
            z16 = true;
        }
        return (!z16 || I2 >= necessaryParams.length()) ? "" : necessaryParams.subSequence(I, I2).toString();
    }

    public final void q0(Context context, FinderItem item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_PROMOTION_FIRST_SHOWN_BOOLEAN_SYNC;
        if (r2VarD.o(y2Var, false)) {
            return;
        }
        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e6y, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.tq0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        sj.b((TextView) viewFindViewById);
        Button button = (Button) viewInflate.findViewById(R.id.b5i);
        if (button != null) {
            sj.b(button);
            button.setOnClickListener(new q2(context, item, v1Var));
        }
        Button button2 = (Button) viewInflate.findViewById(R.id.c9z);
        if (button2 != null) {
            sj.b(button2);
            button2.setOnClickListener(new r2(context, item, v1Var));
        }
        v1Var.k(viewInflate);
        v1Var.q();
    }

    public final int r(Context context, String str, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean zB = kotlin.jvm.internal.o.b(str, np2.c.e(context));
        if (zB && !z16) {
            return 33;
        }
        if (zB && z16) {
            return 137;
        }
        return (zB || z16) ? 136 : 32;
    }

    public final boolean r0(String str) {
        RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
        if (qy1.d.g().c(repairerConfigLocationPoiDrawer) == 1 || v55.c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1) {
            if (!(str != null && wk5.i0.w(str, "foursquare_", false)) && ((Number) a20.f118939a.g0().p()).intValue() != 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean s(List styles) {
        kotlin.jvm.internal.o.g(styles, "styles");
        ArrayList arrayList = new ArrayList(ph5.d0.q(styles, 10));
        Iterator it = styles.iterator();
        while (it.hasNext()) {
            w26 w26Var = (w26) it.next();
            arrayList.add("show_style=" + w26Var.getInteger(2) + "#show_position=" + w26Var.getInteger(1));
        }
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", String.valueOf(arrayList), null);
        Iterator it5 = styles.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            w26 w26Var2 = (w26) next;
            if (w26Var2.getInteger(2) == 19 && w26Var2.getInteger(1) == 15) {
                obj = next;
                break;
            }
        }
        return obj != null;
    }

    public final boolean u(Context context, l0 l0Var) {
        BaseFinderFeed baseFinderFeed;
        Integer numValueOf = l0Var != null ? Integer.valueOf(l0Var.f429628r) : null;
        if (numValueOf == null || numValueOf.intValue() != 1) {
            if (numValueOf == null || numValueOf.intValue() != 15) {
                return false;
            }
            List listI = i(context, (l0Var == null || (baseFinderFeed = l0Var.f429616f) == null) ? 0L : baseFinderFeed.getItemId(), 1);
            if (listI == null) {
                return false;
            }
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                if (!((t) it.next()).f429708d.isEmpty()) {
                }
            }
            return false;
        }
        if (m(context, l0Var) <= 0) {
            return false;
        }
        return true;
    }

    public final boolean v(l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        int iN = n(infoEx);
        return iN == 1 || iN == 2;
    }

    public final boolean w(FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        return jumpInfo.getExt_type() == 2;
    }

    public final boolean x(String str) {
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        return ph5.z.E(new String[]{FinderLiveAnchorUI.class.getName(), FinderLiveAnchorAffinityUI.class.getName(), FinderLiveAnchorWithoutAffinityUI.class.getName(), FinderLiveVisitorAffinityUI.class.getName(), FinderLiveVisitorWithoutAffinityUI.class.getName()}, str);
    }

    public final void y(Context context, l0 l0Var, c75.s0 s0Var, ss0 ss0Var) {
        int i16;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i17 = ((context instanceof FinderTopicTimelineUI) && (jzVar != null ? jzVar.f126830m : 0) == 172) ? 1 : 0;
        BaseFinderFeed baseFinderFeed = l0Var.f429616f;
        if (baseFinderFeed != null) {
            if (s0Var != null) {
                d05.u uVar = d05.u.f207372a;
                ((f4) uVar.b(context).a(f4.class)).K3(((j7) uVar.b(context).a(j7.class)).getFragment(), baseFinderFeed, s0Var, ((com.tencent.mm.plugin.finder.playlist.x1) uVar.b(context).a(com.tencent.mm.plugin.finder.playlist.x1.class)).C3());
            }
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.playlist.x1 x1Var = (com.tencent.mm.plugin.finder.playlist.x1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.playlist.x1.class);
            if (x1Var != null) {
                FinderItem feedObject = baseFinderFeed.getFeedObject();
                int adapterPosition = s0Var != null ? s0Var.getAdapterPosition() : 0;
                Context context2 = s0Var != null ? s0Var.f20431e : null;
                if (context2 == null) {
                    context2 = a3.f181960a;
                }
                int iC = nk.c(context2);
                Point pointB = nk.b(a3.f181960a);
                int i18 = pointB.x;
                int i19 = pointB.y;
                System.nanoTime();
                boolean z16 = oj.y() || oj.Q() || oj.A();
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (z16) {
                    i16 = i19 - iC;
                } else {
                    if (i19 >= i18) {
                        i18 = i19;
                    }
                    i16 = i18 - iC;
                }
                x1Var.F3(feedObject, i17, adapterPosition, (int) (i16 * eo2.a.f222480a.a(s0Var != null ? s0Var.f20431e : null)), ss0Var);
            }
        }
    }
}
