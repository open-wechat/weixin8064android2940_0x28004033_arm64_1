package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sendtowework.ImgData;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f78391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f78392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v9 f78393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f78394g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f78395h;

    public u0(Activity activity, x0 x0Var, v9 v9Var, q0 q0Var, com.tencent.mm.plugin.appbrand.y yVar) {
        this.f78391d = activity;
        this.f78392e = x0Var;
        this.f78393f = v9Var;
        this.f78394g = q0Var;
        this.f78395h = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.f78391d;
        ue.h hVarA = ue.h.a(activity);
        v9 v9Var = this.f78393f;
        x0 x0Var = this.f78392e;
        hVarA.f(new t0(x0Var, v9Var));
        Intent intent = new Intent();
        q0 q0Var = this.f78394g;
        intent.putExtra("Retr_File_Name", q0Var.f78351g);
        intent.putExtra("scene_from", 19);
        intent.putExtra("Retr_Compress_Type", q0Var.f78350f);
        intent.putExtra("Retr_Msg_Type", 0);
        intent.putExtra("Retr_show_success_tips", false);
        intent.putExtra("wxaInfo", q0Var.f78352h);
        com.tencent.mm.plugin.appbrand.y yVar = this.f78395h;
        intent.putExtra("KSendWording", yVar.getF139119d().getResources().getString(R.string.a4x));
        if (yVar.getRuntime() instanceof k6) {
            com.tencent.mm.plugin.appbrand.page.u2 currentPage = yVar.getRuntime().d0().getCurrentPage();
            intent.putExtra("shareImageCurrentPath", currentPage != null ? currentPage.getCurrentUrl() : null);
        }
        intent.putExtra("shareImageCurrentAppId", yVar.getAppId());
        intent.putExtra("shareImageSrc", q0Var.f78351g);
        intent.putExtra("from_scene_forward_to_wework", 6);
        intent.putExtra("content_type_forward_to_wework", 2);
        intent.putExtra("Select_Data_Send_To_WeWork", new ImgData(q0Var.f78351g));
        intent.putExtra("Select_Conv_User", q0Var.f78348d);
        oq4.l.v(activity, ".ui.transmit.MsgRetransmitUI", intent, x0Var.f78429g);
    }
}
