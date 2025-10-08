package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerXLogUI;

/* loaded from: classes.dex */
public final class j6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXLogUI f24861d;

    public j6(RepairerXLogUI repairerXLogUI) {
        this.f24861d = repairerXLogUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.c();
        com.tencent.mm.sdk.platformtools.o2 o2Var = com.tencent.mm.sdk.platformtools.m2.f182329b;
        if (o2Var != null) {
            o2Var.moveLogsFromCacheDirToLogDir();
        }
        RepairerXLogUI repairerXLogUI = this.f24861d;
        repairerXLogUI.runOnUiThread(new i6(repairerXLogUI));
    }
}
