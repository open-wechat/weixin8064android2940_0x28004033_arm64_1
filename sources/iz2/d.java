package iz2;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class d implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275207d;

    public d(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        this.f275207d = kidsWatchRegGetInfoUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        int i16 = KidsWatchRegGetInfoUI.f134664u;
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275207d;
        kidsWatchRegGetInfoUI.K6().f234348o.setEnabled((x8.K0(s16.toString()) || x8.J0(kidsWatchRegGetInfoUI.K6().f234346m.getText()) || !kidsWatchRegGetInfoUI.K6().f234344k.isChecked()) ? false : true);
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
