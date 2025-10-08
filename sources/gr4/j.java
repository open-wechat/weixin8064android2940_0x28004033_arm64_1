package gr4;

import android.widget.TextView;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import com.tencent.recovery.wx.R;

/* loaded from: classes10.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoveryToolsUI f255519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f255520e;

    public j(RecoveryToolsUI recoveryToolsUI, String str) {
        this.f255519d = recoveryToolsUI;
        this.f255520e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecoveryToolsUI recoveryToolsUI = this.f255519d;
        TextView textView = recoveryToolsUI.f181725h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("saveLogToDownloadDirStatus");
            throw null;
        }
        textView.setText(recoveryToolsUI.getString(R.string.recovery_msg_package_failed));
        textView.setTextColor(recoveryToolsUI.getColor(R.color.recovery_hint_red));
        TextView textView2 = recoveryToolsUI.f181726i;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("saveLogToDownloadDirError");
            throw null;
        }
        textView2.setText(this.f255520e);
        textView2.setVisibility(0);
    }
}
