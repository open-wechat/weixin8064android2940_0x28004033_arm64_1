package kk3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;
import ph5.c1;
import q90.b5;
import r90.p4;
import r90.t4;
import tw4.e1;

/* loaded from: classes4.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f291005a = new u0();

    public static final void a(u0 u0Var, int i16) {
        u0Var.getClass();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_unexp", c1.j(new oh5.l("view_id", "video_edit_miaojian_jump_tips"), new oh5.l("view_edit_miaojian_jump_tips_display_type", Integer.valueOf(i16)), new oh5.l("post_session_id", ((b5) ((t4) bv4.n0.c(t4.class))).aa())), 32337);
    }

    public static void g(u0 u0Var, Context context, List mediaPaths, List timeRangeList, String str, int i16, l0 jumpSecondCutParams, di5.l lVar, int i17, Object obj) {
        int i18;
        String scene = (i17 & 8) != 0 ? "moments" : str;
        if ((i17 & 16) != 0) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_phoneix_video_duration, 30);
            m2.j("MicroMsg.SecondCutConfig", "ShareVideoDuration: " + iSa, null);
            i18 = iSa;
        } else {
            i18 = i16;
        }
        di5.l lVar2 = (i17 & 64) != 0 ? null : lVar;
        u0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(mediaPaths, "mediaPaths");
        kotlin.jvm.internal.o.g(timeRangeList, "timeRangeList");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(jumpSecondCutParams, "jumpSecondCutParams");
        Activity activity = (Activity) context;
        boolean zB = c.f290903a.b(activity, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF");
        e1.j(activity, zB ? R.string.f46385ub : 0, zB ? R.string.f46545yv : R.string.g1f, zB ? R.string.f46478x1 : R.string.f48087fs4, R.string.f46319sg, new p0(lVar2, zB, scene, mediaPaths, i18, timeRangeList, jumpSecondCutParams, activity), new q0(lVar2));
    }

    public final void b(Intent intent, Intent editResult) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(editResult, "editResult");
        Bundle bundleExtra = editResult.getBundleExtra("key_extra_data");
        if (bundleExtra == null) {
            return;
        }
        String string = bundleExtra.getString("kThirdPartyVideoExtData");
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            WXMediaMessage wXMediaMessage = new WXMediaMessage();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("miaojianExtInfo", string);
            wXMediaMessage.messageExt = jSONObject.toString();
            req.message = wXMediaMessage;
            Bundle bundle = new Bundle();
            req.toBundle(bundle);
            intent.putExtra("KSnsUploadFromSkipCompress", true);
            intent.putExtra("Ksnsupload_appid", "wxa5e0de08d96cc09d");
            intent.putExtra("Ksnsupload_timeline", bundle);
            intent.putExtra("KSnsAction", true);
            intent.putExtra("need_result", true);
            intent.putExtra("KSnsUploadShowAppName", false);
        } catch (Exception e16) {
            m2.n("MicroMsg.SecondCutUtil", e16, "", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.Intent c(java.lang.String r18, java.util.List r19, int r20, java.util.List r21, java.lang.String r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk3.u0.c(java.lang.String, java.util.List, int, java.util.List, java.lang.String):android.content.Intent");
    }

    public final Intent d(String scene, int i16, String extInfo) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        m2.j("MicroMsg.SecondCutUtil", "getSecondCutHomeIntent: scene=" + scene + ", duration=" + i16, null);
        Intent intent = new Intent();
        intent.setData(Uri.parse("miaojian://createvideo?scene=" + scene + "&maxDuration=" + i16 + "&from=1" + extInfo));
        intent.setPackage("com.tencent.phoenix");
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        return intent;
    }

    public final Intent e(String scene, String extInfo, int i16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        Intent intent = new Intent();
        intent.setData(Uri.parse("miaojian://createvideo?scene=" + scene + "&miaojianExtInfo=" + extInfo + "&maxDuration=" + i16 + "&from=3"));
        intent.setPackage("com.tencent.phoenix");
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        return intent;
    }

    public final void f(Context context, di5.l videoInfoSuspendFetcher, String scene, int i16, l0 jumpSecondCutParams, di5.l lVar) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(videoInfoSuspendFetcher, "videoInfoSuspendFetcher");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(jumpSecondCutParams, "jumpSecondCutParams");
        Activity activity = (Activity) context;
        boolean zB = c.f290903a.b(activity, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", c1.j(new oh5.l("view_id", "video_edit_miaojian_jump_tips"), new oh5.l("post_session_id", ((q90.t4) ((p4) bv4.n0.c(p4.class))).fa())), 32337);
        e1.j(activity, zB ? R.string.f46385ub : 0, zB ? R.string.f46545yv : R.string.g1f, zB ? R.string.f46478x1 : R.string.f48087fs4, R.string.f46319sg, new s0(lVar, zB, activity, videoInfoSuspendFetcher, scene, i16, jumpSecondCutParams), new t0(lVar));
    }

    public final void h(Context activity, Intent intent) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(intent, "intent");
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/util/SecondCutUtil", "takeSecondCutSigh", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/recordvideo/util/SecondCutUtil", "takeSecondCutSigh", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (activity instanceof Activity) {
                ((Activity) activity).overridePendingTransition(R.anim.f34723e0, -1);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SecondCutUtil", "takeSecondCutSigh: error " + e16.getMessage(), null);
        }
    }
}
