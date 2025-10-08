package gr4;

import android.widget.TextView;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import com.tencent.recovery.wx.R;
import kotlin.jvm.internal.h0;

/* loaded from: classes10.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoveryToolsUI f255517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f255518e;

    public i(RecoveryToolsUI recoveryToolsUI, h0 h0Var) {
        this.f255517d = recoveryToolsUI;
        this.f255518e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecoveryToolsUI recoveryToolsUI = this.f255517d;
        TextView textView = recoveryToolsUI.f181725h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("saveLogToDownloadDirStatus");
            throw null;
        }
        textView.setText(this.f255518e.f292782d != null ? recoveryToolsUI.getString(R.string.recovery_msg_success) : recoveryToolsUI.getString(R.string.recovery_msg_no_logs));
        textView.setTextColor(recoveryToolsUI.getColor(R.color.recovery_hint_green));
        TextView textView2 = recoveryToolsUI.f181726i;
        if (textView2 != null) {
            textView2.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("saveLogToDownloadDirError");
            throw null;
        }
    }
}
