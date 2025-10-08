package la4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class i implements DialogInterface.OnDismissListener {
    public i(o oVar) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.Updater.PluginUpdater", "onDismiss.HdiffApk", null);
    }
}
