package jg1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.backup.backupmoveui.BackupUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.ui.MMWizardActivity;
import nt0.g9;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            if (((b4) ((u1) ((i3) j1.s(i3.class))).ma()).q0()) {
                g9.a();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupChooseBackupModeUI", e16, "", new Object[0]);
        }
        MMWizardActivity.O6(context, new Intent(context, (Class<?>) BackupUI.class));
    }
}
