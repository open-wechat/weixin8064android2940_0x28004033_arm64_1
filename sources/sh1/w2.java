package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import com.tencent.mm.ui.rc;

/* loaded from: classes7.dex */
public final class w2 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PackageManagerUI f356428a;

    public w2(PackageManagerUI packageManagerUI) {
        this.f356428a = packageManagerUI;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        if (i16 == 4096) {
            PackageManagerUI packageManagerUI = this.f356428a;
            packageManagerUI.setResult(4096);
            packageManagerUI.finish();
        }
    }
}
