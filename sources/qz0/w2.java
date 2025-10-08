package qz0;

import android.widget.TextView;
import com.tencent.mm.plugin.account.bind.ui.BindMobileVerifyUI;

/* loaded from: classes7.dex */
public class w2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMobileVerifyUI f341157d;

    public w2(BindMobileVerifyUI bindMobileVerifyUI) {
        this.f341157d = bindMobileVerifyUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        BindMobileVerifyUI bindMobileVerifyUI = this.f341157d;
        TextView textView = bindMobileVerifyUI.f68822m;
        if (textView == null) {
            return true;
        }
        textView.post(new x2(bindMobileVerifyUI));
        return true;
    }
}
