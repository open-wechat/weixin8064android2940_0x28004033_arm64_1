package gr4;

import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import com.tencent.recovery.wx.R;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoveryToolsUI f255496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ File f255497e;

    public a(RecoveryToolsUI recoveryToolsUI, File file) {
        this.f255496d = recoveryToolsUI;
        this.f255497e = file;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        StringBuilder sb6 = new StringBuilder();
        RecoveryToolsUI recoveryToolsUI = this.f255496d;
        sb6.append(recoveryToolsUI.getPackageName());
        sb6.append(".external.recovery.logprovider");
        Uri uriForFile = FileProvider.getUriForFile(recoveryToolsUI, sb6.toString(), this.f255497e);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/zip");
        intent.addFlags(1);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        Intent intentCreateChooser = Intent.createChooser(intent, recoveryToolsUI.getString(R.string.recovery_forward_logs));
        RecoveryToolsUI recoveryToolsUI2 = this.f255496d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentCreateChooser);
        Collections.reverse(arrayList);
        ie0.a.d(recoveryToolsUI2, arrayList.toArray(), "com/tencent/mm/recovery/ui/RecoveryToolsUI$initForwardLogs$1$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        recoveryToolsUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(recoveryToolsUI2, "com/tencent/mm/recovery/ui/RecoveryToolsUI$initForwardLogs$1$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
