package sh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartRestoringUI;

/* loaded from: classes7.dex */
public final class m5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ StartRestoringUI f356311d;

    public m5(StartRestoringUI startRestoringUI) {
        this.f356311d = startRestoringUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = StartRestoringUI.f87463h;
        this.f356311d.L6();
        return true;
    }
}
