package sh1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;

/* loaded from: classes3.dex */
public final class i5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356267d;

    public i5(SelectPackageUI selectPackageUI) {
        this.f356267d = selectPackageUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "cancel load data dialog.", null);
        this.f356267d.finish();
    }
}
