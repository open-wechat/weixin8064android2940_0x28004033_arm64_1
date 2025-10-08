package fh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class l0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoamLiteTaskDetailUI f229266d;

    public l0(RoamLiteTaskDetailUI roamLiteTaskDetailUI) {
        this.f229266d = roamLiteTaskDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WeakReference weakReference = RoamLiteTaskDetailUI.f87286p;
        this.f229266d.M6();
        return true;
    }
}
