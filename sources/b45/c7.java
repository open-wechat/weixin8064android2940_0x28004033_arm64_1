package b45;

import android.os.Message;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;

/* loaded from: classes9.dex */
public class c7 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f12007a;

    public c7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f12007a = shareImageSelectorUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f12007a.finish();
    }
}
