package sh1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;

/* loaded from: classes7.dex */
public final class c0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356183d;

    public c0(CheckPackageContentUI checkPackageContentUI) {
        this.f356183d = checkPackageContentUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        CheckPackageContentUI checkPackageContentUI = this.f356183d;
        com.tencent.mm.sdk.platformtools.m2.j(checkPackageContentUI.f87381f, "cancel load data dialog.", null);
        checkPackageContentUI.S6();
    }
}
