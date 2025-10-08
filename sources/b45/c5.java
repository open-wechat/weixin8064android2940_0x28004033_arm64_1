package b45;

import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class c5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12003d;

    public c5(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        this.f12003d = sendAppMessageWrapperUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Throwable {
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12003d;
        if (sendAppMessageWrapperUI.getWindow() != null && sendAppMessageWrapperUI.getWindow().getDecorView() != null && sendAppMessageWrapperUI.getWindow().getDecorView().getWindowToken() != null) {
            SendAppMessageWrapperUI.K6(sendAppMessageWrapperUI);
            return false;
        }
        int i16 = sendAppMessageWrapperUI.f197669v;
        if (i16 >= 10) {
            return false;
        }
        sendAppMessageWrapperUI.f197669v = i16 + 1;
        return true;
    }
}
