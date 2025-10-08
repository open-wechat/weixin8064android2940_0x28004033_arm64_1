package fh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoamLiteTaskDetailUI f229264d;

    public k0(RoamLiteTaskDetailUI roamLiteTaskDetailUI) {
        this.f229264d = roamLiteTaskDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WeakReference weakReference = RoamLiteTaskDetailUI.f87286p;
        RoamLiteTaskDetailUI roamLiteTaskDetailUI = this.f229264d;
        roamLiteTaskDetailUI.M6();
        roamLiteTaskDetailUI.P6(roamLiteTaskDetailUI.f87290h ? "roamLiteStartRestoreResult" : "roamLiteStartBackupResult", 1, roamLiteTaskDetailUI.f87287e);
        return true;
    }
}
