package b45;

import android.os.Bundle;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class q5 implements ds2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f12276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12277b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12278c;

    public q5(SendAppMessageWrapperUI sendAppMessageWrapperUI, WXMediaMessage wXMediaMessage, String str) {
        this.f12278c = sendAppMessageWrapperUI;
        this.f12276a = wXMediaMessage;
        this.f12277b = str;
    }

    @Override // ds2.x
    public void a(boolean z16, String str, Bundle bundle) {
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12278c;
        if (z16) {
            sendAppMessageWrapperUI.f197673z = bundle.getBoolean("is_group_to_do");
            sendAppMessageWrapperUI.P6(this.f12276a, str, 0);
            com.tencent.mm.plugin.base.stub.e0.q(26);
        } else {
            SendAppMessageWrapperUI.L6(sendAppMessageWrapperUI);
        }
        String str2 = this.f12277b;
        if (str2.isEmpty()) {
            return;
        }
        com.tencent.mm.vfs.w6.h(str2);
    }
}
