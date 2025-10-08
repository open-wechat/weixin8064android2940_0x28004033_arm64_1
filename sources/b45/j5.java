package b45;

import android.os.Bundle;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class j5 implements j2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12157a;

    public j5(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        this.f12157a = sendAppMessageWrapperUI;
    }

    @Override // b45.j2
    public void a(String str, boolean z16) {
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12157a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendAppMessageWrapperUI", "thumb img CDN upload fail!", null);
            com.tencent.mm.pluginsdk.model.app.d5.c(sendAppMessageWrapperUI, com.tencent.mm.pluginsdk.model.app.d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), -1), true, false);
            sendAppMessageWrapperUI.finish();
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("music_mv_cover_url", str);
            int i16 = SendAppMessageWrapperUI.C;
            sendAppMessageWrapperUI.U6(true, true, bundle);
        }
    }
}
