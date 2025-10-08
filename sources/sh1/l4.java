package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;

/* loaded from: classes7.dex */
public final class l4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f356303e;

    public l4(SelectPackageUI selectPackageUI, Intent intent) {
        this.f356302d = selectPackageUI;
        this.f356303e = intent;
    }

    @Override // java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        this.f356302d.startActivityForResult(this.f356303e, 122);
    }
}
