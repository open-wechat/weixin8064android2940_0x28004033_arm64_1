package iz2;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegMobileVerifyUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class r implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegMobileVerifyUI f275223d;

    public r(KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI) {
        this.f275223d = kidsWatchRegMobileVerifyUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        int i16 = KidsWatchRegMobileVerifyUI.f134678t;
        this.f275223d.K6().f234353d.setEnabled(!x8.K0(s16.toString()));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
