package um3;

import android.widget.CompoundButton;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class y implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ RtosWatchLoginUI f374388a;

    public y(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374388a = rtosWatchLoginUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        RtosWatchLoginUI rtosWatchLoginUI = this.f374388a;
        rtosWatchLoginUI.A = z16;
        rtosWatchLoginUI.P6();
    }
}
