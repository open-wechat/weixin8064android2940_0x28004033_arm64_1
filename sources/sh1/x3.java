package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class x3 {
    public x3(kotlin.jvm.internal.i iVar) {
    }

    public final SelectPackageUI a() {
        WeakReference weakReference = SelectPackageUI.f87447s;
        if (weakReference != null) {
            return (SelectPackageUI) weakReference.get();
        }
        return null;
    }
}
