package rs4;

import com.tencent.mm.pluginsdk.model.app.o1;
import com.tencent.mm.sandbox.updater.AppInstallerUI;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppInstallerUI f349248e;

    public c(AppInstallerUI appInstallerUI, String str) {
        this.f349248e = appInstallerUI;
        this.f349247d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((m70.c) ((n70.y) bv4.n0.c(n70.y.class))).getClass();
        AppInstallerUI appInstallerUI = this.f349248e;
        o1.d(appInstallerUI, this.f349247d, null, false);
        AppInstallerUI appInstallerUI2 = AppInstallerUI.f181827o;
        appInstallerUI.finish();
    }
}
