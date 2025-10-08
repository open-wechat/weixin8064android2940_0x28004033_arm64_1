package b45;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class v4 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f12416a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12417b;

    public v4(SendAppMessageWrapperUI sendAppMessageWrapperUI, WXMediaMessage wXMediaMessage) {
        this.f12417b = sendAppMessageWrapperUI;
        this.f12416a = wXMediaMessage;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12417b;
        if (!z16) {
            SendAppMessageWrapperUI.L6(sendAppMessageWrapperUI);
            return;
        }
        int i17 = SendAppMessageWrapperUI.C;
        sendAppMessageWrapperUI.P6(this.f12416a, str, i16);
        com.tencent.mm.plugin.base.stub.e0.q(26);
    }
}
