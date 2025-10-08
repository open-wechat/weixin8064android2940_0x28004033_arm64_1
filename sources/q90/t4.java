package q90;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.g6;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

@cv4.b
/* loaded from: classes4.dex */
public final class t4 extends bv4.w implements r90.p4 {

    /* renamed from: d */
    public boolean f333834d = Ca();

    public void Ba(Context context, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("jumpToSnsUITemp", "com.tencent.mm.feature.sns.SnsFeatureService");
        kotlin.jvm.internal.o.g(context, "context");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_all_improve_ui_enable, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFeatureService", "jumpToSnsUITemp new", null);
            ya(context, intent, 0, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFeatureService", "jumpToSnsUITemp old", null);
            oq4.l.j(context, "sns", ".ui.SnsTimeLineUI", intent, null);
        }
        SnsMethodCalculate.markEndTimeMs("jumpToSnsUITemp", "com.tencent.mm.feature.sns.SnsFeatureService");
    }

    public boolean Ca() {
        SnsMethodCalculate.markStartTimeMs("useImproveSnsUI", "com.tencent.mm.feature.sns.SnsFeatureService");
        boolean z16 = false;
        if (!rg0.j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("useImproveSnsUI", "com.tencent.mm.feature.sns.SnsFeatureService");
            return false;
        }
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_USE_IMPROVEUI_INT_SYNC, 0);
        if (iR != 1) {
            if (iR != 2) {
                boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_improve_ui_enable, true);
                SnsMethodCalculate.markEndTimeMs("useImproveSnsUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                return zNa;
            }
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("useImproveSnsUI", "com.tencent.mm.feature.sns.SnsFeatureService");
        return z16;
    }

    public boolean aa() {
        SnsMethodCalculate.markStartTimeMs("canSetFinderAsCover", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markStartTimeMs("canSetFinderAsCover", "com.tencent.mm.plugin.sns.util.SetSnsBgFromFinderUtils");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_cover_enable, false);
        SnsMethodCalculate.markEndTimeMs("canSetFinderAsCover", "com.tencent.mm.plugin.sns.util.SetSnsBgFromFinderUtils");
        SnsMethodCalculate.markEndTimeMs("canSetFinderAsCover", "com.tencent.mm.feature.sns.SnsFeatureService");
        return zNa;
    }

    public void da(String path, Bundle extraData, String extraKey) {
        SnsMethodCalculate.markStartTimeMs("checkEmotionSafeStrategyInfoList", "com.tencent.mm.feature.sns.SnsFeatureService");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        kotlin.jvm.internal.o.g(extraKey, "extraKey");
        g6.f154420a.c(path, extraData, extraKey);
        SnsMethodCalculate.markEndTimeMs("checkEmotionSafeStrategyInfoList", "com.tencent.mm.feature.sns.SnsFeatureService");
    }

    public String fa() {
        SnsMethodCalculate.markStartTimeMs("checkSnsPostSessionId", "com.tencent.mm.feature.sns.SnsFeatureService");
        String strL = pw3.x0.l();
        kotlin.jvm.internal.o.f(strL, "checkSnsPostSessionId(...)");
        SnsMethodCalculate.markEndTimeMs("checkSnsPostSessionId", "com.tencent.mm.feature.sns.SnsFeatureService");
        return strL;
    }

    public boolean ga() {
        SnsMethodCalculate.markStartTimeMs("enableCheckVideoThumbSize", "com.tencent.mm.feature.sns.SnsFeatureService");
        fz3.d dVar = fz3.d.f234378a;
        SnsMethodCalculate.markStartTimeMs("enableVideoThumbSizeCheck", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_video_thumb_resize, false);
        SnsMethodCalculate.markEndTimeMs("enableVideoThumbSizeCheck", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        SnsMethodCalculate.markEndTimeMs("enableCheckVideoThumbSize", "com.tencent.mm.feature.sns.SnsFeatureService");
        return zNa;
    }

    public r90.l4 ma() {
        SnsMethodCalculate.markStartTimeMs("getSnsCoverStg", "com.tencent.mm.feature.sns.SnsFeatureService");
        com.tencent.mm.plugin.sns.storage.v1 v1VarRb = com.tencent.mm.plugin.sns.model.l4.Rb();
        kotlin.jvm.internal.o.f(v1VarRb, "getSnsCoverStg(...)");
        SnsMethodCalculate.markEndTimeMs("getSnsCoverStg", "com.tencent.mm.feature.sns.SnsFeatureService");
        return v1VarRb;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        SnsMethodCalculate.markStartTimeMs("onAccountInitialized", "com.tencent.mm.feature.sns.SnsFeatureService");
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        SnsMethodCalculate.markStartTimeMs("useFlutter", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markEndTimeMs("useFlutter", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markEndTimeMs("onAccountInitialized", "com.tencent.mm.feature.sns.SnsFeatureService");
    }

    public oh5.l sa() {
        SnsMethodCalculate.markStartTimeMs("getSnsMediaPath", "com.tencent.mm.feature.sns.SnsFeatureService");
        oh5.l lVarB = z04.c.f440988a.b();
        SnsMethodCalculate.markEndTimeMs("getSnsMediaPath", "com.tencent.mm.feature.sns.SnsFeatureService");
        return lVarB;
    }

    public boolean ya(Context context, Intent intent, int i16, r90.o4 o4Var) {
        SnsMethodCalculate.markStartTimeMs("jumpToSnsUI", "com.tencent.mm.feature.sns.SnsFeatureService");
        kotlin.jvm.internal.o.g(context, "context");
        if (!rg0.j1.b().m()) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsFeatureService", null, "account has not Initialized", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("jumpToSnsUI", "com.tencent.mm.feature.sns.SnsFeatureService");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("useFlutter", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markEndTimeMs("useFlutter", "com.tencent.mm.feature.sns.SnsFeatureService");
        Intent intent2 = intent == null ? new Intent() : intent;
        intent2.putExtra("sns_enter_scene", i16);
        if (o4Var != null) {
            if (o4Var.f343506a) {
                intent2.addFlags(67108864);
            }
            intent2.putExtra("sns_timeline_NeedFirstLoadint", o4Var.f343507b);
            intent2.putExtra("enter_by_red", o4Var.f343508c);
            intent2.putExtra("sns_jump_timestamp", System.currentTimeMillis());
            intent2.putExtra("is_sns_notify_open", o4Var.f343509d);
            intent2.putExtra("sns_unread_count", o4Var.f343510e);
            intent2.putExtra("is_need_resend_sns", o4Var.f343513h);
            if (!TextUtils.isEmpty(o4Var.f343511f)) {
                intent2.putExtra("new_feed_id", o4Var.f343511f);
            }
            intent2.putExtra("sns_resume_state", o4Var.f343512g);
            intent2.putExtra("sns_red_dot_info", o4Var.f343514i);
        }
        boolean zCa = Ca();
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsFeatureService", "enterScene:" + i16 + " data:" + o4Var + " use improve ui:" + zCa, new Object[0]);
        if (zCa != this.f333834d) {
            com.tencent.mm.plugin.sns.model.l4.cb().a();
        }
        SnsMethodCalculate.markStartTimeMs("preHandle", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markEndTimeMs("preHandle", "com.tencent.mm.feature.sns.SnsFeatureService");
        this.f333834d = zCa;
        fz3.d.f234378a.w();
        if (zCa) {
            if (!(context instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            intent2.setClass(context, ImproveSnsTimelineUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/sns/SnsFeatureService", "jumpToSnsUI", "(Landroid/content/Context;Landroid/content/Intent;ILcom/tencent/mm/feature/sns/api/ISnsFeatureService$SnsJumpData;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/sns/SnsFeatureService", "jumpToSnsUI", "(Landroid/content/Context;Landroid/content/Intent;ILcom/tencent/mm/feature/sns/api/ISnsFeatureService$SnsJumpData;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            oq4.l.j(context, "sns", ".ui.SnsTimeLineUI", intent2, null);
        }
        SnsMethodCalculate.markEndTimeMs("jumpToSnsUI", "com.tencent.mm.feature.sns.SnsFeatureService");
        return true;
    }
}
