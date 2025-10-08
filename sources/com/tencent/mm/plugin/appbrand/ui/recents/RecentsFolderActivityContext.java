package com.tencent.mm.plugin.appbrand.ui.recents;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i2;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherBlankPage;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;
import com.tencent.mm.plugin.appbrand.ui.launcher.FolderActivityContextWithLifecycle;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes8.dex */
public class RecentsFolderActivityContext extends FolderActivityContextWithLifecycle {

    /* renamed from: d */
    public int f84789d;

    /* renamed from: e */
    public String f84790e;

    /* renamed from: f */
    public int f84791f;

    public RecentsFolderActivityContext(MMActivity mMActivity) {
        super(mMActivity);
        this.f84791f = 0;
    }

    @Override // qc1.a
    public void D3(boolean z16) {
        AppBrandLauncherUI.Fragment appBrandLauncherRecentsList;
        Class cls = z16 ? AppBrandLauncherRecentsList.class : AppBrandLauncherBlankPage.class;
        Fragment fragmentFindFragmentById = a().getSupportFragmentManager().findFragmentById(R.id.content);
        if ((fragmentFindFragmentById != null && cls.isInstance(fragmentFindFragmentById)) || a().isFinishing() || a().activityHasDestroyed() || a().isStopped()) {
            return;
        }
        i2 i2VarBeginTransaction = a().getSupportFragmentManager().beginTransaction();
        if (z16) {
            appBrandLauncherRecentsList = new AppBrandLauncherRecentsList(a() instanceof AppBrandLauncherUI);
        } else {
            String string = getString(com.tencent.mm.R.string.lc);
            String string2 = getString(com.tencent.mm.R.string.nb);
            AppBrandLauncherBlankPage appBrandLauncherBlankPage = new AppBrandLauncherBlankPage();
            Bundle bundle = new Bundle(2);
            bundle.putString("extra_title", string);
            bundle.putString("extra_tip", string2);
            appBrandLauncherBlankPage.setArguments(bundle);
            appBrandLauncherRecentsList = appBrandLauncherBlankPage;
        }
        appBrandLauncherRecentsList.T(this.f84789d);
        appBrandLauncherRecentsList.f84145f = this.f84790e;
        i2VarBeginTransaction.k(R.id.content, appBrandLauncherRecentsList, null);
        i2VarBeginTransaction.d();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.launcher.FolderActivityContextWithLifecycle
    public void b(Intent intent) {
        this.f84789d = intent.getIntExtra("extra_enter_scene", 1);
        this.f84790e = intent.getStringExtra("extra_enter_scene_note");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.launcher.FolderActivityContextWithLifecycle
    public void onActivityDidResume() {
        boolean z16 = true;
        if (!(a() instanceof AppBrandLauncherUI)) {
            a().setMMTitle(com.tencent.mm.R.string.na);
            int i16 = this.f84791f + 1;
            this.f84791f = i16;
            if (i16 == 1) {
                D3(true);
                return;
            }
            return;
        }
        if (!com.tencent.mm.plugin.appbrand.appusage.r0.c() && !com.tencent.mm.plugin.appbrand.appusage.r0.b()) {
            com.tencent.mm.plugin.appbrand.appusage.f2[] f2VarArr = com.tencent.mm.plugin.appbrand.appusage.f2.f72023d;
            int iOrdinal = (!rg0.j1.a() ? com.tencent.mm.plugin.appbrand.appusage.e2.FORCE_OFF : com.tencent.mm.plugin.appbrand.appusage.e2.FORCE_ON).ordinal();
            if (!(iOrdinal == 1 || (iOrdinal == 2 && rg0.j1.u().d().o(y2.USERINFO_APP_BRAND_ENTRANCE_HAS_SEEN_NEARBY_SHOWCASE_BOOLEAN_SYNC, false)))) {
                if (com.tencent.mm.plugin.appbrand.appusage.e1.f72016a == null) {
                    synchronized (com.tencent.mm.plugin.appbrand.appusage.e1.class) {
                        if (com.tencent.mm.plugin.appbrand.appusage.e1.f72016a == null) {
                            com.tencent.mm.plugin.appbrand.appusage.e1.f72016a = new com.tencent.mm.plugin.appbrand.appusage.e1();
                        }
                    }
                }
                com.tencent.mm.plugin.appbrand.appusage.e1.f72016a.getClass();
                rg0.j1.a();
                z16 = false;
            }
        }
        D3(z16);
    }
}
