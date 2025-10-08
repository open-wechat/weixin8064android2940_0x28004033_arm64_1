package com.tencent.mm.feature.finder.live;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.assist.a8;
import com.tencent.mm.plugin.finder.assist.x7;
import com.tencent.mm.plugin.finder.feed.md;
import com.tencent.mm.plugin.finder.feed.ui.FinderH5JumpEmptyUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostPendingUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostSelectContactUI;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.utils.fake.LiveConfigDebug$configEventListener$2$1;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.plugin.finder.live.viewmodel.p9;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import com.tencent.mm.plugin.finder.storage.c30;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.wcdb.core.Table;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import dl.ka;
import dz0.na;
import dz0.pa;
import dz0.qa;
import dz0.w6;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.la;
import pp2.z8;
import qb2.ge;
import qb2.nc;
import wq4.a21;
import wq4.ad0;
import wq4.al2;
import wq4.ay1;
import wq4.b12;
import wq4.b21;
import wq4.bj1;
import wq4.cj1;
import wq4.ef2;
import wq4.f32;
import wq4.gx3;
import wq4.gy3;
import wq4.jp1;
import wq4.k52;
import wq4.kr2;
import wq4.lk2;
import wq4.mj;
import wq4.o15;
import wq4.s12;
import wq4.tz3;
import x52.nl;
import y62.ze;

@cv4.b
/* loaded from: classes9.dex */
public final class v4 extends gu4.k0 implements s00.x0 {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final LinkedHashMap F;
    public final Map G;

    /* renamed from: g */
    public final ConcurrentHashMap f63092g;

    /* renamed from: h */
    public final ConcurrentHashMap f63093h;

    /* renamed from: i */
    public final ConcurrentHashMap f63094i;

    /* renamed from: m */
    public final ConcurrentHashMap f63095m;

    /* renamed from: n */
    public final com.tencent.mm.sdk.platformtools.q3 f63096n;

    /* renamed from: o */
    public String f63097o;

    /* renamed from: p */
    public s1 f63098p;

    /* renamed from: q */
    public final com.tencent.mm.sdk.platformtools.u2 f63099q;

    /* renamed from: r */
    public final Stack f63100r;

    /* renamed from: s */
    public final oh5.g f63101s;

    /* renamed from: t */
    public final oh5.g f63102t;

    /* renamed from: u */
    public final oh5.g f63103u;

    /* renamed from: v */
    public final oh5.g f63104v;

    /* renamed from: w */
    public final oh5.g f63105w;

    /* renamed from: x */
    public final oh5.g f63106x;

    /* renamed from: y */
    public final oh5.g f63107y;

    /* renamed from: z */
    public final oh5.g f63108z;

    public v4() {
        super("PluginFinderLive");
        this.f63092g = new ConcurrentHashMap();
        this.f63093h = new ConcurrentHashMap();
        this.f63094i = new ConcurrentHashMap();
        this.f63095m = new ConcurrentHashMap();
        this.f63096n = new com.tencent.mm.sdk.platformtools.q3("FinderLiveInfoHandler");
        this.f63099q = new com.tencent.mm.sdk.platformtools.u2(500);
        this.f63100r = new Stack();
        this.f63101s = oh5.h.a(new d4(this));
        this.f63102t = oh5.h.a(new f4(this));
        this.f63103u = oh5.h.a(new e4(this));
        this.f63104v = oh5.h.a(new a4(this));
        this.f63105w = oh5.h.a(new g4(this));
        this.f63106x = oh5.h.a(new z3(this));
        this.f63107y = oh5.h.a(new o3(this));
        this.f63108z = oh5.h.a(new q3(this));
        this.A = oh5.h.a(new b4(this));
        this.B = oh5.h.a(new c4(this));
        this.C = oh5.h.a(new n3(this));
        this.D = oh5.h.a(new p3(this));
        this.E = oh5.h.a(h4.f62892d);
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
    }

    public static final String Ia(CameraManager cameraManager, int i16) throws CameraAccessException {
        String str;
        String[] cameraIdList = cameraManager.getCameraIdList();
        kotlin.jvm.internal.o.f(cameraIdList, "getCameraIdList(...)");
        int length = cameraIdList.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                str = null;
                break;
            }
            str = cameraIdList[i17];
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            kotlin.jvm.internal.o.f(cameraCharacteristics, "getCameraCharacteristics(...)");
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == i16) {
                break;
            }
            i17++;
        }
        if (str != null) {
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveFeatureService", "can not find the id: %s in camera manage", Integer.valueOf(i16));
        return String.valueOf(i16);
    }

    public static final int Ka(CameraCharacteristics cameraCharacteristics) {
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            if ((!(iArr.length == 0)) && ph5.z.D(iArr, 1)) {
                return 1;
            }
        }
        return 0;
    }

    public static final int Ma(CameraCharacteristics cameraCharacteristics) {
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
        if (iArr != null) {
            if ((!(iArr.length == 0)) && ph5.z.D(iArr, 1)) {
                return 1;
            }
        }
        return 0;
    }

    public static final void Mb(TextView textView, float f16, boolean z16) {
        if (textView != null) {
            textView.setPaddingRelative(0, 0, z16 ? is4.a.a(textView.getContext(), f16) : 0, 0);
        }
    }

    public static final void c(Integer num, List list, String str, String str2, String str3, v4 v4Var, FinderObject finderObject, String str4, long j16) {
        b12 b12Var;
        String string;
        int integer = 1;
        String str5 = (num != null && num.intValue() == 1) ? "mmbiz_oftenread_bar" : (num != null && num.intValue() == 2) ? "mmbiz_live_bar" : (num != null && num.intValue() == 3) ? "mmbiz_tl" : (num != null && num.intValue() == 4) ? "mmbiz_message" : (num != null && num.intValue() == 8) ? "mmbiz_profile" : (num != null && num.intValue() == 9) ? "mmbiz_article" : (num != null && num.intValue() == 11) ? "mmbiz_big_card" : (num != null && num.intValue() == 12) ? "mmbiz_first_card" : (num != null && num.intValue() == 13) ? "mmbiz_second_card" : (num != null && num.intValue() == 14) ? "mmbiz_his_card" : (num != null && num.intValue() == 15) ? "mmbiz_sideways" : (num != null && num.intValue() == 17) ? "mmbiz_subscribe" : (num != null && num.intValue() == 20) ? "mmbiz_oftenread_bar_list" : (num != null && num.intValue() == 18) ? "fouce" : (num != null && num.intValue() == 19) ? "recmd" : (num != null && num.intValue() == 21) ? "fouce_hori" : "";
        StringBuilder sb6 = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList<>();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str6 = (String) it.next();
                sb6.append(str6);
                sb6.append(",");
                arrayList.add(str6);
            }
        }
        Intent intent = new Intent();
        intent.putExtra("key_enter_live_export_id", str == null ? "" : str);
        intent.putExtra("key_enter_live_param_visitor_enter_scene", 4);
        intent.putExtra("key_enter_live_param_pull_more_type", 1);
        intent.putStringArrayListExtra("key_enter_live_export_id_list", arrayList);
        if (!(sb6.length() == 0)) {
            intent.putExtra("key_enter_live_param_by_pass_type", 3);
            intent.putExtra("key_enter_live_param_by_pass_info", sb6.toString());
        }
        if ((num != null && num.intValue() == 18) || ((num != null && num.intValue() == 19) || (num != null && num.intValue() == 21))) {
            nz.q qVar = (nz.q) bv4.n0.c(nz.q.class);
            yc2.m1 m1Var = yc2.m1.f434097d;
            ((mz.m) qVar).getClass();
            ex1.a.f("341");
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.getClass();
            h4Var.f433939a = "341";
            intent.putExtra("key_enter_live_param_by_pass_type", 8);
        } else {
            nz.q qVar2 = (nz.q) bv4.n0.c(nz.q.class);
            yc2.m1 m1Var2 = yc2.m1.f434097d;
            ((mz.m) qVar2).getClass();
            ex1.a.f("temp_12");
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var2 = yc2.h0.f433913i;
            h4Var2.getClass();
            h4Var2.f433939a = "temp_12";
        }
        lf0.g gVar = new lf0.g();
        try {
            gVar.s("bizusername", str2);
            gVar.s("exposeType", str5);
            gVar.s("finder_username", finderObject.getUsername());
            gVar.s("wx_username", str2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderLiveFeatureService", "err:" + e16.getMessage(), null);
        }
        intent.putExtra("key_chnl_extra", gVar.toString());
        String sessionBuffer = str3 == null || str3.length() == 0 ? finderObject.getSessionBuffer() : str3;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        long id6 = finderObject.getId();
        jp1 liveInfo = finderObject.getLiveInfo();
        Long lValueOf = Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L);
        String objectNonceId = finderObject.getObjectNonceId();
        String str7 = objectNonceId == null ? "" : objectNonceId;
        jp1 liveInfo2 = finderObject.getLiveInfo();
        String str8 = (liveInfo2 == null || (string = liveInfo2.getString(3)) == null) ? "" : string;
        jp1 liveInfo3 = finderObject.getLiveInfo();
        if (liveInfo3 != null && (b12Var = (b12) liveInfo3.getCustom(9)) != null) {
            integer = b12Var.getInteger(0);
        }
        v4Var.sb(intent, context, id6, lValueOf, "", str7, "", str4, sessionBuffer, "", 0, str8, integer, true, j16, Integer.valueOf(num != null ? num.intValue() : 0));
    }

    public static final void da(v4 v4Var, FinderObject finderObject, Context context, String str, int i16, int i17, int i18, String str2, pp2.m4 m4Var, pp2.m4 m4Var2) {
        jp1 liveInfo;
        v4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "getOpenFinderLiveReplay errCode:" + i18 + " errType:" + i17 + " errMsg:" + str2, null);
        if (i17 != 0 || i18 != 0) {
            if (m4Var2 != null) {
                m4Var2.a(Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR));
                return;
            }
            return;
        }
        boolean zIa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(finderObject != null ? finderObject.getUsername() : null, finderObject != null ? finderObject.getLiveInfo() : null);
        StringBuilder sb6 = new StringBuilder("autoOpenFinderLiveReplay isReplayLive:");
        sb6.append(zIa);
        sb6.append(',');
        sb6.append((finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? null : qd2.a.f335566a.y(liveInfo));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        if (!zIa) {
            if (m4Var2 != null) {
                m4Var2.a(Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND));
            }
        } else {
            ah0.v.V(new z1(v4Var, finderObject, i16, str, context));
            if (m4Var != null) {
                m4Var.a(0);
            }
        }
    }

    public static final ht4.i0 fa(v4 v4Var) {
        v4Var.getClass();
        return ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Vc(c30.f119433d);
    }

    public xb5.n Ad(String str, jp1 liveInfo) {
        kotlin.jvm.internal.o.g(liveInfo, "liveInfo");
        boolean zAe = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(liveInfo);
        boolean zIa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(str, liveInfo);
        boolean zSa = ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).sa(liveInfo);
        int integer = liveInfo.getInteger(2);
        StringBuilder sb6 = new StringBuilder("getLiveCardState(live:");
        sb6.append(liveInfo.getLong(0));
        sb6.append("),liveStatus:");
        sb6.append(integer);
        sb6.append('(');
        sb6.append(liveInfo.getInteger(2));
        sb6.append("),isChargeLive:");
        sb6.append(zAe);
        sb6.append(",isLiveReplay:");
        sb6.append(zIa);
        sb6.append(", producingReplay:");
        sb6.append(zSa);
        sb6.append(",purchaseInfo null:");
        sb6.append(((ay1) liveInfo.getCustom(28)) == null);
        sb6.append(",anchorUserName:");
        sb6.append(str);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        return zAe ? xb5.n.f422288d : zIa ? xb5.n.f422289e : zSa ? xb5.n.f422290f : integer == 1 ? xb5.n.f422291g : xb5.n.f422292h;
    }

    public void Ba(long j16, int i16, gy3 gy3Var) {
        this.f63093h.put(Long.valueOf(j16), new oh5.l(Integer.valueOf(i16), gy3Var));
        StringBuilder sb6 = new StringBuilder("cache style flag for live ");
        sb6.append(j16);
        sb6.append(", switch = ");
        sb6.append(i16);
        sb6.append(", anchorStatus = ");
        sb6.append(gy3Var != null ? Integer.valueOf(gy3Var.getInteger(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
    }

    public void Ca(Context context, di5.l lVar) {
        if (context != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            boolean zY = ah0.v.y(k4Var.L0().getInt("live_status_flag", 0), 1);
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            boolean zM = gp.b.m(context, false, null);
            if (zY && !zM) {
                k4Var.L0().putInt("live_status_flag", 0);
                new rb2.q0(np2.c.e(context), new m2(System.currentTimeMillis(), lVar, c0Var, context, this)).j();
            } else if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "checkUnfinishLive localUnfinishLive:" + zY + " livingAsAnchor:" + zM, null);
        }
    }

    public xb5.n Cd(s12 shareObject, boolean z16) {
        jp1 jp1VarMc;
        boolean zAe;
        gy3 gy3Var;
        Long lH;
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        boolean z17 = false;
        if (z16) {
            String string = shareObject.getString(0);
            jp1VarMc = mc((string == null || (lH = wk5.h0.h(string)) == null) ? 0L : lH.longValue());
            if (jp1VarMc == null) {
                jp1VarMc = (jp1) shareObject.getCustom(24);
            }
        } else {
            jp1VarMc = (jp1) shareObject.getCustom(24);
        }
        if (jp1VarMc != null) {
            zAe = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(jp1VarMc);
        } else {
            int i16 = xb5.g.f422276a;
            int integer = shareObject.getInteger(22);
            zAe = integer == 2 || integer == 8 || integer == 16;
        }
        boolean zIa = jp1VarMc != null ? ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(shareObject.getString(1), jp1VarMc) : ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).pe(shareObject);
        boolean zSa = jp1VarMc != null ? ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).sa(jp1VarMc) : false;
        int integer2 = jp1VarMc != null ? jp1VarMc.getInteger(2) : shareObject.getInteger(13);
        oh5.l lVarYc = yc(jp1VarMc != null ? jp1VarMc.getLong(0) : 0L);
        StringBuilder sb6 = new StringBuilder("updateLiveTag desc:");
        sb6.append(shareObject.getString(4));
        sb6.append("(live:");
        sb6.append(shareObject.getString(0));
        sb6.append(' ');
        sb6.append(shareObject.getString(3));
        sb6.append("),liveStatus:");
        sb6.append(integer2);
        sb6.append('(');
        sb6.append(jp1VarMc != null ? Integer.valueOf(jp1VarMc.getInteger(2)) : null);
        sb6.append("),chargFlag:");
        sb6.append(shareObject.getInteger(22));
        sb6.append(",isChargeLive:");
        sb6.append(zAe);
        sb6.append(",isLiveReplay:");
        sb6.append(zIa);
        sb6.append(", producingReplay:");
        sb6.append(zSa);
        sb6.append(", liveInfo null:");
        sb6.append(jp1VarMc == null);
        sb6.append(",purchaseInfo null:");
        sb6.append((jp1VarMc != null ? (ay1) jp1VarMc.getCustom(28) : null) == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        if (zAe) {
            return xb5.n.f422288d;
        }
        if (integer2 == 1) {
            return xb5.n.f422291g;
        }
        if (ah0.v.y(lVarYc != null ? ((Number) lVarYc.f319907d).intValue() : 0, 1)) {
            if (lVarYc != null && (gy3Var = (gy3) lVarYc.f319908e) != null && gy3Var.getInteger(0) == 1) {
                z17 = true;
            }
            if (z17) {
                return xb5.n.f422293i;
            }
        }
        return zIa ? xb5.n.f422289e : zSa ? xb5.n.f422290f : xb5.n.f422292h;
    }

    public boolean Ce() {
        return nc.f334681a.A();
    }

    public Object Db(Context context, long j16, String str, ImageView imageView, int i16, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new j3(this, i16, context, j16, str, imageView, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    public void Ed(long j16, boolean z16, c65.b bVar, s00.u0 u0Var, int i16, String exportId, gx3 gx3Var, b21 b21Var) {
        kotlin.jvm.internal.o.g(exportId, "exportId");
        this.f63096n.post(new v3(this, j16, z16, i16, exportId, gx3Var, b21Var, bVar, u0Var));
    }

    public boolean Fa(int i16) {
        boolean zY = ah0.v.y(i16, 524288);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "feedSwitch type=" + zY, null);
        return zY;
    }

    public void Fd(long j16, int i16, long j17, c65.b bVar, s00.u0 u0Var, int i17) {
        oh5.o oVar = (oh5.o) this.f63092g.get(Long.valueOf(j16));
        if (oVar == null || !(((Number) oVar.f319915d).intValue() == i16 || ge(oVar, j17))) {
            s00.x0.g9(this, j16, true, bVar, u0Var, i17, null, null, null, 224, null);
        } else {
            ah0.v.V(new w3(u0Var, j16, oVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Fe(String encryptedId, String nonceId, Context context, di5.r callback, al2 al2Var) {
        kotlin.jvm.internal.o.g(encryptedId, "encryptedId");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(callback, "callback");
        ArrayList<oh5.l> arrayList = new ArrayList();
        arrayList.add(new oh5.l(encryptedId, nonceId));
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (oh5.l lVar : arrayList) {
            ef2 ef2Var = new ef2();
            ef2Var.set(4, (String) lVar.f319907d);
            ef2Var.set(1, (String) lVar.f319908e);
            arrayList2.add(ef2Var);
        }
        ma5.g gVarJ = new g32.q(arrayList2, 3, 0, 0, null, null, null, null, 0, null, null, null, null, al2Var, null, 24560, null).j();
        gVarJ.K(new i4(encryptedId, nonceId, callback));
        if (context == 0 || !(context instanceof MMActivity)) {
            return;
        }
        gVarJ.m((c65.b) context);
    }

    public void Hb(TextView textView, ImageView imageView, pp2.c cVar, float f16) {
        s12 s12Var;
        s12 s12Var2;
        Jb(textView, imageView, new t00.a((cVar == null || (s12Var2 = cVar.f329411b) == null) ? null : s12Var2.getString(17), (cVar == null || (s12Var = cVar.f329411b) == null) ? 0 : s12Var.getInteger(18)), f16);
    }

    public void He(ImageView imageView, xb5.y resType, int i16) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(resType, "resType");
        imageView.setImageResource(i16);
    }

    public void Ie(boolean z16) {
        Object next;
        int i16;
        Object next2;
        Object next3;
        int i17;
        Object next4;
        Object next5;
        int i18;
        int i19;
        xc2.e eVar = xc2.e.f422337a;
        List list = xc2.e.f422339c;
        Iterator it = list.iterator();
        int i26 = 0;
        while (true) {
            int i27 = 4;
            int i28 = 3600;
            Object obj = null;
            if (!it.hasNext()) {
                int i29 = 0;
                for (Object obj2 : list) {
                    int i36 = i29 + 1;
                    if (i29 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str = (String) obj2;
                    if (!kotlin.jvm.internal.o.b(str, "anchorlive.more") && wk5.i0.x(str, "anchorlive.more", false, 2, obj)) {
                        Iterator it5 = list.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                next5 = obj;
                                break;
                            }
                            next5 = it5.next();
                            String str2 = (String) next5;
                            if (!kotlin.jvm.internal.o.b(str2, str) && wk5.i0.x(str2, str, false, 2, obj)) {
                                break;
                            }
                        }
                        if (next5 == null) {
                            List listB0 = wk5.n0.b0(str, new String[]{"."}, false, 0, 6, null);
                            String str3 = listB0.size() == i27 ? "anchorlive.more." + ((String) listB0.get(2)) : "";
                            lk2 lk2Var = new lk2();
                            lk2Var.f404139i = i28;
                            lk2Var.f404134d = 400000;
                            lk2Var.C = -4758357817339078452L;
                            lk2Var.f404135e = i29 + 30000;
                            lk2Var.f404142o = true;
                            LinkedList linkedList = lk2Var.f404137g;
                            kr2 kr2Var = new kr2();
                            kr2Var.f403372d = 1;
                            kr2Var.f403385t = z16 ? 1 : 0;
                            kr2Var.f403376h = 1;
                            kr2Var.f403378m = str3.length() == 0 ? "anchorlive.more" : str3;
                            kr2Var.f403377i = str;
                            linkedList.add(kr2Var);
                            if (str3.length() > 0) {
                                LinkedList linkedList2 = lk2Var.f404137g;
                                kr2 kr2Var2 = new kr2();
                                i18 = 1;
                                kr2Var2.f403372d = 1;
                                kr2Var2.f403376h = 2;
                                kr2Var2.f403378m = "anchorlive.more";
                                kr2Var2.f403377i = str3;
                                linkedList2.add(kr2Var2);
                            } else {
                                i18 = 1;
                            }
                            LinkedList linkedList3 = lk2Var.f404137g;
                            kr2 kr2Var3 = new kr2();
                            kr2Var3.f403372d = i18;
                            kr2Var3.f403376h = 2;
                            kr2Var3.f403377i = "anchorlive.more";
                            linkedList3.add(kr2Var3);
                            lk2Var.f404138h = String.valueOf(str.hashCode());
                            z8.u0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var, "mockAnchorMore", null, true, null, 20, null);
                        }
                    }
                    i29 = i36;
                    i27 = 4;
                    i28 = 3600;
                    obj = null;
                }
                int i37 = 0;
                for (Object obj3 : list) {
                    int i38 = i37 + 1;
                    if (i37 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str4 = (String) obj3;
                    if (!kotlin.jvm.internal.o.b(str4, "anchorlive.bottom")) {
                        Object obj4 = null;
                        if (wk5.i0.x(str4, "anchorlive.bottom", false, 2, null)) {
                            Iterator it6 = list.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    next4 = null;
                                    break;
                                }
                                next4 = it6.next();
                                String str5 = (String) next4;
                                if (!kotlin.jvm.internal.o.b(str5, str4) && wk5.i0.x(str5, str4, false, 2, obj4)) {
                                    break;
                                } else {
                                    obj4 = null;
                                }
                            }
                            if (next4 == null) {
                                List listB02 = wk5.n0.b0(str4, new String[]{"."}, false, 0, 6, null);
                                String str6 = listB02.size() == 4 ? "anchorlive.bottom." + ((String) listB02.get(2)) : null;
                                lk2 lk2Var2 = new lk2();
                                lk2Var2.f404139i = 3600;
                                lk2Var2.f404134d = 400000;
                                lk2Var2.C = -4758357817339078452L;
                                lk2Var2.f404135e = i37 + 30000;
                                lk2Var2.f404142o = true;
                                LinkedList linkedList4 = lk2Var2.f404137g;
                                kr2 kr2Var4 = new kr2();
                                kr2Var4.f403372d = 1;
                                kr2Var4.f403385t = z16 ? 1 : 0;
                                kr2Var4.f403376h = 1;
                                kr2Var4.f403378m = str6;
                                kr2Var4.f403377i = str4;
                                linkedList4.add(kr2Var4);
                                if (!(str6 == null || str6.length() == 0)) {
                                    LinkedList linkedList5 = lk2Var2.f404137g;
                                    kr2 kr2Var5 = new kr2();
                                    kr2Var5.f403372d = 1;
                                    kr2Var5.f403376h = 2;
                                    kr2Var5.f403377i = str6;
                                    linkedList5.add(kr2Var5);
                                }
                                lk2Var2.f404138h = String.valueOf(str4.hashCode());
                                z8.u0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var2, "mockAnchorBottom", null, true, null, 20, null);
                            }
                        }
                    }
                    i37 = i38;
                }
                int i39 = 0;
                for (Object obj5 : list) {
                    int i46 = i39 + 1;
                    if (i39 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str7 = (String) obj5;
                    if (!kotlin.jvm.internal.o.b(str7, "startlive.more")) {
                        Object obj6 = null;
                        if (wk5.i0.x(str7, "startlive.more", false, 2, null)) {
                            Iterator it7 = list.iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it7.next();
                                String str8 = (String) next3;
                                if (!kotlin.jvm.internal.o.b(str8, str7) && wk5.i0.x(str8, str7, false, 2, obj6)) {
                                    break;
                                } else {
                                    obj6 = null;
                                }
                            }
                            if (next3 == null) {
                                List listB03 = wk5.n0.b0(str7, new String[]{"."}, false, 0, 6, null);
                                String str9 = listB03.size() == 4 ? "startlive.more." + ((String) listB03.get(2)) : "";
                                lk2 lk2Var3 = new lk2();
                                lk2Var3.f404139i = 3600;
                                lk2Var3.f404134d = 400000;
                                lk2Var3.C = -4758357817339078452L;
                                lk2Var3.f404135e = i39 + 30000;
                                lk2Var3.f404142o = true;
                                LinkedList linkedList6 = lk2Var3.f404137g;
                                kr2 kr2Var6 = new kr2();
                                kr2Var6.f403372d = 1;
                                kr2Var6.f403385t = z16 ? 1 : 0;
                                kr2Var6.f403376h = 1;
                                kr2Var6.f403378m = str9.length() == 0 ? "startlive.more" : str9;
                                kr2Var6.f403377i = str7;
                                linkedList6.add(kr2Var6);
                                if (str9.length() > 0) {
                                    LinkedList linkedList7 = lk2Var3.f404137g;
                                    kr2 kr2Var7 = new kr2();
                                    i17 = 1;
                                    kr2Var7.f403372d = 1;
                                    kr2Var7.f403376h = 2;
                                    kr2Var7.f403378m = "startlive.more";
                                    kr2Var7.f403377i = str9;
                                    linkedList7.add(kr2Var7);
                                } else {
                                    i17 = 1;
                                }
                                LinkedList linkedList8 = lk2Var3.f404137g;
                                kr2 kr2Var8 = new kr2();
                                kr2Var8.f403372d = i17;
                                kr2Var8.f403376h = 2;
                                kr2Var8.f403377i = "startlive.more";
                                linkedList8.add(kr2Var8);
                                lk2Var3.f404138h = String.valueOf(str7.hashCode());
                                z8.u0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var3, "mockStartLiveMore", null, true, null, 20, null);
                            }
                        }
                    }
                    i39 = i46;
                }
                int i47 = 0;
                for (Object obj7 : list) {
                    int i48 = i47 + 1;
                    if (i47 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str10 = (String) obj7;
                    if (!kotlin.jvm.internal.o.b(str10, "startlive.bottom")) {
                        Object obj8 = null;
                        if (wk5.i0.x(str10, "startlive.bottom", false, 2, null)) {
                            Iterator it8 = list.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it8.next();
                                String str11 = (String) next2;
                                if (!kotlin.jvm.internal.o.b(str11, str10) && wk5.i0.x(str11, str10, false, 2, obj8)) {
                                    break;
                                } else {
                                    obj8 = null;
                                }
                            }
                            if (next2 == null) {
                                List listB04 = wk5.n0.b0(str10, new String[]{"."}, false, 0, 6, null);
                                String str12 = listB04.size() == 4 ? "startlive.bottom." + ((String) listB04.get(2)) : null;
                                lk2 lk2Var4 = new lk2();
                                lk2Var4.f404139i = 3600;
                                lk2Var4.f404134d = 400000;
                                lk2Var4.C = -4758357817339078452L;
                                lk2Var4.f404135e = i47 + 30000;
                                lk2Var4.f404142o = true;
                                LinkedList linkedList9 = lk2Var4.f404137g;
                                kr2 kr2Var9 = new kr2();
                                kr2Var9.f403372d = 1;
                                kr2Var9.f403385t = z16 ? 1 : 0;
                                kr2Var9.f403376h = 1;
                                kr2Var9.f403378m = str12;
                                kr2Var9.f403377i = str10;
                                linkedList9.add(kr2Var9);
                                if (!(str12 == null || str12.length() == 0)) {
                                    LinkedList linkedList10 = lk2Var4.f404137g;
                                    kr2 kr2Var10 = new kr2();
                                    kr2Var10.f403372d = 1;
                                    kr2Var10.f403376h = 2;
                                    kr2Var10.f403377i = str12;
                                    linkedList10.add(kr2Var10);
                                }
                                lk2Var4.f404138h = String.valueOf(str10.hashCode());
                                z8.u0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var4, "mockStartLiveBottom", null, true, null, 20, null);
                            }
                        }
                    }
                    i47 = i48;
                }
                int i49 = 0;
                for (Object obj9 : list) {
                    int i56 = i49 + 1;
                    if (i49 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str13 = (String) obj9;
                    if (!kotlin.jvm.internal.o.b(str13, "assistant.more")) {
                        Object obj10 = null;
                        if (wk5.i0.x(str13, "assistant.more", false, 2, null)) {
                            Iterator it9 = list.iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it9.next();
                                String str14 = (String) next;
                                if (!kotlin.jvm.internal.o.b(str14, str13) && wk5.i0.x(str14, str13, false, 2, obj10)) {
                                    break;
                                } else {
                                    obj10 = null;
                                }
                            }
                            if (next == null) {
                                List listB05 = wk5.n0.b0(str13, new String[]{"."}, false, 0, 6, null);
                                String str15 = listB05.size() == 4 ? "assistant.more." + ((String) listB05.get(2)) : "";
                                lk2 lk2Var5 = new lk2();
                                lk2Var5.f404139i = 3600;
                                lk2Var5.f404134d = 400000;
                                lk2Var5.C = -4758357817339078452L;
                                lk2Var5.f404135e = i49 + 30000;
                                lk2Var5.f404142o = true;
                                LinkedList linkedList11 = lk2Var5.f404137g;
                                kr2 kr2Var11 = new kr2();
                                kr2Var11.f403372d = 1;
                                kr2Var11.f403385t = z16 ? 1 : 0;
                                kr2Var11.f403376h = 1;
                                kr2Var11.f403378m = str15.length() == 0 ? "assistant.more" : str15;
                                kr2Var11.f403377i = str13;
                                linkedList11.add(kr2Var11);
                                if (str15.length() > 0) {
                                    LinkedList linkedList12 = lk2Var5.f404137g;
                                    kr2 kr2Var12 = new kr2();
                                    i16 = 1;
                                    kr2Var12.f403372d = 1;
                                    kr2Var12.f403376h = 2;
                                    kr2Var12.f403378m = "assistant.more";
                                    kr2Var12.f403377i = str15;
                                    linkedList12.add(kr2Var12);
                                } else {
                                    i16 = 1;
                                }
                                LinkedList linkedList13 = lk2Var5.f404137g;
                                kr2 kr2Var13 = new kr2();
                                kr2Var13.f403372d = i16;
                                kr2Var13.f403376h = 2;
                                kr2Var13.f403377i = "assistant.more";
                                linkedList13.add(kr2Var13);
                                lk2Var5.f404138h = String.valueOf(str13.hashCode());
                                z8.u0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var5, "mockAssistantMore", null, true, null, 20, null);
                            }
                        }
                    }
                    i49 = i56;
                }
                lk2 lk2Var6 = new lk2();
                lk2Var6.f404139i = 3600;
                lk2Var6.f404134d = 400000;
                lk2Var6.C = -4758357817339078452L;
                lk2Var6.f404135e = 30001;
                lk2Var6.f404142o = true;
                LinkedList linkedList14 = lk2Var6.f404137g;
                kr2 kr2Var14 = new kr2();
                kr2Var14.f403372d = 1;
                kr2Var14.f403385t = z16 ? 1000 : 0;
                kr2Var14.f403376h = 1;
                kr2Var14.f403378m = "startlive.mode.audio";
                kr2Var14.f403377i = "startlive.mode.audio.ktv";
                linkedList14.add(kr2Var14);
                LinkedList linkedList15 = lk2Var6.f404137g;
                kr2 kr2Var15 = new kr2();
                kr2Var15.f403372d = 1;
                kr2Var15.f403376h = 2;
                kr2Var15.f403377i = "startlive.mode.audio";
                linkedList15.add(kr2Var15);
                lk2Var6.f404138h = String.valueOf(1501439274);
                z8.u0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var6, "appendRed", null, true, null, 20, null);
                return;
            }
            Object next6 = it.next();
            int i57 = i26 + 1;
            if (i26 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str16 = (String) next6;
            if (!kotlin.jvm.internal.o.b(str16, "audience.more") && wk5.i0.x(str16, "audience.more", false, 2, null)) {
                Iterator it10 = list.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        break;
                    }
                    Object next7 = it10.next();
                    String str17 = (String) next7;
                    if (!kotlin.jvm.internal.o.b(str17, str16) && wk5.i0.x(str17, str16, false, 2, null)) {
                        obj = next7;
                        break;
                    }
                }
                if (obj == null) {
                    List listB06 = wk5.n0.b0(str16, new String[]{"."}, false, 0, 6, null);
                    String str18 = listB06.size() == 4 ? "audience.more." + ((String) listB06.get(2)) : "";
                    lk2 lk2Var7 = new lk2();
                    lk2Var7.f404139i = 3600;
                    lk2Var7.f404134d = 400000;
                    lk2Var7.C = -4758357817339078452L;
                    lk2Var7.f404135e = i26 + 30000;
                    lk2Var7.f404142o = true;
                    LinkedList linkedList16 = lk2Var7.f404137g;
                    kr2 kr2Var16 = new kr2();
                    kr2Var16.f403372d = 1;
                    kr2Var16.f403376h = 1;
                    kr2Var16.f403385t = z16 ? 1 : 0;
                    kr2Var16.f403378m = str18.length() == 0 ? "audience.more" : str18;
                    kr2Var16.f403377i = str16;
                    linkedList16.add(kr2Var16);
                    if (str18.length() > 0) {
                        LinkedList linkedList17 = lk2Var7.f404137g;
                        kr2 kr2Var17 = new kr2();
                        i19 = 1;
                        kr2Var17.f403372d = 1;
                        kr2Var17.f403376h = 2;
                        kr2Var17.f403378m = "audience.more";
                        kr2Var17.f403377i = str18;
                        linkedList17.add(kr2Var17);
                    } else {
                        i19 = 1;
                    }
                    LinkedList linkedList18 = lk2Var7.f404137g;
                    kr2 kr2Var18 = new kr2();
                    kr2Var18.f403372d = i19;
                    kr2Var18.f403376h = 2;
                    kr2Var18.f403377i = "audience.more";
                    linkedList18.add(kr2Var18);
                    lk2Var7.f404138h = String.valueOf(str16.hashCode());
                    z8.u0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var7, "mockVisitor", null, true, null, 20, null);
                }
            }
            i26 = i57;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Jb(android.widget.TextView r7, android.widget.ImageView r8, t00.a r9, float r10) {
        /*
            r6 = this;
            if (r8 == 0) goto L8c
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L17
            java.lang.String r2 = r9.f360080a
            if (r2 == 0) goto L17
            int r2 = r2.length()
            if (r2 <= 0) goto L12
            r2 = r0
            goto L13
        L12:
            r2 = r1
        L13:
            if (r2 != r0) goto L17
            r2 = r0
            goto L18
        L17:
            r2 = r1
        L18:
            if (r2 == 0) goto L3d
            oe2.p1 r2 = oe2.p1.f319052a
            fj0.d r3 = r2.a()
            oe2.z3 r4 = new oe2.z3
            java.lang.String r9 = r9.f360080a
            com.tencent.mm.plugin.finder.storage.f40 r5 = com.tencent.mm.plugin.finder.storage.f40.f119622f
            r4.<init>(r9, r5)
            oe2.o1 r9 = oe2.o1.f319025d
            ij0.i r9 = r2.h(r9)
            gj0.c r9 = r3.b(r4, r9)
            r9.c(r8)
            r8.setVisibility(r1)
            Mb(r7, r10, r0)
            goto L8c
        L3d:
            if (r9 == 0) goto L46
            int r9 = r9.f360081b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L47
        L46:
            r9 = 0
        L47:
            if (r9 != 0) goto L4a
            goto L65
        L4a:
            int r2 = r9.intValue()
            if (r2 != r0) goto L65
            android.content.Context r9 = r8.getContext()
            r2 = 2131691003(0x7f0f05fb, float:1.9011066E38)
            android.graphics.drawable.Drawable r9 = is4.a.i(r9, r2)
            r8.setImageDrawable(r9)
            r8.setVisibility(r1)
            Mb(r7, r10, r0)
            goto L8c
        L65:
            if (r9 != 0) goto L68
            goto L84
        L68:
            int r9 = r9.intValue()
            r2 = 2
            if (r9 != r2) goto L84
            android.content.Context r9 = r8.getContext()
            r2 = 2131691002(0x7f0f05fa, float:1.9011064E38)
            android.graphics.drawable.Drawable r9 = is4.a.i(r9, r2)
            r8.setImageDrawable(r9)
            r8.setVisibility(r1)
            Mb(r7, r10, r0)
            goto L8c
        L84:
            r9 = 8
            r8.setVisibility(r9)
            Mb(r7, r10, r1)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.Jb(android.widget.TextView, android.widget.ImageView, t00.a, float):void");
    }

    public String Jc(long j16) {
        String str = (String) this.f63099q.get(Long.valueOf(j16));
        return str == null ? "" : str;
    }

    public final rf2.e Jd() {
        return (rf2.e) ((oh5.n) this.E).getValue();
    }

    public boolean Je(jp1 jp1Var, String sceneTag) {
        kotlin.jvm.internal.o.g(sceneTag, "sceneTag");
        boolean zY = ah0.v.y(jp1Var != null ? jp1Var.getInteger(37) : 0, 524288);
        boolean zZd = Zd(jp1Var);
        StringBuilder sb6 = new StringBuilder("feedSwitch scene=");
        sb6.append(sceneTag);
        sb6.append(", flag=");
        sb6.append(jp1Var != null ? Integer.valueOf(jp1Var.getInteger(37)) : null);
        sb6.append(", pay=");
        sb6.append(zZd);
        sb6.append(", type=");
        sb6.append(zY);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        return zY && !zZd;
    }

    public final String Kd(oh5.o oVar) {
        String string;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(oVar != null ? (Integer) oVar.f319915d : null);
        sb6.append(' ');
        sb6.append(oVar != null ? (Long) oVar.f319916e : null);
        sb6.append(' ');
        qd2.a aVar = qd2.a.f335566a;
        a21 a21Var = oVar != null ? (a21) oVar.f319917f : null;
        if (a21Var == null) {
            string = "";
        } else {
            StringBuilder sb7 = new StringBuilder("liveId:");
            jp1 jp1Var = (jp1) a21Var.getCustom(1);
            sb7.append(ah0.v.t(jp1Var != null ? jp1Var.getLong(0) : 0L));
            sb7.append(" refreshInterval:");
            sb7.append(a21Var.getInteger(3));
            sb7.append(" replay_status:");
            jp1 jp1Var2 = (jp1) a21Var.getCustom(1);
            sb7.append(jp1Var2 != null ? Integer.valueOf(jp1Var2.getInteger(31)) : null);
            sb7.append(' ');
            jp1 jp1Var3 = (jp1) a21Var.getCustom(1);
            sb7.append(aVar.l(jp1Var3 != null ? (ay1) jp1Var3.getCustom(28) : null));
            string = sb7.toString();
        }
        sb6.append(string);
        return sb6.toString();
    }

    public void Ke(int i16) {
        ze zeVar;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore == null || (zeVar = (ze) liveRoomControllerStore.controller(ze.class)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(zeVar.f432336m, "notifyWebviewStatus cur status:" + i16 + ",last status:" + zeVar.f432342s, null);
        if (i16 == 1) {
            kc kcVar = zeVar.f208501e;
            k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
            if (k0Var != null) {
                k0Var.disableRatation();
            }
        } else if (i16 == 2 && zeVar.f432342s == 1) {
            kc kcVar2 = zeVar.f208501e;
            k0Var = kcVar2 instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar2 : null;
            if (k0Var != null) {
                k0Var.enableRotation();
            }
        }
        zeVar.f432342s = i16;
    }

    public final String Ld(View view, s12 s12Var) {
        String string;
        String string2 = null;
        if (s12Var != null) {
            string = ah0.v.y(s12Var.getInteger(38), 1048576) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egz) : ah0.v.y(s12Var.getInteger(38), 2097152) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lvm) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_4);
        } else {
            string = null;
        }
        if (string == null) {
            if (view instanceof FinderLiveOnliveWidget) {
                string2 = ((FinderLiveOnliveWidget) view).getF123420x();
            } else if (view instanceof TextView) {
                string2 = ((TextView) view).getText().toString();
            }
            string = string2 == null || string2.length() == 0 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_4) : string2;
            kotlin.jvm.internal.o.d(string);
        }
        return string;
    }

    public Rect Mc() {
        vf vfVar;
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var == null || (vfVar = (vf) k0Var.getPlugin(vf.class)) == null || !vfVar.B1().isShown()) {
            return null;
        }
        Rect rect = vfVar.Y;
        if (rect != null) {
            return rect;
        }
        int[] iArrS = ah0.v.s(vfVar.B1());
        int i16 = iArrS[0];
        Rect rect2 = new Rect(i16, iArrS[1], vfVar.B1().getWidth() + i16, iArrS[1] + vfVar.B1().getHeight());
        Rect rect3 = new Rect(rect2.left, rect2.top - vfVar.C1(), rect2.right - ((Number) ((oh5.n) vfVar.f108697x0).getValue()).intValue(), rect2.bottom + vfVar.C1());
        vfVar.Y = rect3;
        return rect3;
    }

    public String Md() {
        lf0.g gVar = new lf0.g();
        ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        gVar.o("t2_switch", v52.p3.f378610a.f() ? 1 : 0);
        gVar.o("new_square_switch", je() ? 1 : 0);
        gVar.o("reddot_switch", ke() ? 1 : 0);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Me(org.json.JSONObject r26, boolean r27, v52.b5 r28, v52.b5 r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.Me(org.json.JSONObject, boolean, v52.b5, v52.b5, java.lang.String):void");
    }

    public void Na(Context context, String extInfo, int i16) {
        k52 k52Var;
        yc2.n3 n3Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        Intent intent = new Intent();
        md2.k4 k4Var = md2.k4.f304092a;
        if ((extInfo.length() > 0 ? extInfo : null) != null) {
            lf0.g gVar = new lf0.g(extInfo);
            k52Var = new k52();
            lf0.g gVarB = gVar.b("tag");
            kotlin.jvm.internal.o.d(gVarB);
            md2.k4.H2(gVarB, k52Var);
            lf0.g gVarB2 = gVarB.b("sub_tag");
            k52Var.set(3, new k52());
            kotlin.jvm.internal.o.d(gVarB2);
            md2.k4.H2(gVarB2, (k52) k52Var.getCustom(3));
        } else {
            k52Var = null;
        }
        if (k52Var != null) {
            intent.putExtra("KEY_TAG_INFO", k52Var.toByteArray());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "createFinderLive sourceScene:" + i16 + ", extInfo:" + extInfo, null);
        yc2.n3[] n3VarArrValues = yc2.n3.values();
        int length = n3VarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                n3Var = null;
                break;
            }
            n3Var = n3VarArrValues[i17];
            if (n3Var.f434171d == i16) {
                break;
            } else {
                i17++;
            }
        }
        if (n3Var != null) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Kd(n3Var);
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa.t5((pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
        intent.setClass(context, FinderLivePostPendingUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "createFinderLive", "(Landroid/content/Context;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "createFinderLive", "(Landroid/content/Context;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public byte[] Nc() {
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            return ((zd2.x0) eVar.a(zd2.x0.class)).f444314n;
        }
        return null;
    }

    public List Oe(View view, List info, int[] spanFilter, int i16, int i17) {
        ud2.i2 i2Var;
        ud2.g2 g2Var;
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(spanFilter, "spanFilter");
        ud2.c1 c1Var = ud2.c1.f372194a;
        ud2.g2.f372230e.getClass();
        ud2.g2[] g2VarArr = ud2.g2.f372231f;
        int length = g2VarArr.length;
        int i18 = 0;
        while (true) {
            i2Var = null;
            if (i18 >= length) {
                g2Var = null;
                break;
            }
            g2Var = g2VarArr[i18];
            if (g2Var.f372237d == i16) {
                break;
            }
            i18++;
        }
        ud2.g2 g2Var2 = g2Var == null ? ud2.g2.f372233h : g2Var;
        ud2.i2.f372282e.getClass();
        ud2.i2[] i2VarArr = ud2.i2.f372283f;
        int length2 = i2VarArr.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length2) {
                break;
            }
            ud2.i2 i2Var2 = i2VarArr[i19];
            if (i2Var2.f372287d == i17) {
                i2Var = i2Var2;
                break;
            }
            i19++;
        }
        return ud2.c1.q(c1Var, info, spanFilter, g2Var2, i2Var == null ? ud2.i2.f372284g : i2Var, 0, view, null, 0, 0, null, null, 2000, null);
    }

    public void Pa(Context context, String str) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LUCKY_MONEY_GUIDE_INT_SYNC;
        if (!kotlin.jvm.internal.o.b(r2VarD.m(y2Var, 0), 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "createLuckyMoneyLiveImpl", null);
            Intent intent = new Intent();
            intent.putExtra("KEY_LUCKY_MONEY_CHAT_ROOM_USERNAME", str == null ? "" : str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str != null ? str : "");
            intent.putExtra("KEY_WHITE_ROOM_LIST", arrayList);
            intent.putExtra("KEY_WHITE_LIST_MODE", 2);
            intent.putExtra("ENTER_SCENE", 1);
            Intent intent2 = context instanceof Activity ? null : intent;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pa.t5((pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
            intent.setClass(context, FinderLivePostPendingUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "createLuckyMoneyLiveImpl", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "createLuckyMoneyLiveImpl", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22385, 3, Long.valueOf(System.currentTimeMillis()));
        Intent intent3 = new Intent();
        String string = rg0.j1.u().d().l(274436, "").toString();
        if (x8.K0(string)) {
            string = com.tencent.mm.sdk.platformtools.k2.e();
        }
        if (!x8.K0(string) && !x8.w0(string)) {
            string = "";
        }
        Object[] objArr = new Object[3];
        objArr[0] = URLEncoder.encode(str != null ? str : "");
        objArr[1] = com.tencent.mm.sdk.platformtools.k2.d();
        objArr[2] = string;
        String string2 = context.getString(R.string.ea2, objArr);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        Charset charset = wk5.c.f393260a;
        byte[] bytes = string2.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(bytes, 0);
        kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "WILCOME_URL:".concat(new String(bArrEncode, charset)), null);
        intent3.putExtra("rawUrl", string2);
        intent3.putExtra("showShare", false);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent3, null);
        rg0.j1.u().d().x(y2Var, 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "createLuckyMoneyLive show guide", null);
    }

    public void Qb(ImageView imageView, String str, float f16, di5.l lVar) {
        if (imageView == null) {
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        if (str == null || str.length() == 0) {
            if (lVar != null) {
                lVar.invoke(null);
            }
            imageView.setVisibility(8);
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new oe2.z3(str, f40.f119621e), p1Var.h(oe2.o1.f319037s));
            m3 m3Var = new m3(imageView, lVar);
            cVarB.getClass();
            cVarB.f247285d = m3Var;
            cVarB.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Qd(Activity context, di5.a finishCallback, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finishCallback, "finishCallback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#goToAnchorLiveDirect", null);
        kotlinx.coroutines.l.d(new n82.b((androidx.lifecycle.y) context, "goToAnchorLiveDirect"), null, null, new x3(new kd2.g0((MMFragmentActivity) context, 0, 0L, 6, null), context, z16, finishCallback, null), 3, null);
    }

    public void Qe(TextView text, List list, List list2, String str, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(str, "str");
        uk2.i3 i3Var = uk2.i3.f373753a;
        if (list == null || list.isEmpty()) {
            text.setText(str);
            return;
        }
        LinkedList linkedList = new LinkedList();
        if ((list2 != null ? list2.size() : 0) == 0) {
            return;
        }
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            float fFloatValue = list2 != null ? ((Number) list2.get(i17)).floatValue() : 1.0f;
            int i19 = (int) (i16 * ((fFloatValue > 0.0f ? 1 : (fFloatValue == 0.0f ? 0 : -1)) == 0 ? 1.0f : fFloatValue));
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(Integer.valueOf(i19));
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/ShoppingUtil", "preInsertImageSpanToText", "(Landroid/widget/TextView;Ljava/util/List;Ljava/util/List;Ljava/lang/String;IZ)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/shopping/ShoppingUtil", "preInsertImageSpanToText", "(Landroid/widget/TextView;Ljava/util/List;Ljava/util/List;Ljava/lang/String;IZ)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.eraseColor(text.getContext().getResources().getColor(R.color.BW_0_Alpha_0_0_3));
            uk2.i3 i3Var2 = uk2.i3.f373753a;
            Context context = text.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            linkedList.add(i3Var2.l(context, bitmapCreateBitmap, i16));
            if (z16) {
                ud2.c1 c1Var = ud2.c1.f372194a;
                linkedList.addLast((ImageSpan) ((oh5.n) ud2.c1.f372217x).getValue());
            }
            i17 = i18;
        }
        ud2.c1 c1Var2 = ud2.c1.f372194a;
        Context context2 = text.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        text.setText(c1Var2.p(context2, str, linkedList, true));
    }

    public com.tencent.mm.modelbase.i Ra(String userName, String noticeId, int i16, al2 al2Var, int i17) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        return ((f12.a1) ((qa) bv4.n0.c(qa.class))).sa(userName, noticeId, i16, al2Var, i17);
    }

    public Intent Rb(Intent intent, i8 msgInfo, o15 o15Var) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        p9 p9Var = q9.f110896h;
        long jP0 = msgInfo.P0();
        String strC = zu4.o.c(msgInfo);
        String strB = zu4.o.b(msgInfo);
        long createTime = msgInfo.getCreateTime();
        ad0 ad0Var = new ad0();
        ad0Var.set(2, ah0.v.t(jP0));
        ad0Var.set(0, strC);
        ad0Var.set(1, strB);
        ad0Var.set(3, Long.valueOf(createTime / 1000));
        String strEncodeToString = Base64.encodeToString(ad0Var.toByteArray(), 2);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        if (intent == null) {
            intent = new Intent();
        }
        p9Var.a(intent, strEncodeToString, o15Var);
        return intent;
    }

    public void Rd(ImageView imageView, TextView nickname, ImageView author) {
        FinderAuthInfo finderAuthInfo;
        mj mjVarA;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(author, "author");
        b32.g gVar = b32.h.f11556a;
        Context context = nickname.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b32.s1 s1VarB = gVar.b(np2.c.e(context));
        if (imageView != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : null;
            boolean z16 = x8.f182599a;
            if (avatarUrl == null) {
                avatarUrl = "";
            }
            dVarA.c(new oe2.w(avatarUrl, f40.X), imageView, p1Var.h(oe2.o1.f319029h));
        }
        h12.f fVar = h12.f.f257991a;
        Context context2 = nickname.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, nickname, 14.0f, 0.0f, 8, null);
        nickname.setText(s1VarB != null ? s1VarB.G0() : null);
        oj.o0(nickname.getPaint(), 0.8f);
        if (s1VarB != null && (mjVarA = b32.d.a(s1VarB, false)) != null && (finderAuthInfoE = b32.d.e(mjVarA)) != null) {
            finderAuthInfo = finderAuthInfoE;
        } else if (s1VarB != null) {
            FinderAuthInfo finderAuthInfoE = s1VarB.field_authInfo;
            finderAuthInfo = finderAuthInfoE;
        } else {
            finderAuthInfo = null;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        la.a(b32.g1.f11555a, author, finderAuthInfo, 0, 4, null);
    }

    public void Re(long j16, String url) throws JSONException {
        kotlin.jvm.internal.o.g(url, "url");
        this.f63099q.put(Long.valueOf(j16), url);
        Stack stack = this.f63100r;
        try {
            if (stack.size() > 10) {
                ph5.h0.B(stack);
            }
            stack.add(new oh5.l(Long.valueOf(j16), url));
            JSONObject jSONObject = new JSONObject();
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                jSONObject.put(String.valueOf(((Number) lVar.f319907d).longValue()), lVar.f319908e);
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COVER_URL_CACHE_STRING_SYNC, jSONObject.toString());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "putCoverUrl " + e16, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0526 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0527  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Sa(android.content.Context r20, wq4.d24 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.Sa(android.content.Context, wq4.d24, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void Ta(Intent intent, Context context, long j16, Long l16, String nonceId, String str, String contextId, String str2, String str3) {
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        if (context == null || l16 == null) {
            return;
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(contextId);
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).qc(intent, context, j16, l16.longValue(), nonceId, str, contextId, str2, str3);
    }

    public void Te(long j16) {
        this.f63096n.post(new m4(j16, this));
    }

    public final y52.b Vc() {
        return (dd2.c) this.C.getValue();
    }

    public final dd2.g Wc() {
        return (dd2.g) this.f63101s.getValue();
    }

    public void Wd(String tag, Context context, ViewGroup promoteGroup, String desc, float f16, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        kotlin.jvm.internal.o.g(desc, "desc");
        uk2.i3 i3Var = uk2.i3.f373753a;
        com.tencent.mm.sdk.platformtools.m2.j(tag, "addGuarentee ".concat(desc), null);
        if (desc.length() == 0) {
            return;
        }
        TextView textView = new TextView(context);
        if (z16) {
            textView.setBackgroundResource(R.drawable.a8f);
        } else {
            textView.setBackgroundResource(R.drawable.a8g);
        }
        textView.setTextColor(is4.a.d(context, R.color.qn));
        textView.setText(desc);
        textView.setTextSize(1, f16);
        textView.setPadding(i16, textView.getPaddingTop(), i16, textView.getPaddingBottom());
        textView.setGravity(17);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, i17, 0);
        promoteGroup.addView(textView, layoutParams);
    }

    public boolean Xd() {
        return nc.f334681a.x();
    }

    public Intent Xe(Intent intent, String str, long j16) {
        if (intent == null) {
            intent = new Intent();
        }
        o15 o15Var = new o15();
        byte[] byteArrayExtra = intent.getByteArrayExtra("FINDER_PRODUCT_TRACE_EXTRA_INFO");
        String str2 = "";
        if (byteArrayExtra == null) {
            o15Var = null;
        } else {
            try {
                o15Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (o15Var != null && kotlin.jvm.internal.o.b(o15Var.getString(2), str)) {
            o15Var.set(1, Long.valueOf(j16));
            intent.putExtra("FINDER_PRODUCT_TRACE_EXTRA_INFO", o15Var.toByteArray());
        }
        StringBuilder sb6 = new StringBuilder("replaceTraceInfoToIntent traceExtraInfo:");
        if (o15Var != null) {
            str2 = "feedId:" + ah0.v.t(o15Var.getLong(0)) + ", liveId:" + ah0.v.t(o15Var.getLong(1));
        }
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", sb6.toString(), null);
        return intent;
    }

    public void Ye(Context context, String jsonStr, pp2.m4 didOpenCallback, pp2.m4 failCallback, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        kotlin.jvm.internal.o.g(didOpenCallback, "didOpenCallback");
        kotlin.jvm.internal.o.g(failCallback, "failCallback");
        Intent intent = new Intent();
        md mdVar = md.f101499a;
        md.f101500b = new p4(didOpenCallback);
        md.f101501c = new q4(failCallback);
        intent.addFlags(268435456);
        intent.putExtra("finder_jump_data", jsonStr);
        intent.putExtra("finder_jump_type", 1);
        intent.putExtra("is_from_app_brand", z16);
        intent.setClass(context, FinderH5JumpEmptyUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "reserveChannelsConcert", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/plugin/findersdk/api/ICallback;Lcom/tencent/mm/plugin/findersdk/api/ICallback;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "reserveChannelsConcert", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/plugin/findersdk/api/ICallback;Lcom/tencent/mm/plugin/findersdk/api/ICallback;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public Intent Zb(Intent intent, String str, o15 o15Var) {
        p9 p9Var = q9.f110896h;
        if (intent == null) {
            intent = new Intent();
        }
        p9Var.a(intent, str, o15Var);
        return intent;
    }

    public boolean Zd(jp1 jp1Var) {
        ay1 ay1Var;
        int i16 = xb5.g.f422276a;
        int integer = (jp1Var == null || (ay1Var = (ay1) jp1Var.getCustom(28)) == null) ? 0 : ay1Var.getInteger(0);
        return integer == 2 || integer == 8 || integer == 16;
    }

    public void Ze() {
        jp1 jp1Var;
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        ka kaVar = feedUpdateEvent.f51600g;
        if (kaVar != null) {
            zd2.x0 x0Var = (zd2.x0) nc.f334681a.i(zd2.x0.class);
            kaVar.f213389a = ((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0))).longValue();
        }
        if (kaVar != null) {
            kaVar.f213390b = 14;
        }
        feedUpdateEvent.e();
    }

    public boolean ae(jp1 jp1Var) {
        return (jp1Var != null && jp1Var.getInteger(2) == 1) && Zd(jp1Var);
    }

    public void cb(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).getClass();
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.L).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveGiftPkgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveGiftPkgUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void cf(jp1 jp1Var, boolean z16) {
        long j16 = jp1Var != null ? jp1Var.getLong(0) : 0L;
        if (jp1Var != null) {
            ConcurrentHashMap concurrentHashMap = this.f63092g;
            if (concurrentHashMap.get(Long.valueOf(j16)) == null || z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "saveLiveInfo liveId:" + j16 + ",forceReplace:" + z16 + '!', null);
                Long lValueOf = Long.valueOf(j16);
                Integer numValueOf = Integer.valueOf(jp1Var.getInteger(2));
                Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
                a21 a21Var = new a21();
                a21Var.set(1, jp1Var);
                concurrentHashMap.put(lValueOf, new oh5.o(numValueOf, lValueOf2, a21Var));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveFeatureService", "saveLiveInfo fail,liveId:" + j16 + ",forceReplace:" + z16 + '!', null);
    }

    public final dd2.l dd() {
        return (dd2.l) ((oh5.n) this.f63105w).getValue();
    }

    public boolean de() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.f420526p3).getValue()).p()).intValue() == 1;
    }

    public void df(View view, boolean z16, int i16, s12 s12Var) {
        String string;
        if (z16) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dcj);
        } else if (i16 == 2) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d9p);
        } else if (i16 == 4) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_0);
        } else if (i16 != 6) {
            string = ah0.v.y(s12Var != null ? s12Var.getInteger(38) : 0, 1048576) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egz) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_4);
        } else {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_1);
        }
        kotlin.jvm.internal.o.d(string);
        if (view instanceof FinderLiveOnliveWidget) {
            ((FinderLiveOnliveWidget) view).setText(string);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(string);
        }
    }

    public void ef(View view, xb5.n cardStatus, boolean z16, s12 s12Var) {
        String string;
        String string2;
        Long lH;
        kotlin.jvm.internal.o.g(cardStatus, "cardStatus");
        oh5.l lVarYc = yc((s12Var == null || (string2 = s12Var.getString(0)) == null || (lH = wk5.h0.h(string2)) == null) ? 0L : lH.longValue());
        Integer num = lVarYc != null ? (Integer) lVarYc.f319907d : null;
        int iOrdinal = cardStatus.ordinal();
        if (iOrdinal == 0) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d9p);
        } else if (iOrdinal == 1) {
            string = ah0.v.y(num != null ? num.intValue() : 0, 2) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mna) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_1);
        } else if (iOrdinal == 2) {
            string = z16 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d9z) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d9y);
        } else if (iOrdinal == 3) {
            string = Ld(view, s12Var);
        } else if (iOrdinal == 4) {
            string = ah0.v.y(num != null ? num.intValue() : 0, 4) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mio) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dcj);
        } else {
            if (iOrdinal != 5) {
                throw new oh5.j();
            }
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mm2);
        }
        kotlin.jvm.internal.o.d(string);
        if (view instanceof FinderLiveOnliveWidget) {
            ((FinderLiveOnliveWidget) view).setText(string);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ga(org.json.JSONObject r37, java.lang.String r38, android.content.Context r39, pp2.m4 r40, pp2.m4 r41) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.ga(org.json.JSONObject, java.lang.String, android.content.Context, pp2.m4, pp2.m4):void");
    }

    public j11.w0 gc(String str, j11.w0 bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        j11.p0 p0Var = bundle.f275965i;
        ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
        if (geVar == null) {
            geVar = new ge();
        }
        geVar.f334413u = str == null ? "" : str;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", "fillTraceInfoToWeApp lastGMsgId:" + str + ", ", null);
        bundle.f275965i = geVar;
        return bundle;
    }

    public final boolean ge(oh5.o oVar, long j16) {
        boolean z16 = System.currentTimeMillis() - (oVar != null ? ((Number) oVar.f319916e).longValue() : 0L) < j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "isLiveInfoOnTime:" + z16 + " status:" + Kd(oVar) + ",refreshDuration:" + j16 + ",thread:" + Thread.currentThread(), null);
        return z16;
    }

    public void gf(View view, boolean z16, int i16, s12 s12Var) {
        String string = z16 ? i16 == 3 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d9y) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dcj) : i16 != 2 ? (i16 == 4 || i16 == 6) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_1) : Ld(view, s12Var) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d9p);
        kotlin.jvm.internal.o.d(string);
        if (view instanceof FinderLiveOnliveWidget) {
            ((FinderLiveOnliveWidget) view).setText(string);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(string);
        }
    }

    public void hb(Context context, String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.o.g(context, "context");
        na naVar = (na) bv4.n0.c(na.class);
        if (str4 == null) {
            str4 = "";
        }
        long jY = ah0.v.Y(str4);
        if (str5 == null) {
            str5 = "";
        }
        long jY2 = ah0.v.Y(str5);
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        Intent intent = new Intent();
        boolean z16 = context instanceof Activity;
        intent.addFlags(268435456);
        if (str == null) {
            str = "";
        }
        intent.putExtra("key_anchor_finder_username", str);
        if (str2 == null) {
            str2 = "";
        }
        intent.putExtra("key_anchor_finder_nickname", str2);
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("key_anchor_finder_avatar", str3);
        intent.putExtra("key_anchor_finder_object_id", jY);
        intent.putExtra("key_anchor_finder_live_id", jY2);
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Te(jY2);
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.f446738s).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveInvitedUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveInvitedUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void hc(java.lang.String r10, java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.hc(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public String ic(long j16, String str, String str2, long j17) {
        ad0 ad0Var = new ad0();
        ad0Var.set(2, ah0.v.t(j16));
        ad0Var.set(0, str);
        ad0Var.set(1, str2);
        ad0Var.set(3, Long.valueOf(j17 / 1000));
        String strEncodeToString = Base64.encodeToString(ad0Var.toByteArray(), 2);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public void jd(String str, String str2, int i16, di5.q callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        pa paVar = (pa) bv4.n0.c(pa.class);
        String str3 = str == null ? "" : str;
        kotlin.jvm.internal.o.d(paVar);
        pa.c3(paVar, 0L, str2, i16, 2, "", true, null, null, 0L, null, false, false, str3, null, 0, null, 53184, null).j().K(new r3(callback));
    }

    public boolean je() {
        nl nlVar = nl.f420402a;
        return ((Number) nl.f420478j3.p()).intValue() == 1;
    }

    public boolean ke() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.f420502m3).getValue()).p()).intValue() == 1;
    }

    public void lb(Context context, String str, String str2, Integer num, List list, List list2, jp1 jp1Var, String str3, byte[] bArr) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(context, "context");
        cj1 cj1Var = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                String str4 = (String) obj;
                if (!(str4 == null || str4.length() == 0)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strLc = ((num != null && num.intValue() == 4) || (num != null && num.intValue() == 12) || ((num != null && num.intValue() == 13) || (num != null && num.intValue() == 14))) ? ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(27, 2, 65) : ((num != null && num.intValue() == 18) || (num != null && num.intValue() == 19) || (num != null && num.intValue() == 21)) ? ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(52, 2, 65) : ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(26, 2, 65);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "enterFinderLiveUIByBiz dataBuffer:" + bArr, null);
        cj1 cj1Var2 = new cj1();
        if (bArr != null) {
            try {
                cj1Var2.parseFrom(bArr);
                cj1Var = cj1Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (cj1Var != null) {
            c(num, arrayList, str, str2, str3, this, zf(cj1Var), strLc, jElapsedRealtime);
            return;
        }
        qp2.q qVar = new qp2.q();
        qVar.f338767a = new WeakReference(context);
        if (context instanceof Activity) {
            qVar.b();
        }
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa.c3((pa) mVarC, 0L, "", 65, 2, "", true, null, null, 0L, null, false, false, str == null ? "" : str, null, 0, null, 53184, null).j().K(new d3(qVar, str3, strLc, num, this, context, jElapsedRealtime, arrayList, str, str2));
    }

    public String lc(String snsId, long j16) {
        kotlin.jvm.internal.o.g(snsId, "snsId");
        ad0 ad0Var = new ad0();
        ad0Var.set(4, snsId);
        ad0Var.set(3, Long.valueOf(j16));
        String strEncodeToString = Base64.encodeToString(ad0Var.toByteArray(), 2);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final y52.i ld() {
        return (dd2.w) this.f63108z.getValue();
    }

    public boolean le() {
        String strAa = ((wm4.v2) ((lc0.s) bv4.n0.c(lc0.s.class))).aa(lc0.u.f297412g, "AttackGift");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#isPkAttackGiftEnable cfgValue=" + strAa, null);
        if (!(strAa == null || strAa.length() == 0)) {
            if (x8.B1(strAa) == 1.0f) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ma(com.tencent.mm.protocal.protobuf.FinderObject r41, android.content.Context r42, org.json.JSONObject r43, java.lang.String r44) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.ma(com.tencent.mm.protocal.protobuf.FinderObject, android.content.Context, org.json.JSONObject, java.lang.String):void");
    }

    public jp1 mc(long j16) {
        a21 a21Var;
        a21 a21Var2;
        oh5.o oVar = (oh5.o) this.f63092g.get(Long.valueOf(j16));
        StringBuilder sb6 = new StringBuilder("getCacheLiveInfo liveId:");
        sb6.append(j16);
        sb6.append(",liveInfo:");
        sb6.append((oVar == null || (a21Var2 = (a21) oVar.f319917f) == null) ? null : (jp1) a21Var2.getCustom(1));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        if (oVar == null || (a21Var = (a21) oVar.f319917f) == null) {
            return null;
        }
        return (jp1) a21Var.getCustom(1);
    }

    public boolean mf(MotionEvent motionEvent, ViewGroup viewGroup) {
        Rect rectMc;
        ViewGroup viewGroup2 = viewGroup != null ? (ViewGroup) viewGroup.findViewById(R.id.fq1) : null;
        if (viewGroup2 == null) {
            return false;
        }
        nc ncVar = nc.f334681a;
        if (!kotlin.jvm.internal.o.b(viewGroup2, nc.f334687d) || (rectMc = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Mc()) == null) {
            return false;
        }
        return rectMc.contains(motionEvent != null ? (int) motionEvent.getX() : 0, motionEvent != null ? (int) motionEvent.getY() : 0);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        ((rd5.t0) rd5.t0.f344539d).h(qb2.md.f334648d, "Finder.LiveExceptionMonitor");
        if (this.f63098p == null) {
            this.f63098p = new s1();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(this.f63098p, intentFilter);
        ((l44.a0) bv4.n0.c(l44.a0.class)).Vb(9, new ed2.c());
        ((l44.a0) bv4.n0.c(l44.a0.class)).V2(9, new ed2.d());
        ah0.v.J(null, j4.f62929d);
        String string = com.tencent.mm.sdk.platformtools.r4.G().getString("FinderLiveHandOffUtil_current", null);
        boolean z16 = true;
        if (string != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveHandOffUtil", "delete not deleted HandOffKey ".concat(string), null);
                ((mx2.i) bv4.n0.c(mx2.i.class)).O7(string);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveHandOffUtil", "save currentHandOffKey null", null);
                com.tencent.mm.sdk.platformtools.r4.G().remove("FinderLiveHandOffUtil_current");
            }
        }
        boolean z17 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_LIVE_DEBUG_VIEW_INT_SYNC, 0) == 1;
        lz.h hVar = (lz.h) bv4.n0.c(lz.h.class);
        k4 k4Var = new k4(z17);
        ((kz.a) hVar).getClass();
        com.tencent.mm.plugin.expansions.i0.c(k4Var);
        try {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COVER_URL_CACHE_STRING_SYNC, "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            String str = (String) objM;
            if (str.length() <= 0) {
                z16 = false;
            }
            if (z16) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                kotlin.jvm.internal.o.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    long jB = d8.b(next);
                    String strOptString = jSONObject.optString(next, "");
                    this.f63100r.add(new oh5.l(Long.valueOf(jB), strOptString));
                    this.f63099q.put(Long.valueOf(jB), strOptString);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "onAccountInitialized " + e16, null);
        }
        rf2.e eVarJd = Jd();
        eVarJd.getClass();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SHOP_MSG_DB_CHECK_LAST_TIME_INT_SYNC;
        int iR = r2VarD.r(y2Var, 0);
        int iE = nt0.kc.e();
        int i16 = iE - eVarJd.f344924f;
        int i17 = i16 >= 0 ? i16 : 0;
        String str2 = eVarJd.f344920b;
        if (iR < i17) {
            rg0.j1.u().d().x(y2Var, Integer.valueOf(iE));
            int i18 = iE - eVarJd.f344923e;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[deleteExpiredData] current = " + iE + ", expiredTime = " + i18, null);
            try {
                Table table = eVarJd.f344922d;
                if (table == null) {
                    kotlin.jvm.internal.o.o("msgTable");
                    throw null;
                }
                table.deleteObjects(cj0.a.f23956k.lt(i18));
                Table table2 = eVarJd.f344921c;
                if (table2 == null) {
                    kotlin.jvm.internal.o.o("sessionTable");
                    throw null;
                }
                table2.deleteObjects(cj0.b.f23966h.lt(i18));
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "[deleteExpiredData] e:" + e17.getMessage(), null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[deleteExpiredData] return, time=" + iE + ", lastCleanTime=" + iR, null);
        }
        if (md2.j4.f304079a.E()) {
            oh5.g gVar = nd2.j3.f310188a;
            ((LiveConfigDebug$configEventListener$2$1) ((oh5.n) nd2.j3.f310188a).getValue()).alive();
        }
    }

    @Override // gu4.k0, bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.finder.feed.model.j1.f102217b;
        synchronized (concurrentHashMap) {
            concurrentHashMap.clear();
        }
        s1 s1Var = this.f63098p;
        if (s1Var != null) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(s1Var);
        }
        this.f63098p = null;
        if (md2.j4.f304079a.E()) {
            oh5.g gVar = nd2.j3.f310188a;
            ((LiveConfigDebug$configEventListener$2$1) ((oh5.n) nd2.j3.f310188a).getValue()).dead();
        }
    }

    @Override // gu4.k0, bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        aa();
    }

    public boolean pe(s12 shareObject) {
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        return ((v52.y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ma(shareObject);
    }

    public a21 qc(long j16) {
        oh5.o oVar = (oh5.o) this.f63092g.get(Long.valueOf(j16));
        StringBuilder sb6 = new StringBuilder("getCacheLiveInfoResp: liveId=");
        sb6.append(j16);
        sb6.append(", liveInfoResp:");
        sb6.append(oVar != null ? (a21) oVar.f319917f : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        if (oVar != null) {
            return (a21) oVar.f319917f;
        }
        return null;
    }

    public Object rd(Context context, String str, boolean z16, Continuation continuation) {
        i62.v vVar;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        if (z16) {
            vVar = new i62.v(str, 0, false, null, false, null, 60, null);
            vVar.q(context, context.getResources().getString(R.string.f9y), 100L);
        } else {
            vVar = new i62.v(str, 0, false, null, false, null, 60, null);
        }
        vVar.j().K(new s3(rVar, this, str));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public void rf(String str, String str2, boolean z16) {
        a8 a8Var = a8.f96521a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThirdPartyGameLiveUtil", "dealShare, appid:" + str + ", extInfo:" + str2, null);
        if (str2 == null || x8.K0(str2) || str == null || x8.K0(str)) {
            if (str == null) {
                str = "";
            }
            a8Var.b(10001, "appid or extInfo empty", str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThirdPartyGameLiveUtil", "checkAccount, isSameAccount:" + z16 + ", appid:" + str + ", extInfo:" + str2, null);
        boolean z17 = true;
        if (!z16) {
            if (x8.K0(str2) || x8.K0(str)) {
                a8Var.b(10001, "appid or extInfo empty", str);
            } else {
                try {
                    if (a8.f96522b.contains(Integer.valueOf(new JSONObject(str2).getInt("liveEntryScene"))) && !z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThirdPartyGameLiveUtil", "checkAccount false", null);
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dgk));
                        r1Var.a(true);
                        r1Var.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.x1));
                        r1Var.l(new x7(str));
                        r1Var.o();
                        z17 = false;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        if (z17) {
            com.tencent.mm.plugin.finder.assist.x2.f97170b = 19L;
            Intent intent = new Intent();
            try {
                JSONObject jSONObject = new JSONObject(str2);
                int i16 = jSONObject.getInt("routeScene");
                if (i16 == 3) {
                    a8Var.a(jSONObject, str, intent);
                } else {
                    a8Var.b(10001, "error routeScene " + i16, str);
                }
            } catch (Throwable unused2) {
                a8Var.b(10001, "error json exception", str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0438  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void sa(com.tencent.mm.protocal.protobuf.FinderObject r37, android.content.Context r38, org.json.JSONObject r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.sa(com.tencent.mm.protocal.protobuf.FinderObject, android.content.Context, org.json.JSONObject, java.lang.String):void");
    }

    public void sb(Intent intent, Context context, long j16, Long l16, String anchorUserName, String nonceId, String str, String contextId, String str2, String str3, int i16, String str4, int i17, boolean z16, long j17, Integer num) {
        byte[] bArr;
        String str5;
        int i18;
        a21 a21Var;
        jp1 jp1Var;
        bj1 bj1Var;
        a21 a21Var2;
        jp1 jp1Var2;
        tz3 tz3Var;
        b12 b12Var;
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        String streamUrl = str4;
        kotlin.jvm.internal.o.g(streamUrl, "streamUrl");
        if (context == null || l16 == null) {
            return;
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        byte[] byteArray = null;
        if (!zIsTeenMode) {
            int integer = 0;
            if (!(anchorUserName.length() == 0)) {
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(contextId);
                oh5.o oVar = (oh5.o) this.f63092g.get(l16);
                int i19 = pp2.r.f329564b;
                if (i19 <= 0) {
                    i19 = nl.E2;
                }
                long j18 = i19 * 1000;
                if (oVar != null && System.currentTimeMillis() - ((Number) oVar.f319916e).longValue() < j18) {
                    streamUrl = "";
                }
                if (!(oVar != null && 1 == ((Number) oVar.f319915d).intValue()) || System.currentTimeMillis() - ((Number) oVar.f319916e).longValue() >= j18) {
                    bArr = null;
                    str5 = streamUrl;
                    i18 = i17;
                } else {
                    a21 a21Var3 = (a21) oVar.f319917f;
                    jp1 jp1Var3 = (jp1) a21Var3.getCustom(1);
                    String string = jp1Var3 != null ? jp1Var3.getString(3) : null;
                    if (string == null) {
                        string = "";
                    }
                    jp1 jp1Var4 = (jp1) a21Var3.getCustom(1);
                    int integer2 = (jp1Var4 == null || (b12Var = (b12) jp1Var4.getCustom(9)) == null) ? 1 : b12Var.getInteger(0);
                    jp1 jp1Var5 = (jp1) a21Var3.getCustom(1);
                    if (jp1Var5 != null && (tz3Var = (tz3) jp1Var5.getCustom(23)) != null) {
                        byteArray = tz3Var.toByteArray();
                    }
                    i18 = integer2;
                    bArr = byteArray;
                    str5 = string;
                }
                Intent intent2 = intent == null ? new Intent() : intent;
                if (intent2.getIntExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", 0) == 0) {
                    if (oVar != null && (a21Var2 = (a21) oVar.f319917f) != null && (jp1Var2 = (jp1) a21Var2.getCustom(1)) != null) {
                        integer = jp1Var2.getInteger(42);
                    }
                    intent2.putExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", integer);
                }
                if (intent2.getByteArrayExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO") == null && oVar != null && (a21Var = (a21) oVar.f319917f) != null && (jp1Var = (jp1) a21Var.getCustom(1)) != null && (bj1Var = (bj1) jp1Var.getCustom(45)) != null) {
                    intent2.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO", bj1Var.toByteArray());
                }
                na naVar = (na) bv4.n0.c(na.class);
                String str6 = str == null ? "" : str;
                kotlin.jvm.internal.o.d(naVar);
                na.O1(naVar, intent2, context, j16, l16.longValue(), anchorUserName, nonceId, str6, contextId, i16, str2, str3, str5, Integer.valueOf(i18), 0, bArr, null, false, null, j17, null, 761856, null);
                return;
            }
        }
        ah0.v.J(null, new h3(nonceId, j16, contextId, zIsTeenMode, context, intent, this, l16, str, str2, str3, num, j17));
    }

    public f32 sd(long j16) {
        a21 a21Var;
        oh5.o oVar = (oh5.o) this.f63092g.get(Long.valueOf(j16));
        if (oVar == null || (a21Var = (a21) oVar.f319917f) == null) {
            return null;
        }
        return (f32) a21Var.getCustom(35);
    }

    public boolean se() {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "isShowFinderLiveEntrance return for isTeenMode\uff01", null);
            return false;
        }
        if ((nt0.w1.k() & 9007199254740992L) != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "isShowFinderLiveEntrance settingClose!", null);
            return false;
        }
        if (((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).da()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "isShowFinderLiveEntrance find page test disable live!", null);
        return false;
    }

    public void vb(Context context, String qrCodeUrl) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(qrCodeUrl, "qrCodeUrl");
        Intent intent = new Intent(context, (Class<?>) FinderLivePostSelectContactUI.class);
        intent.putExtra("KEY_PARAMS_IS_FROM_QR_CODE", true);
        intent.putExtra("KEY_PARAMS_QR_CODE_URL", qrCodeUrl);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "enterLiveSelectRoom", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "enterLiveSelectRoom", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.overridePendingTransition(R.anim.e0, R.anim.p);
        }
    }

    public boolean we(jp1 jp1Var) {
        ay1 ay1Var;
        if (!Zd(jp1Var)) {
            return false;
        }
        if ((jp1Var == null || (ay1Var = (ay1) jp1Var.getCustom(28)) == null || !ay1Var.getBoolean(1)) ? false : true) {
            return false;
        }
        return !Vc().x0(jp1Var != null ? jp1Var.getLong(0) : 0L);
    }

    public Integer xd(long j16, int i16) {
        Integer num = (Integer) this.f63095m.get(new oh5.l(Long.valueOf(j16), Integer.valueOf(i16)));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "getLiveAutoPlayFlag: flag=" + num + ", scene=" + i16 + ", liveId=" + j16, null);
        return num;
    }

    public final String xf(String str) {
        yc2.k2[] k2VarArr = yc2.k2.f434062d;
        if (kotlin.jvm.internal.o.b(str, "5")) {
            yc2.m1 m1Var = yc2.m1.f434097d;
            return "temp_12";
        }
        yc2.k2[] k2VarArr2 = yc2.k2.f434062d;
        if (kotlin.jvm.internal.o.b(str, "6")) {
            yc2.m1 m1Var2 = yc2.m1.f434097d;
            return "temp_11";
        }
        yc2.k2[] k2VarArr3 = yc2.k2.f434062d;
        if (kotlin.jvm.internal.o.b(str, "7")) {
            yc2.m1 m1Var3 = yc2.m1.f434097d;
            return "temp_14";
        }
        yc2.k2[] k2VarArr4 = yc2.k2.f434062d;
        if (kotlin.jvm.internal.o.b(str, "9")) {
            return str;
        }
        yc2.k2[] k2VarArr5 = yc2.k2.f434062d;
        if (kotlin.jvm.internal.o.b(str, "15")) {
            yc2.m1 m1Var4 = yc2.m1.f434097d;
            return "temp_13";
        }
        yc2.k2[] k2VarArr6 = yc2.k2.f434062d;
        if (kotlin.jvm.internal.o.b(str, PayuSecureEncrypt.ENCRYPT_VERSION_HASH)) {
            yc2.m1 m1Var5 = yc2.m1.f434097d;
            return "temp_20";
        }
        yc2.k2[] k2VarArr7 = yc2.k2.f434062d;
        if (!kotlin.jvm.internal.o.b(str, "341")) {
            return str;
        }
        yc2.m1 m1Var6 = yc2.m1.f434097d;
        return "341";
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ya(android.content.Context r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.v4.ya(android.content.Context, boolean, boolean):void");
    }

    public oh5.l yc(long j16) {
        return (oh5.l) this.f63093h.get(Long.valueOf(j16));
    }

    public FinderObject zf(cj1 feedForJoinLive) {
        kotlin.jvm.internal.o.g(feedForJoinLive, "feedForJoinLive");
        FinderObject finderObject = new FinderObject();
        finderObject.setId(feedForJoinLive.getLong(0));
        finderObject.setObjectNonceId(feedForJoinLive.getString(4));
        finderObject.setNickname(feedForJoinLive.getString(3));
        finderObject.setUsername(feedForJoinLive.getString(2));
        finderObject.setSessionBuffer(feedForJoinLive.getString(11));
        FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
        finderObjectDesc.setDescription(feedForJoinLive.getString(8));
        finderObject.setObjectDesc(finderObjectDesc);
        FinderContact finderContact = new FinderContact();
        finderContact.setHeadUrl(feedForJoinLive.getString(5));
        finderContact.setCoverUrl(feedForJoinLive.getString(6));
        finderObject.setContact(finderContact);
        jp1 jp1Var = new jp1();
        jp1Var.set(0, Long.valueOf(feedForJoinLive.getLong(1)));
        jp1Var.set(3, feedForJoinLive.getString(7));
        jp1Var.set(21, Integer.valueOf(feedForJoinLive.getInteger(9)));
        jp1Var.set(28, (ay1) feedForJoinLive.getCustom(10));
        finderObject.setLiveInfo(jp1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "transferObjectForJoinLive object_id:" + ah0.v.t(finderObject.getId()) + ",objectNonceId:" + finderObject.getObjectNonceId() + ",nickname:" + finderObject.getNickname() + ",username:" + finderObject.getUsername() + ",sessionBuffer:" + finderObject.getSessionBuffer() + ",description:" + feedForJoinLive.getString(8) + ",headUrl:" + feedForJoinLive.getString(5) + ",coverUrl:" + feedForJoinLive.getString(6) + ",liveId:" + ah0.v.t(feedForJoinLive.getLong(1)) + ",streamUrl:" + feedForJoinLive.getString(7) + ",secondary_device_flag:" + feedForJoinLive.getInteger(9) + ",purchase_info:" + ((ay1) feedForJoinLive.getCustom(10)) + ',', null);
        return finderObject;
    }
}
