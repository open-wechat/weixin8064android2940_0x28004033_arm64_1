package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sendtowework.ImgData;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f78279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v9 f78280e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f78281f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f78282g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n0 f78283h;

    public m0(n0 n0Var, Activity activity, v9 v9Var, String str, boolean z16) {
        this.f78283h = n0Var;
        this.f78279d = activity;
        this.f78280e = v9Var;
        this.f78281f = str;
        this.f78282g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity = this.f78279d;
        ue.h.a(activity).f(new l0(this));
        Intent intent = new Intent();
        String str = this.f78281f;
        intent.putExtra("Retr_File_Name", str);
        intent.putExtra("scene_from", 19);
        n0 n0Var = this.f78283h;
        intent.putExtra("Retr_Compress_Type", n0Var.f78298d);
        intent.putExtra("Retr_Msg_Type", 0);
        intent.putExtra("Retr_show_success_tips", false);
        intent.putExtra("wxaInfo", n0Var.f78299e);
        intent.putExtra("weAppSourceUserName", n0Var.f78300f);
        intent.putExtra("Select_Conv_User", n0Var.f78301g);
        if (this.f78282g) {
            ((v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class))).fa(intent, n0Var.f78297c);
        }
        String appId = n0Var.f78295a.getAppId();
        String currentUrl = n0Var.f78295a.getRuntime() instanceof k6 ? n0Var.f78295a.getRuntime().d0().getCurrentPage().getCurrentUrl() : "";
        intent.putExtra("shareImageCurrentAppId", appId);
        intent.putExtra("shareImageCurrentPath", currentUrl);
        intent.putExtra("shareImageSrc", n0Var.f78302h);
        intent.putExtra("from_scene_forward_to_wework", 6);
        intent.putExtra("content_type_forward_to_wework", 2);
        intent.putExtra("Select_Data_Send_To_WeWork", new ImgData(str));
        oq4.l.v(activity, ".ui.transmit.MsgRetransmitUI", intent, n0Var.f78303i.f78305g);
    }
}
