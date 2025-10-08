package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q70;

/* loaded from: classes4.dex */
public class e4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f158451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c4 f158452e;

    public e4(c4 c4Var, SnsInfo snsInfo) {
        this.f158452e = c4Var;
        this.f158451d = snsInfo;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$2");
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        c4 c4Var = this.f158452e;
        c4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doFootSheetCLick", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "request deal QBAR string", null);
        m04.l1 l1Var = c4Var.f158276h;
        if (l1Var != null && l1Var.g()) {
            c4Var.f158276h.d().t();
        }
        Bundle bundle = new Bundle();
        SnsInfo snsInfo = this.f158451d;
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        bundle.putString("stat_msg_id", "sns_" + pw3.x0.t0(snsInfo.field_snsId));
        bundle.putString("stat_chat_talker_username", snsInfo.field_userName);
        bundle.putString("stat_send_msg_user", snsInfo.field_userName);
        bundle.putInt("stat_scene", 3);
        bundle.putInt("pay_qrcode_session_type", 3);
        bundle.putString("pay_qrcode_session_name", snsInfo.field_userName);
        bundle.putString("pay_qrcode_sender_username", snsInfo.field_userName);
        bundle.putString("pay_qrcode_timeline_objid", strT0);
        SnsMethodCalculate.markStartTimeMs("DealQBarString", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "request deal QBAR string snsSvrId: %s", strT0);
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        Activity activity = (Activity) c4Var.f158272d;
        dl.s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = activity;
        ImageQBarDataBean imageQBarDataBean = c4Var.f158288w;
        s3Var.f214053a = imageQBarDataBean.f149281d;
        s3Var.f214055c = imageQBarDataBean.f149282e;
        s3Var.f214056d = imageQBarDataBean.f149283f;
        s3Var.f214061i = 38;
        s3Var.f214064l = bundle;
        s3Var.f214065m = imageQBarDataBean.f149289o;
        s3Var.f214067o = true;
        q70 q70Var = new q70();
        s3Var.f214068p = q70Var;
        q70Var.f408080e = strT0;
        SnsMethodCalculate.markStartTimeMs("addStatInfo4AppBrand", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        Bundle bundle2 = s3Var.f214064l;
        if (bundle2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "addStatInfo4AppBrand, statObj is null", null);
            bundle2 = new Bundle();
            s3Var.f214064l = bundle2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "addStatInfo4AppBrand, from sns", null);
        bundle2.putInt("LaunchCodeScene_ScanScene", 2);
        SnsMethodCalculate.markEndTimeMs("addStatInfo4AppBrand", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        dealQBarStrEvent.e();
        SnsMethodCalculate.markEndTimeMs("DealQBarString", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        SnsMethodCalculate.markEndTimeMs("doFootSheetCLick", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$2");
    }
}
