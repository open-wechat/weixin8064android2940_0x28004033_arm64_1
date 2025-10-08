package ah1;

import com.tencent.mm.plugin.backup.roambackup.impl.RoamBackupActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f3515d;

    public v0(boolean z16) {
        this.f3515d = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakReference weakReference = RoamBackupActivity.f87208w;
        WeakReference weakReference2 = RoamBackupActivity.f87208w;
        RoamBackupActivity roamBackupActivity = weakReference2 != null ? (RoamBackupActivity) weakReference2.get() : null;
        if (roamBackupActivity != null) {
            if (this.f3515d) {
                roamBackupActivity.getWindow().addFlags(128);
            } else {
                roamBackupActivity.getWindow().clearFlags(128);
            }
        }
    }
}
