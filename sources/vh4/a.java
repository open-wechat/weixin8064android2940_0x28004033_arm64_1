package vh4;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.y2;
import nt0.kc;
import org.json.JSONObject;
import sb0.p2;
import sb0.q2;
import tb0.w0;
import wq4.mk5;

/* loaded from: classes9.dex */
public final class a extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f381811d = new a();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        Bitmap bitmapD;
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("WebViewAddMinimizeTaskJSAPI", "addToStar: handleMsg", null);
        if (!(env.f247396a instanceof Activity)) {
            throw new IllegalStateException("WebViewAddMinimizeTaskJSAPI addToStar need Activity Context");
        }
        JSONObject jSONObject = new JSONObject(msg.f247333a);
        si4.c cVar = si4.d.f356659a;
        RectF rectFE = cVar.e(jSONObject);
        boolean zOptBoolean = jSONObject.optBoolean("coverImgSnapshot", false);
        float f16 = env.f247396a.getResources().getDisplayMetrics().density;
        RectF rectF = new RectF(rectFE);
        rectF.top *= f16;
        rectF.left *= f16;
        rectF.right *= f16;
        rectF.bottom *= f16;
        Rect rect = new Rect();
        rectF.roundOut(rect);
        MMWebView mMWebView = env.f247400e;
        if (zOptBoolean) {
            kotlin.jvm.internal.o.d(mMWebView);
            Bitmap bitmapG = mMWebView.g();
            kotlin.jvm.internal.o.d(bitmapG);
            bitmapD = cVar.d(bitmapG, rect);
        } else {
            bitmapD = null;
        }
        kotlin.jvm.internal.o.d(mMWebView);
        Rect rectC = cVar.c(rectFE, mMWebView);
        Object obj = msg.f247333a.get("bizName");
        int iB = cVar.b(obj instanceof String ? (String) obj : null);
        m2.j("WebViewAddMinimizeTaskJSAPI", "dl: onScreenshotCaptured, bitmap %s", bitmapD);
        if (iB != 30) {
            Context context = env.f247396a;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            cVar.a((Activity) context, jSONObject, rectC, bitmapD);
            return true;
        }
        w0 w0Var = (w0) n0.c(w0.class);
        Context context2 = env.f247396a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context2;
        ((q2) w0Var).getClass();
        int iOptInt = jSONObject.optInt("stateType", 0);
        p2[] p2VarArr = p2.f354362d;
        if (iOptInt == 2) {
            String strOptString = jSONObject.optString("bizKey");
            BallInfo ballInfo = new BallInfo(57, strOptString, null);
            ballInfo.f87648u = R.raw.float_ball_icon_search_default;
            ballInfo.f87643p.f87655e = bitmapD;
            ballInfo.G.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
            ballInfo.G.putInt("type", jSONObject.optInt("type"));
            ballInfo.G.putBoolean("isHomePage", jSONObject.optBoolean("isHomePage"));
            ballInfo.G.putString("query", jSONObject.optString("query"));
            ballInfo.G.putString("extParams", jSONObject.optString("extParams"));
            ballInfo.G.putString("navBarParams", jSONObject.optString("navBarParams"));
            pi4.a aVar = new pi4.a(new pi4.b(activity));
            aVar.x(57, strOptString);
            ballInfo.f87636f = 1;
            aVar.f87720d = ballInfo;
            aVar.H1(true, 2);
        } else {
            String strOptString2 = jSONObject.optString("bizKey");
            String strOptString3 = jSONObject.optString("iconUrl");
            String strOptString4 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String strOptString5 = jSONObject.optString("displaySourceName");
            long jOptLong = jSONObject.optLong("createTime");
            mk5 mk5Var = new mk5();
            mk5Var.set(0, Integer.valueOf(jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)));
            mk5Var.set(1, Integer.valueOf(jSONObject.optInt("type")));
            mk5Var.set(2, Boolean.valueOf(jSONObject.optBoolean("isHomePage")));
            mk5Var.set(3, jSONObject.optString("query"));
            mk5Var.set(4, jSONObject.optString("extParams"));
            mk5Var.set(5, jSONObject.optString("navBarParams"));
            qi4.e eVar = new qi4.e(new s83.i(activity));
            eVar.y(30, strOptString2);
            if (jOptLong == 0) {
                jOptLong = kc.c();
            }
            long j16 = jOptLong;
            MultiTaskInfo multiTaskInfo = eVar.f13397a;
            if (multiTaskInfo != null) {
                multiTaskInfo.field_id = strOptString2;
                z16 = true;
                multiTaskInfo.E0().set(1, strOptString4);
                multiTaskInfo.E0().set(5, strOptString3);
                multiTaskInfo.field_data = mk5Var.toByteArray();
                multiTaskInfo.E0().set(0, strOptString5);
                multiTaskInfo.field_createTime = j16;
            } else {
                z16 = true;
            }
            eVar.l(bitmapD, z16);
            eVar.B(z16);
        }
        z0 z0VarB = env.b();
        if (z0VarB == null) {
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putString("bizKey", jSONObject.optString("bizKey"));
        z0VarB.callback(162, bundle);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "addMinimizeTask";
    }
}
