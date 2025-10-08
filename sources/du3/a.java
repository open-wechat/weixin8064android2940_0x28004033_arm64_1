package du3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import bv3.u0;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import fs3.g;
import gl.m;
import java.util.ArrayList;
import java.util.Collections;
import mx3.z0;
import pw3.x0;

/* loaded from: classes4.dex */
public class a implements cu3.b {
    @Override // zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        boolean zV;
        int i17;
        Intent intent;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        boolean z16 = false;
        if (view == null || snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
            return false;
        }
        ADXml adXml = snsInfo.getAdXml();
        String str = adXml.xml;
        SnsMethodCalculate.markStartTimeMs("hasAvatarCanvasNode", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        try {
            zV = z0.v(str, "headCanvasInfo");
            SnsMethodCalculate.markEndTimeMs("hasAvatarCanvasNode", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("hasAvatarCanvasNode", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
            zV = false;
        }
        if (!zV) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
            return false;
        }
        String str2 = "";
        String strReplaceAll = adXml.xml.replaceAll("(?s)<adCanvasInfo[^>]*>.*?</adCanvasInfo>", "").replaceAll("headCanvasInfo", "adCanvasInfo");
        SnsMethodCalculate.markStartTimeMs("getFromScene", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        if (i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("getFromScene", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
            i17 = 22;
        } else {
            SnsMethodCalculate.markEndTimeMs("getFromScene", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
            i17 = 23;
        }
        SnsMethodCalculate.markStartTimeMs("toIntent", "com.tencent.mm.plugin.sns.ad.utils.AdLandPageIntentUtil");
        if (view.getContext() == null || TextUtils.isEmpty(strReplaceAll)) {
            SnsMethodCalculate.markEndTimeMs("toIntent", "com.tencent.mm.plugin.sns.ad.utils.AdLandPageIntentUtil");
            intent = null;
        } else {
            intent = new Intent();
            intent.putExtra("sns_landing_pages_share_sns_id", snsInfo.getSnsId());
            SnsMethodCalculate.markStartTimeMs("getSnsRawId", "com.tencent.mm.plugin.sns.ad.utils.AdLandPageIntentUtil");
            if (snsInfo.getTimeLine() != null) {
                str2 = snsInfo.getTimeLine().Id;
                SnsMethodCalculate.markEndTimeMs("getSnsRawId", "com.tencent.mm.plugin.sns.ad.utils.AdLandPageIntentUtil");
            } else {
                SnsMethodCalculate.markEndTimeMs("getSnsRawId", "com.tencent.mm.plugin.sns.ad.utils.AdLandPageIntentUtil");
            }
            intent.putExtra("sns_landing_pages_rawSnsId", str2);
            intent.putExtra("sns_landing_pages_ux_info", snsInfo.getUxinfo());
            intent.putExtra("sns_landing_pages_xml", strReplaceAll);
            g.b(view.getContext(), intent, strReplaceAll);
            intent.putExtra("sns_landig_pages_from_source", i17);
            intent.putExtra("sns_landing_pages_xml_prefix", m.COL_ADXML);
            intent.putExtra("sns_landing_is_native_sight_ad", true);
            intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
            SnsMethodCalculate.markEndTimeMs("toIntent", "com.tencent.mm.plugin.sns.ad.utils.AdLandPageIntentUtil");
        }
        Context context = view.getContext();
        SnsMethodCalculate.markStartTimeMs("startActivity", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        if (intent == null || context == null) {
            SnsMethodCalculate.markEndTimeMs("startActivity", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        } else {
            try {
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/clicker/avatar/impl/AdCanvasAvatarAction", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity, "com/tencent/mm/plugin/sns/ad/timeline/clicker/avatar/impl/AdCanvasAvatarAction", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    ((Activity) context).overridePendingTransition(R.anim.ea, R.anim.p);
                } else {
                    intent.addFlags(268435456);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/clicker/avatar/impl/AdCanvasAvatarAction", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/sns/ad/timeline/clicker/avatar/impl/AdCanvasAvatarAction", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                SnsMethodCalculate.markEndTimeMs("startActivity", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
                z16 = true;
            } catch (Throwable unused2) {
                SnsMethodCalculate.markEndTimeMs("startActivity", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
            }
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        return z16;
    }

    @Override // cu3.b
    public void b(View view, int i16, SnsInfo snsInfo, zt3.d dVar) {
        SnsAdClick snsAdClick;
        SnsMethodCalculate.markStartTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
        if (dVar != null && (snsAdClick = (SnsAdClick) dVar.a("ext_sns_ad_click", null)) != null) {
            u0.a(snsAdClick, 21);
            x0.x0(snsAdClick);
        }
        SnsMethodCalculate.markEndTimeMs("afterAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.avatar.impl.AdCanvasAvatarAction");
    }
}
