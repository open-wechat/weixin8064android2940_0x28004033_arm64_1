package com.tencent.mm.plugin.appbrand.ui;

import android.R;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;

/* loaded from: classes6.dex */
public final class d5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandLauncherFolderUI f84429d;

    public d5(AppBrandLauncherFolderUI appBrandLauncherFolderUI) {
        this.f84429d = appBrandLauncherFolderUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Fragment fragmentFindFragmentById = this.f84429d.getSupportFragmentManager().findFragmentById(R.id.content);
        AppBrandLauncherUI.Fragment fragment = fragmentFindFragmentById instanceof AppBrandLauncherUI.Fragment ? (AppBrandLauncherUI.Fragment) fragmentFindFragmentById : null;
        if (fragment != null) {
            fragment.O();
        }
    }
}
