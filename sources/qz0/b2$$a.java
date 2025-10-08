package qz0;

import android.os.Bundle;
import com.tencent.mm.plugin.account.bind.ui.BindMobilePolicyUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final /* synthetic */ class b2$$a implements com.tencent.mm.ipcinvoker.r {
    @Override // com.tencent.mm.ipcinvoker.r
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i16 = BindMobilePolicyUI.D;
        if (bundle != null) {
            String string = bundle.getString("key_wording_cfg");
            if (x8.K0(string)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BindMobilePolicyUI", "checkAndStartBindPhoneGuidance config is empty", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new b2$$d(string));
        }
    }
}
