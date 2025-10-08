package pr3;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.helper.halfscreen.MediaObjectList;
import com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import uq3.j1;
import wq4.nk5;
import wq4.q84;
import wq4.s2;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public ProgressDialog f330333a;

    public static final void a(p pVar) {
        SnsMethodCalculate.markStartTimeMs("access$dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
        ProgressDialog progressDialog = pVar.f330333a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        pVar.f330333a = null;
        SnsMethodCalculate.markEndTimeMs("dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
        SnsMethodCalculate.markEndTimeMs("access$dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
    }

    public final Intent b(View v16, TimeLineObject timeLineObject, int i16, String str, String str2, String str3, int i17) {
        int i18;
        SnsMethodCalculate.markStartTimeMs("createHalfScreenIntent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(timeLineObject, "timeLineObject");
        Intent intent = new Intent();
        intent.putExtra("timeline_material_outer_index", i16);
        intent.putExtra("ad_id", str);
        intent.putExtra("ad_uxInfo", str2);
        intent.putExtra("ad_snsId", str3);
        intent.putExtra("ad_source", i17);
        intent.putExtra("ad_half_screen_click_time", System.currentTimeMillis());
        LinkedList mediaObjList = timeLineObject.ContentObj.f408750h;
        char c16 = 1;
        char c17 = 0;
        if (mediaObjList == null || mediaObjList.isEmpty()) {
            m2.e("AdHalfScreenJumpHelper", "mediaList is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("createHalfScreenIntent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("parseMediaListToArrayList", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialParseHelper$Companion");
        kotlin.jvm.internal.o.g(mediaObjList, "mediaObjList");
        ArrayList arrayList = new ArrayList();
        Iterator it = mediaObjList.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(((q84) it.next()).toByteArray());
            } catch (IOException e16) {
                m2.e("AdHalfScreenMultipleMaterialParseHelper", "parseMediaListToArrayList, e is " + e16, null);
            }
        }
        MediaObjectList mediaObjectList = new MediaObjectList(arrayList);
        SnsMethodCalculate.markEndTimeMs("parseMediaListToArrayList", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialParseHelper$Companion");
        if (mediaObjectList.a().isEmpty()) {
            m2.e("AdHalfScreenJumpHelper", "mediaObjectList is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("createHalfScreenIntent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
            return null;
        }
        intent.putExtra("media_list", mediaObjectList);
        Object tag = v16.getTag(R.id.twz);
        ArrayList arrayList2 = tag instanceof ArrayList ? (ArrayList) tag : null;
        if ((arrayList2 == null || arrayList2.isEmpty()) || mediaObjectList.a().size() != arrayList2.size()) {
            m2.e("AdHalfScreenJumpHelper", "viewPositionAndSizeList is error", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 29);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            arrayList2.clear();
            int size = mediaObjectList.a().size();
            int i19 = 0;
            while (i19 < size) {
                SnsMethodCalculate.markStartTimeMs("addViewSizeAndPositionInList", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialParseHelper$Companion");
                int[] iArr = new int[2];
                if (oj.y()) {
                    v16.getLocationOnScreen(iArr);
                } else {
                    v16.getLocationInWindow(iArr);
                }
                arrayList2.add(new ViewPositionAndSize(iArr[c17], iArr[c16], v16.getWidth(), v16.getHeight()));
                SnsMethodCalculate.markEndTimeMs("addViewSizeAndPositionInList", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialParseHelper$Companion");
                i19++;
                c16 = 1;
                c17 = 0;
            }
            if (arrayList2.isEmpty() || mediaObjectList.a().size() != arrayList2.size()) {
                m2.e("AdHalfScreenJumpHelper", "viewPositionAndSizeList is empty, or dataList size is not equals viewPositionAndSizeList size", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 30);
                SnsMethodCalculate.markEndTimeMs("createHalfScreenIntent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                return null;
            }
            i18 = 0;
        } else {
            i18 = 0;
        }
        intent.putExtra("view_position_and_size_list", (Parcelable[]) arrayList2.toArray(new ViewPositionAndSize[i18]));
        SnsMethodCalculate.markEndTimeMs("createHalfScreenIntent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
        return intent;
    }

    public final void c(View view, AdClickActionInfo adClickActionInfo, Context context, SnsInfo snsInfo, SnsAdClick snsAdClick, int i16, String str, String str2, String str3, int i17, String str4) {
        String str5;
        SnsMethodCalculate.markStartTimeMs("jumpH5", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
        kotlin.jvm.internal.o.g(snsAdClick, "snsAdClick");
        if (!(view == null)) {
            if (!(adClickActionInfo == null)) {
                if (!(snsInfo == null)) {
                    TimeLineObject timeLine = snsInfo.getTimeLine();
                    kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
                    m2.j("AdHalfScreenJumpHelper", "jumpH5, snsId is " + str3 + ", uxInfo is " + str + ", aid is " + str2, null);
                    if (!(context instanceof MMActivity)) {
                        SnsMethodCalculate.markEndTimeMs("jumpH5", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                        return;
                    }
                    if (!(str == null || str.length() == 0)) {
                        if (!(str3 == null || str3.length() == 0)) {
                            Intent intentB = b(view, timeLine, i16, str2, str, str3, i17);
                            if (intentB == null) {
                                SnsMethodCalculate.markEndTimeMs("jumpH5", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                                return;
                            }
                            SnsMethodCalculate.markStartTimeMs("updateHalfScreenH5Intent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            String strB = "";
                            if (adClickActionInfo == null) {
                                SnsMethodCalculate.markEndTimeMs("updateHalfScreenH5Intent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            } else {
                                String strB2 = adClickActionInfo.f152823c;
                                m2.j("AdHalfScreenJumpHelper", "updateHalfScreenH5Intent, url is " + strB2 + ", source is " + i17 + ", snsInfo is " + snsInfo + ", notAppendParamsToActionLink is " + adClickActionInfo.f152829f, null);
                                if (strB2 == null || strB2.length() == 0) {
                                    SnsMethodCalculate.markEndTimeMs("updateHalfScreenH5Intent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                                } else {
                                    ADInfo adInfo = snsInfo.getAdInfo(i17);
                                    if (adInfo != null) {
                                        String uxInfo = adInfo.uxInfo;
                                        kotlin.jvm.internal.o.f(uxInfo, "uxInfo");
                                        int i18 = adClickActionInfo.f152821b;
                                        if ((i18 == 0 || i18 == 5) && adClickActionInfo.f152829f) {
                                            kotlin.jvm.internal.o.d(strB2);
                                        } else {
                                            String strY = pw3.l0.y(uxInfo);
                                            String strI = pw3.l0.I(uxInfo);
                                            if (!(strY.length() == 0)) {
                                                if (!(strI.length() == 0)) {
                                                    strB = ka.b(strB2, "traceid=" + strI + "&aid=" + strY);
                                                    kotlin.jvm.internal.o.f(strB, "appendUri(...)");
                                                }
                                            }
                                            strB2 = pw3.x0.b(strB, adInfo.uxInfo);
                                            kotlin.jvm.internal.o.f(strB2, "appendAdUxInfo(...)");
                                        }
                                        String strE = hr3.a.e(strB2);
                                        kotlin.jvm.internal.o.f(strE, "usePrefetch(...)");
                                        intentB.putExtra("KsnsViewId", adInfo.viewId);
                                        pw3.x0.c(intentB, adInfo.uxInfo);
                                        m2.j("AdHalfScreenJumpHelper", "updateHalfScreenH5Intent, updateUrl is " + strE + ", uxInfo is " + uxInfo, null);
                                        str5 = strE;
                                        strB = uxInfo;
                                    } else {
                                        m2.e("AdHalfScreenJumpHelper", "updateHalfScreenH5Intent, adInfo is null", null);
                                        str5 = "";
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putParcelable("KSnsAdTag", snsAdClick);
                                    bundle.putString("key_snsad_statextstr", snsInfo.getTimeLine().statExtStr);
                                    if (strB.length() > 0) {
                                        bundle.putString("KAnsUxInfo", strB);
                                    }
                                    intentB.putExtra("jsapiargs", bundle);
                                    intentB.putExtra("rawUrl", str5);
                                    intentB.putExtra("useJs", true);
                                    intentB.putExtra("srcUsername", snsInfo.field_userName);
                                    intentB.putExtra("stastic_scene", 15);
                                    String str6 = "sns_" + pw3.x0.t0(snsInfo.field_snsId);
                                    intentB.putExtra("KPublisherId", str6);
                                    intentB.putExtra("pre_username", snsInfo.field_userName);
                                    intentB.putExtra("prePublishId", str6);
                                    intentB.putExtra("preUsername", snsInfo.field_userName);
                                    if (i17 == 0) {
                                        pw3.x0.a(intentB, 81);
                                    } else {
                                        pw3.x0.a(intentB, 82);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("updateHalfScreenH5Intent", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                                    strB = str5;
                                }
                            }
                            intentB.putExtra("can_show_common_more_btn", adClickActionInfo.f152831g);
                            intentB.putExtra("h5_url", strB);
                            intentB.putExtra("is_half_screen_height_assigned", 0);
                            intentB.putExtra("scroll_to_top", 1);
                            intentB.putExtra("click_action_type", adClickActionInfo.f152821b);
                            intentB.putExtra("half_screen_min_height_percent", adClickActionInfo.f152827e);
                            intentB.setClass(context, AdHalfScreenPageUI.class);
                            MMActivity mMActivity = (MMActivity) context;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(intentB);
                            Collections.reverse(arrayList);
                            ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenJumpHelper", "jumpH5", "(Landroid/view/View;Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;Landroid/content/Context;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/modelsns/SnsAdClick;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            mMActivity.startActivity((Intent) arrayList.get(0));
                            ie0.a.f(mMActivity, "com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenJumpHelper", "jumpH5", "(Landroid/view/View;Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;Landroid/content/Context;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/modelsns/SnsAdClick;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            mMActivity.overridePendingTransition(0, 0);
                            SnsMethodCalculate.markEndTimeMs("jumpH5", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            return;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("jumpH5", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                    return;
                }
            }
        }
        m2.e("AdHalfScreenJumpHelper", "jumpH5, click view or clickActionInfo or snsInfo is null", null);
        SnsMethodCalculate.markEndTimeMs("jumpH5", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
    }

    public final void d(View view, AdClickActionInfo adClickActionInfo, MMActivity activity, SnsInfo snsInfo, int i16, String str, String str2, String str3, int i17, String str4) {
        SnsMethodCalculate.markStartTimeMs("openHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
        kotlin.jvm.internal.o.g(activity, "activity");
        if (!(view == null)) {
            if (!(adClickActionInfo == null)) {
                if (!(snsInfo == null)) {
                    j1 j1Var = adClickActionInfo.f152860u0;
                    if (j1Var == null) {
                        m2.e("AdHalfScreenJumpHelper", "openHalfScreenWeComProfile, qrInfo is null", null);
                        SnsMethodCalculate.markEndTimeMs("openHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                        return;
                    }
                    m2.j("AdHalfScreenJumpHelper", "openHalfScreenWeComProfile and qrUrl is " + j1Var.a() + ", snsId is " + str3 + ", uxInfo is " + str + ", aid is " + str2, null);
                    String strA = j1Var.a();
                    if (strA == null || strA.length() == 0) {
                        SnsMethodCalculate.markEndTimeMs("openHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                        return;
                    }
                    TimeLineObject timeLine = snsInfo.getTimeLine();
                    kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
                    if (!(str == null || str.length() == 0)) {
                        if (!(str3 == null || str3.length() == 0)) {
                            Intent intentB = b(view, timeLine, i16, str2, str, str3, i17);
                            if (intentB == null) {
                                SnsMethodCalculate.markEndTimeMs("openHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                                return;
                            }
                            int i18 = adClickActionInfo.f152821b;
                            SnsMethodCalculate.markStartTimeMs("doHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            nk5 nk5Var = new nk5();
                            s2 s2Var = new s2();
                            s2Var.f409519d = (i17 == 0 || i17 == 1 || i17 == 2) ? 1 : 0;
                            s2Var.f409520e = pw3.x0.E0(str2);
                            nk5Var.f405725h = s2Var;
                            m2.j("AdHalfScreenJumpHelper", "doHalfScreenWeComProfile, qrUrl is " + j1Var.a() + ", long type aid is " + nk5Var.f405725h.f409520e + ", source is " + i17, null);
                            o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
                            String strA2 = j1Var.a();
                            ((n60.k) b0Var).getClass();
                            ox0.e0 e0Var = new ox0.e0(strA2, 10, nk5Var);
                            String string = activity.getString(R.string.f48947ly3);
                            kotlin.jvm.internal.o.f(string, "getString(...)");
                            SnsMethodCalculate.markStartTimeMs("showTipsDialog$default", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            SnsMethodCalculate.markStartTimeMs("showTipsDialog", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            ProgressDialog progressDialog = this.f330333a;
                            if (progressDialog != null) {
                                progressDialog.dismiss();
                            }
                            this.f330333a = tw4.e1.P(activity, "", string, true, true, new o(null));
                            SnsMethodCalculate.markEndTimeMs("showTipsDialog", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            SnsMethodCalculate.markEndTimeMs("showTipsDialog$default", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            if (Build.VERSION.SDK_INT >= 29) {
                                activity.registerActivityLifecycleCallbacks(new j(this));
                            }
                            us4.i.c(new LifecycleScope("doHalfScreenWeComProfile", activity, 0, 4, null), null, new l(this, e0Var, intentB, i18, activity, str, str3, str2, i17, j1Var, str4, null), 1, null);
                            SnsMethodCalculate.markEndTimeMs("doHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            SnsMethodCalculate.markEndTimeMs("openHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                            return;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("openHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
                    return;
                }
            }
        }
        m2.e("AdHalfScreenJumpHelper", "openHalfScreenWeComProfile, click view or clickActionInfo or snsInfo is null", null);
        SnsMethodCalculate.markEndTimeMs("openHalfScreenWeComProfile", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper");
    }
}
