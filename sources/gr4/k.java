package gr4;

import android.widget.ProgressBar;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;

/* loaded from: classes10.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoveryToolsUI f255521d;

    public k(RecoveryToolsUI recoveryToolsUI) {
        this.f255521d = recoveryToolsUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProgressBar progressBar = this.f255521d.f181724g;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("saveLogToDownloadDirProgressBar");
            throw null;
        }
    }
}
