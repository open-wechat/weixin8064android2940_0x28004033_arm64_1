package sh1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageDeleteConfirmUI;

/* loaded from: classes7.dex */
public final class g2 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ PackageDeleteConfirmUI f356234d;

    public g2(PackageDeleteConfirmUI packageDeleteConfirmUI) {
        this.f356234d = packageDeleteConfirmUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.x(0, R.string.mvr, this.f356234d.getColor(R.color.Red_100));
    }
}
