package um3;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class k implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374365d;

    public k(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374365d = rtosWatchLoginUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        boolean z16 = false;
        if (bundle != null && bundle.getBoolean("result", false)) {
            z16 = true;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = bundle != null ? bundle.getString("device_name") : null;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "checkChannelReady " + z16, null);
        RtosWatchLoginUI rtosWatchLoginUI = this.f374365d;
        if (z16) {
            rtosWatchLoginUI.I.sendEmptyMessage(1005);
            rtosWatchLoginUI.I.postUI(new j(rtosWatchLoginUI, h0Var));
            return;
        }
        rtosWatchLoginUI.f149272z = 2;
        Message message = new Message();
        message.what = 1004;
        message.arg1 = rtosWatchLoginUI.f149272z;
        rtosWatchLoginUI.I.sendMessage(message);
    }
}
