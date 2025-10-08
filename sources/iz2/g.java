package iz2;

import android.widget.CompoundButton;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public final class g implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275211a;

    public g(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        this.f275211a = kidsWatchRegGetInfoUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        kotlin.jvm.internal.o.g(compoundButton, "<anonymous parameter 0>");
        int i16 = KidsWatchRegGetInfoUI.f134664u;
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275211a;
        if (!x8.K0(kidsWatchRegGetInfoUI.K6().f234347n.getText().toString()) && !x8.K0(kidsWatchRegGetInfoUI.K6().f234346m.getText().toString()) && z16) {
            kidsWatchRegGetInfoUI.K6().f234348o.setEnabled(z16);
        }
        if (z16) {
            return;
        }
        kidsWatchRegGetInfoUI.K6().f234348o.setEnabled(z16);
    }
}
