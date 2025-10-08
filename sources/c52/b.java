package c52;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.lite.s;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.z;
import fk2.f3;
import gl.d4;
import i40.g0;
import java.util.Arrays;
import org.json.JSONObject;
import pp2.k9;
import wq4.al2;
import wq4.yw3;
import wq4.zc2;
import wq4.zd2;
import x52.nl;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a */
    public static final b f19625a = new b();

    public static /* synthetic */ void b(b bVar, Context context, long j16, long j17, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            j17 = 0;
        }
        long j18 = j17;
        if ((i17 & 8) != 0) {
            i16 = 58;
        }
        bVar.a(context, j16, j18, i16);
    }

    public static void c(b bVar, Context context, BaseFinderFeed item, long j16, int i16, int i17, Object obj) {
        g42.d dVarR;
        zc2 zc2Var;
        long j17 = (i17 & 4) != 0 ? 0L : j16;
        int i18 = (i17 & 8) != 0 ? 58 : i16;
        bVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        long itemId = item.getItemId();
        boolean z16 = context instanceof MMFragmentActivity;
        jz jzVar = z16 ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i19 = jzVar != null ? jzVar.f126830m : 0;
        ql3.f.INSTANCE.idkeyStat(1278L, 8L, 1L, false);
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.Qa).getValue()).p()).booleanValue()) {
            String strF = bVar.f(context, item, j17, i18);
            m2.j("FinderExposeLogic", "LiteApp query: ".concat(strF), null);
            t2 t2Var = t2.f429717a;
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            yw3 yw3Var = new yw3();
            yw3Var.set(0, "wxalite949d20096e938e0a9b88fb5793431a26");
            yw3Var.set(2, strF);
            finderJumpInfo.setLite_app_info(yw3Var);
            t2.I(t2Var, context, new l0(finderJumpInfo), null, null, null, 28, null);
        } else {
            String str = String.format("https://" + w9.a(R.string.fys) + "/security/readtemplate?t=weixin_report/w_type&scene=%s&wechat_real_lang=%s&content_ID=%s&commentscene=%s", Arrays.copyOf(new Object[]{Integer.valueOf(i18), k2.d(), v.t(itemId), Integer.valueOf(i19)}, 4));
            kotlin.jvm.internal.o.f(str, "format(...)");
            if (j17 != 0) {
                str = String.format(str.concat("&comment_ID=%s"), Arrays.copyOf(new Object[]{v.t(j17)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
            }
            zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
            Long lValueOf = (object_extend == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null) ? null : Long.valueOf(zc2Var.getLong(1));
            if (lValueOf != null) {
                str = String.format(str.concat("&ad_aid=%s"), Arrays.copyOf(new Object[]{v.t(lValueOf.longValue())}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ((f3) n0.c(f3.class)).Pa(itemId);
        jz jzVar2 = z16 ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar2 == null || (dVarR = k9.R(jzVar2, 0, 1, null)) == null) {
            return;
        }
        dVarR.a(new g42.a(17, itemId));
    }

    public static void d(b bVar, Context context, long j16, long j17, int i16, long j18, boolean z16, s sVar, int i17, Object obj) {
        int i18;
        long j19 = (i17 & 4) != 0 ? 0L : j17;
        long j26 = (i17 & 16) != 0 ? 0L : j18;
        boolean z17 = (i17 & 32) != 0 ? false : z16;
        s sVar2 = (i17 & 64) != 0 ? null : sVar;
        bVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite949d20096e938e0a9b88fb5793431a26");
        lf0.g gVar = new lf0.g();
        gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        gVar.h(d4.COL_ID, v.t(j16));
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        gVar.o("commentscene", jzVar != null ? jzVar.f126830m : 0);
        if (j19 != 0) {
            gVar.h("comment_ID", v.t(j19));
        }
        if (j26 != 0) {
            gVar.h("topic_id", v.t(j26));
        }
        bundle.putString("query", gVar.toString());
        if (z17) {
            bundle.putBoolean("isHalfScreen", true);
            double dA = eo2.a.f222480a.a(context);
            int iC = nk.c(context);
            Point pointB = nk.b(a3.f181960a);
            int i19 = pointB.x;
            int i26 = pointB.y;
            System.nanoTime();
            boolean z18 = oj.y() || oj.Q() || oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (z18) {
                i18 = i26 - iC;
            } else {
                if (i26 >= i19) {
                    i19 = i26;
                }
                i18 = i19 - iC;
            }
            bundle.putDouble("heightPercent", (((int) (dA * i18)) + nk.c(context)) / context.getResources().getDisplayMetrics().heightPixels);
        }
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zd(context, bundle, true, false, sVar2, new a());
    }

    public final void a(Context context, long j16, long j17, int i16) {
        g42.d dVarR;
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = context instanceof MMFragmentActivity;
        jz jzVar = z16 ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i17 = jzVar != null ? jzVar.f126830m : 0;
        ql3.f.INSTANCE.idkeyStat(1278L, 8L, 1L, false);
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((o32.g) ((oh5.n) a20.Qa).getValue()).p()).booleanValue()) {
            String str = String.format("https://" + w9.a(R.string.fys) + "/security/readtemplate?t=weixin_report/w_type&scene=%s&wechat_real_lang=%s&content_ID=%s&comment_ID=%s&commentscene=%s", Arrays.copyOf(new Object[]{Integer.valueOf(i16), k2.d(), v.t(j16), v.t(j17), Integer.valueOf(i17)}, 5));
            kotlin.jvm.internal.o.f(str, "format(...)");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            ((f3) n0.c(f3.class)).Pa(j16);
            jz jzVar2 = z16 ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar2 == null || (dVarR = k9.R(jzVar2, 0, 1, null)) == null) {
                return;
            }
            dVarR.a(new g42.a(17, j16));
            return;
        }
        String str2 = String.format("t=weixin_report/w_type&scene=%s&wechat_real_lang=%s&content_ID=%s&commentscene=%s", Arrays.copyOf(new Object[]{Integer.valueOf(i16), k2.d(), v.t(j16), Integer.valueOf(i17)}, 4));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        String strMd = ((f3) n0.c(f3.class)).Md(j16, i17);
        if (strMd.length() > 0) {
            str2 = String.format(str2.concat("&session_buffer=%s"), Arrays.copyOf(new Object[]{strMd}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
        }
        if (j17 != 0) {
            str2 = String.format(str2.concat("&comment_ID=%s"), Arrays.copyOf(new Object[]{v.t(j17)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
        }
        z zVar = z.f207384a;
        boolean z17 = context instanceof AppCompatActivity;
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        String str3 = ((jz) zVar.a(appCompatActivity).a(jz.class)).f126832o;
        if (str3 == null) {
            str3 = "";
        }
        if (str3.length() > 0) {
            str2 = String.format(str2.concat("&context_id=%s"), Arrays.copyOf(new Object[]{str3}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
        }
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str4 = ((jz) zVar.a(appCompatActivity).a(jz.class)).f126836q;
        String str5 = str4 != null ? str4 : "";
        if (str5.length() > 0) {
            str2 = String.format(str2.concat("&tabcontextid=%s&clicktabcontextid=%s"), Arrays.copyOf(new Object[]{str5, str5}, 2));
            kotlin.jvm.internal.o.f(str2, "format(...)");
        }
        m2.j("FinderExposeLogic", "LiteApp query: ".concat(str2), null);
        t2 t2Var = t2.f429717a;
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        yw3 yw3Var = new yw3();
        yw3Var.set(0, "wxalite949d20096e938e0a9b88fb5793431a26");
        yw3Var.set(2, str2);
        finderJumpInfo.setLite_app_info(yw3Var);
        t2.I(t2Var, context, new l0(finderJumpInfo), null, null, null, 28, null);
    }

    public final void e(Context context, long j16, long j17) {
        g42.d dVarR;
        kotlin.jvm.internal.o.g(context, "context");
        String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&comment_ID=%s&Content_ID=%s", Arrays.copyOf(new Object[]{63, v.t(j17), v.t(j16)}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        ((f3) n0.c(f3.class)).Pa(j16);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar == null || (dVarR = k9.R(jzVar, 0, 1, null)) == null) {
            return;
        }
        dVarR.a(new g42.a(17, j16));
    }

    public final String f(Context context, BaseFinderFeed item, long j16, int i16) {
        zc2 zc2Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        long itemId = item.getItemId();
        Long lValueOf = null;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i17 = jzVar != null ? jzVar.f126830m : 0;
        String str = String.format("t=weixin_report/w_type&scene=%s&wechat_real_lang=%s&content_ID=%s&commentscene=%s", Arrays.copyOf(new Object[]{Integer.valueOf(i16), k2.d(), v.t(itemId), Integer.valueOf(i17)}, 4));
        kotlin.jvm.internal.o.f(str, "format(...)");
        String strC0 = item.c0().length() > 0 ? item.c0() : ((f3) n0.c(f3.class)).Md(itemId, i17);
        if (j16 != 0) {
            str = String.format(str.concat("&comment_ID=%s"), Arrays.copyOf(new Object[]{v.t(j16)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend != null && (zc2Var = (zc2) object_extend.getCustom(4)) != null) {
            lValueOf = Long.valueOf(zc2Var.getLong(1));
        }
        if (lValueOf != null) {
            str = String.format(str.concat("&ad_aid=%s"), Arrays.copyOf(new Object[]{v.t(lValueOf.longValue())}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        if (strC0.length() > 0) {
            str = String.format(str.concat("&session_buffer=%s"), Arrays.copyOf(new Object[]{strC0}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str2 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126832o;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() > 0) {
            str = String.format(str.concat("&context_id=%s"), Arrays.copyOf(new Object[]{str2}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        z zVar2 = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str3 = ((jz) zVar2.a((AppCompatActivity) context).a(jz.class)).f126836q;
        String str4 = str3 != null ? str3 : "";
        if (!(str4.length() > 0)) {
            return str;
        }
        String str5 = String.format(str.concat("&tabcontextid=%s&clicktabcontextid=%s"), Arrays.copyOf(new Object[]{str4, str4}, 2));
        kotlin.jvm.internal.o.f(str5, "format(...)");
        return str5;
    }

    public final void g(Context context, al2 al2Var, long j16, String username, Long l16, int i16, BaseFinderFeed baseFinderFeed) {
        zc2 zc2Var;
        String string;
        String string2;
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        zc2 zc2Var2;
        FinderItem feedObject3;
        FinderObject feedObject4;
        String sessionBuffer;
        FinderItem feedObject5;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        nl nlVar = nl.f420402a;
        String str = "";
        if (((Number) ((o32.g) ((oh5.n) nl.E1).getValue()).p()).intValue() == 1) {
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            yw3 yw3Var = new yw3();
            yw3Var.set(0, "wxalite1f98cad78dbda45c5954c91bd74da207");
            yw3Var.set(1, "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            jSONObject.put("liveid", v.t(j16));
            jSONObject.put("liveidentityid", username);
            if (l16 == null || (string2 = l16.toString()) == null) {
                string2 = "";
            }
            jSONObject.put("msgId", string2);
            jSONObject.put("commentscene", String.valueOf(al2Var != null ? al2Var.getInteger(5) : 0));
            jSONObject.put("from_scene", String.valueOf(al2Var != null ? al2Var.getInteger(7) : 0));
            jSONObject.put("feed_id", v.t((baseFinderFeed == null || (feedObject5 = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject5.getId()));
            if (baseFinderFeed != null && (feedObject3 = baseFinderFeed.getFeedObject()) != null && (feedObject4 = feedObject3.getFeedObject()) != null && (sessionBuffer = feedObject4.getSessionBuffer()) != null) {
                str = sessionBuffer;
            }
            jSONObject.put("session_buffer", str);
            Long lValueOf = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (object_extend = feedObject2.getObject_extend()) == null || (zc2Var2 = (zc2) object_extend.getCustom(4)) == null) ? null : Long.valueOf(zc2Var2.getLong(1));
            if (lValueOf != null) {
                jSONObject.put("ad_aid", lValueOf.longValue());
            }
            yw3Var.set(2, jSONObject.toString());
            m2.j("FinderExposeLogic", "liveExpose lite_app_info query:" + yw3Var.getString(2), null);
            finderJumpInfo.setLite_app_info(yw3Var);
            t2.I(t2.f429717a, context, new l0(finderJumpInfo), null, null, null, 28, null);
            return;
        }
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Long.valueOf(j16);
        objArr[2] = username;
        if (l16 != null && (string = l16.toString()) != null) {
            str = string;
        }
        objArr[3] = str;
        objArr[4] = String.valueOf(al2Var != null ? al2Var.getInteger(5) : 0);
        objArr[5] = String.valueOf(al2Var != null ? al2Var.getInteger(7) : 0);
        String str2 = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&liveid=%s&liveidentityid=%s&msgId=%s&commentscene=%s&from_scene=%s", Arrays.copyOf(objArr, 6));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        if (baseFinderFeed != null) {
            zd2 object_extend2 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            Long lValueOf2 = (object_extend2 == null || (zc2Var = (zc2) object_extend2.getCustom(4)) == null) ? null : Long.valueOf(zc2Var.getLong(1));
            if (lValueOf2 != null) {
                str2 = String.format(str2.concat("&ad_aid=%s"), Arrays.copyOf(new Object[]{v.t(lValueOf2.longValue())}, 1));
                kotlin.jvm.internal.o.f(str2, "format(...)");
            }
        }
        m2.j("FinderExposeLogic", "liveExpose liveId:" + j16 + ",username:" + username + ",commentSeq:" + l16 + " url: " + str2, null);
        Intent intent = new Intent();
        intent.putExtra("showShare", false);
        intent.putExtra("rawUrl", str2);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
