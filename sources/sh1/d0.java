package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;

/* loaded from: classes7.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356193d;

    public d0(CheckPackageContentUI checkPackageContentUI) {
        this.f356193d = checkPackageContentUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = CheckPackageContentUI.f87380x;
        this.f356193d.U6();
    }
}
