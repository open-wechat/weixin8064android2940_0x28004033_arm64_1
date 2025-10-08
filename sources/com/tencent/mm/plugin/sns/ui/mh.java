package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.SnsReDownloadEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class mh {

    /* renamed from: c, reason: collision with root package name */
    public static final List f159924c = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public final List f159925a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Activity f159926b;

    public mh(Activity activity) {
        this.f159926b = activity;
    }

    public static boolean a(String str, int i16, List list) {
        SnsMethodCalculate.markStartTimeMs("initDataMediaList", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(str);
        if (snsInfoB == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[initDataMediaList] snsinfo is null! localId:%s index:%ss", str, Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("initDataMediaList", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return false;
        }
        TimeLineObject timeLine = snsInfoB.getTimeLine();
        r50 r50Var = timeLine.ContentObj;
        if (r50Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[initDataMediaList] timeline.ContentObj is null!", null);
            SnsMethodCalculate.markEndTimeMs("initDataMediaList", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return false;
        }
        if (r50Var.f408750h.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[initDataMediaList] timeline.ContentObj.MediaObjList.size() == 0", null);
            SnsMethodCalculate.markEndTimeMs("initDataMediaList", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return false;
        }
        list.clear();
        Iterator it = timeLine.ContentObj.f408750h.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            q84 q84Var = (q84) it.next();
            list.add(q84Var);
            if (i16 == i17 && !com.tencent.mm.plugin.sns.model.l4.Na().A(q84Var)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[initDataMediaList] is not exists", null);
                if (fz3.d.f234378a.h()) {
                    SnsReDownloadEvent snsReDownloadEvent = new SnsReDownloadEvent();
                    snsReDownloadEvent.f52171g.f213544a = pw3.x0.t0(snsInfoB.field_snsId);
                    snsReDownloadEvent.e();
                }
                SnsMethodCalculate.markEndTimeMs("initDataMediaList", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
                return false;
            }
            i17++;
        }
        SnsMethodCalculate.markEndTimeMs("initDataMediaList", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        return true;
    }

    public static void c(Activity activity, Intent intent, SnsInfo snsInfo, qh qhVar, int i16, int i17, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        SnsMethodCalculate.markStartTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] intent is null!", null);
            SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        if (k4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] snsContext is null!", null);
            SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] info is null!", null);
            SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        rg0.j1.i();
        if (!rg0.j1.u().l()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] is not SDCardAvailable", null);
            SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        String str = qhVar.f160373a;
        int i18 = qhVar.f160374b;
        int i19 = qhVar.f160375c;
        r50 r50Var = snsInfo.getTimeLine().ContentObj;
        if (r50Var == null || r50Var.f408750h.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] is ContentObj null", null);
            SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        if (k4Var.a() != null) {
            k4Var.a().v(snsInfo);
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        q84 q84Var = i18 < timeLine.ContentObj.f408750h.size() ? (q84) timeLine.ContentObj.f408750h.get(i18) : new q84();
        if (!com.tencent.mm.plugin.sns.model.l4.Na().A(q84Var)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] media[%s] is illegal", Integer.valueOf(q84Var.f408116s));
            SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        if (i16 == 1) {
            tv0.w.d(716);
        } else {
            tv0.w.c(716);
        }
        pw3.x0.V(snsInfo);
        snsInfo.isAd();
        snsInfo.getUxinfo();
        String str2 = q84Var.f408099d;
        timeLine.ContentObj.f408750h.size();
        tv0.w wVarD = i16 == 1 ? tv0.w.d(744) : tv0.w.c(744);
        pw3.x0.V(snsInfo);
        snsInfo.isAd();
        snsInfo.getUxinfo();
        wVarD.g(intent);
        intent.putExtra("sns_soon_enter_photoedit_ui", true);
        intent.putExtra("sns_gallery_localId", str);
        intent.putExtra("sns_gallery_position", i18);
        intent.putExtra("sns_position", i19);
        intent.putExtra("sns_gallery_showtype", 1);
        intent.putExtra("K_ad_scene", i16);
        intent.putExtra("K_ad_source", i17);
        intent.putExtra("k_is_from_sns_main_timeline", true);
        if (i16 == -1) {
            intent.putExtra("key_from_scene", 3);
        } else if (i16 == 1) {
            intent.putExtra("key_from_scene", 1);
        } else if (i16 == 2) {
            intent.putExtra("key_from_scene", 2);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", 3);
        bundle.putString("stat_msg_id", "sns_" + pw3.x0.t0(snsInfo.field_snsId));
        bundle.putString("stat_send_msg_user", snsInfo.getUserName());
        bundle.putInt("pay_qrcode_session_type", 3);
        bundle.putString("pay_qrcode_session_name", snsInfo.getUserName());
        bundle.putString("pay_qrcode_timeline_objid", pw3.x0.t0(snsInfo.field_snsId));
        bundle.putString("pay_qrcode_sender_username", snsInfo.getUserName());
        intent.putExtra("_stat_obj", bundle);
        SnsBrowseUI.l7(activity, intent, null);
        SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
    }

    public void b(q84 q84Var, String str, int i16, long j16, int[] iArr, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("showCommentImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsImageDialogShowerMgr", "showCommentImg", new Object[0]);
        rg0.j1.i();
        if (!rg0.j1.u().l()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] isSDCardAvailable:false", null);
            SnsMethodCalculate.markEndTimeMs("showCommentImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 8);
        try {
            intent.putExtra("K_media_obj", q84Var.toByteArray());
        } catch (Exception unused) {
        }
        intent.putExtra("sns_gallery_showtype", 1);
        intent.putExtra("K_ad_scene", 8);
        intent.putExtra("K_source", 8);
        intent.putExtra("K_ad_source", i16);
        intent.putExtra("sns_gallery_userName", str);
        int i19 = iArr[0];
        int i26 = iArr[1];
        intent.putExtra("sns_gallery_thumb_location", new Rect(i19, i26, i17 + i19, i18 + i26));
        intent.putExtra("sns_ad_exposure_start_time", j16);
        SnsBrowseUI.l7(this.f159926b, intent, null);
        SnsMethodCalculate.markEndTimeMs("showCommentImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
    }

    public void d(View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        SnsMethodCalculate.markStartTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        e(view, i16, i17, null, 0L, false, 0);
        SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
    }

    public void e(View view, int i16, int i17, com.tencent.mm.plugin.sns.model.s7 s7Var, long j16, boolean z16, int i18) {
        String str;
        String str2;
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsImageDialogShowerMgr", "showImg", new Object[0]);
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] view is null! scene:%s", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof qh) {
            qh qhVar = (qh) tag;
            String str5 = qhVar.f160373a;
            int i19 = qhVar.f160374b;
            int i26 = qhVar.f160375c;
            SnsMethodCalculate.markStartTimeMs("isForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
            boolean z17 = qhVar.f160377e == 2;
            SnsMethodCalculate.markEndTimeMs("isForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
            List list = this.f159925a;
            if (!a(str5, i19, list)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] initDataMediaList, localId:%s position:%s", str5, Integer.valueOf(i19));
                SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
                return;
            }
            rg0.j1.i();
            if (!rg0.j1.u().l()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] isSDCardAvailable:false", null);
                SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
                return;
            }
            SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(str5);
            if (!a(str5, i19, list)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] initDataMediaList, localId:%s position:%s", str5, Integer.valueOf(i19));
                SnsMethodCalculate.markEndTimeMs("showImg", "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr");
                return;
            }
            Intent intent = new Intent();
            if (snsInfoB != null) {
                if (s7Var != null) {
                    s7Var.a().v(snsInfoB);
                }
                TimeLineObject timeLine = snsInfoB.getTimeLine();
                q84 q84Var = qhVar.f160374b < timeLine.ContentObj.f408750h.size() ? (q84) timeLine.ContentObj.f408750h.get(qhVar.f160374b) : new q84();
                if (i16 == 1) {
                    tv0.w.d(716);
                } else {
                    tv0.w.c(716);
                }
                pw3.x0.V(snsInfoB);
                snsInfoB.isAd();
                snsInfoB.getUxinfo();
                String str6 = q84Var.f408099d;
                timeLine.ContentObj.f408750h.size();
                tv0.w wVarD = i16 == 1 ? tv0.w.d(744) : tv0.w.c(744);
                pw3.x0.V(snsInfoB);
                snsInfoB.isAd();
                snsInfoB.getUxinfo();
                wVarD.g(intent);
                Bundle bundle = new Bundle();
                bundle.putInt("stat_scene", 3);
                StringBuilder sb6 = new StringBuilder("sns_");
                str3 = "showImg";
                str4 = "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr";
                sb6.append(pw3.x0.t0(snsInfoB.field_snsId));
                bundle.putString("stat_msg_id", sb6.toString());
                bundle.putString("stat_send_msg_user", snsInfoB.getUserName());
                bundle.putInt("pay_qrcode_session_type", 3);
                bundle.putString("pay_qrcode_sender_username", snsInfoB.getUserName());
                bundle.putString("pay_qrcode_session_name", snsInfoB.getUserName());
                bundle.putString("pay_qrcode_timeline_objid", pw3.x0.t0(snsInfoB.field_snsId));
                intent.putExtra("_stat_obj", bundle);
            } else {
                str3 = "showImg";
                str4 = "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr";
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageDialogShowerMgr", "[showImg] info is null!", null);
            }
            int[] iArr = new int[2];
            if (com.tencent.mm.ui.oj.y()) {
                view.getLocationOnScreen(iArr);
            } else {
                view.getLocationInWindow(iArr);
            }
            int width = view.getWidth();
            int height = view.getHeight();
            if (i16 == -1) {
                intent.putExtra("k_is_from_sns_msg_ui", true);
            }
            if (i16 == -1) {
                intent.putExtra("key_from_scene", 3);
            } else if (i16 == 1) {
                intent.putExtra("key_from_scene", 1);
            } else if (i16 == 2) {
                intent.putExtra("key_from_scene", 2);
            }
            intent.putExtra("sns_gallery_localId", str5);
            intent.putExtra("sns_gallery_position", i19);
            intent.putExtra("sns_position", i26);
            intent.putExtra("sns_gallery_showtype", 1);
            intent.putExtra("K_ad_scene", i16);
            intent.putExtra("K_source", i16);
            intent.putExtra("K_ad_source", i17);
            intent.putExtra("k_is_from_sns_main_timeline", qhVar.f160376d);
            int i27 = iArr[0];
            int i28 = iArr[1];
            intent.putExtra("sns_gallery_thumb_location", new Rect(i27, i28, width + i27, height + i28));
            intent.putExtra("sns_ad_exposure_start_time", j16);
            intent.putExtra("k_forbid_access", z17);
            intent.putExtra("k_feedid_need_check_forbid_access", qhVar.f160378f);
            if (z16) {
                Activity activity = this.f159926b;
                int i29 = SnsBrowseUI.J1;
                SnsMethodCalculate.markStartTimeMs("startActivityForResult", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                intent.setClass(activity, SnsBrowseUI.class);
                SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i18));
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsBrowseUI", "startActivityForResult", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                SnsMethodCalculate.markEndTimeMs("startActivityForResult", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            } else {
                SnsBrowseUI.l7(this.f159926b, intent, null);
            }
            str = str3;
            str2 = str4;
        } else {
            str = "showImg";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr";
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
