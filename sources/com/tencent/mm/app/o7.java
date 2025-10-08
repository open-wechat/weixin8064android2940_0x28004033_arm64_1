package com.tencent.mm.app;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.x8;
import dl.mt;

/* loaded from: classes7.dex */
public class o7 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ WXMediaMessage f50981a;

    /* renamed from: b */
    public final /* synthetic */ String f50982b;

    /* renamed from: c */
    public final /* synthetic */ String f50983c;

    /* renamed from: d */
    public final /* synthetic */ String f50984d;

    /* renamed from: e */
    public final /* synthetic */ Activity f50985e;

    public o7(p7 p7Var, WXMediaMessage wXMediaMessage, String str, String str2, String str3, Activity activity) {
        this.f50981a = wXMediaMessage;
        this.f50982b = str;
        this.f50983c = str2;
        this.f50984d = str3;
        this.f50985e = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            com.tencent.mm.pluginsdk.model.app.t0.D(this.f50981a, this.f50982b, this.f50983c, this.f50984d, 3, null);
            if (!x8.K0(str)) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                String str2 = this.f50984d;
                mtVar.f213611a = str2;
                mtVar.f213612b = str;
                mtVar.f213613c = nt0.b2.A(str2);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            }
            Activity activity = this.f50985e;
            tw4.e1.S(activity, activity.getResources().getString(R.string.yi));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10910, "2");
        }
    }
}
