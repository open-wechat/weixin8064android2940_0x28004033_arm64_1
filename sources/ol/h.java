package ol;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;

/* loaded from: classes11.dex */
public final class h extends com.tencent.mm.app.e implements Runnable {

    /* renamed from: d */
    public boolean f320403d = false;

    /* renamed from: e */
    public final /* synthetic */ i f320404e;

    public h(i iVar, d dVar) {
        this.f320404e = iVar;
    }

    public void a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
        if (Build.VERSION.SDK_INT < 35) {
            this.f320404e.f320407b.post(this);
            return;
        }
        List historicalProcessStartReasons = ((ActivityManager) application.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getHistoricalProcessStartReasons(1);
        if (historicalProcessStartReasons.isEmpty()) {
            m2.s("MicroMsg.FirstScreenArrangement2", "[!] Fail to get startup reason, treat as start without ui.", null);
            return;
        }
        int reason = ((ApplicationStartInfo) historicalProcessStartReasons.get(0)).getReason();
        if (reason == 6 || reason == 7 || reason == 11) {
            this.f320403d = true;
        } else {
            this.f320403d = false;
        }
        synchronized (this.f320404e.f320409d) {
            this.f320404e.f320409d[0] = Boolean.valueOf(this.f320403d);
        }
        m2.j("MicroMsg.FirstScreenArrangement2", "[+] Check has ui created by ApplicationStartInfo, result: %s", Boolean.valueOf(this.f320403d));
    }

    @Override // com.tencent.mm.app.e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f320403d = true;
    }

    @Override // com.tencent.mm.app.e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        View decorView;
        if (!dv4.b.a(activity)) {
            m2.s("MicroMsg.FirstScreenArrangement2", "[!] Not business ui (%s), skip triggering arranged first screen actions.", activity);
            return;
        }
        i iVar = this.f320404e;
        synchronized (iVar.f320409d) {
            if (iVar.f320411f) {
                return;
            }
            Window window = activity.getWindow();
            if (window == null) {
                m2.e("MicroMsg.FirstScreenArrangement2", "[-] Fail to get window of '%s'.", activity);
                decorView = null;
            } else {
                decorView = window.getDecorView();
                if (decorView == null) {
                    m2.e("MicroMsg.FirstScreenArrangement2", "[-] Fail to get decor view of '%s'.", activity);
                }
            }
            if (decorView == null) {
                iVar.f320407b.a();
            } else if (decorView.getViewTreeObserver() != null) {
                decorView.getViewTreeObserver().addOnGlobalLayoutListener(new e(iVar, decorView));
            } else {
                m2.e("MicroMsg.FirstScreenArrangement2", "[-] Fail to get view tree observer of '%s'.", activity);
                iVar.f320407b.a();
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FirstScreenArrangement2", "[+] Startup by ui detect runnable was invoked.", null);
        synchronized (this.f320404e.f320409d) {
            this.f320404e.f320409d[0] = Boolean.valueOf(this.f320403d);
            if (!this.f320403d) {
                i.a(this.f320404e);
            }
            m2.j("MicroMsg.FirstScreenArrangement2", "[+] Startup by ui detect runnable was invoked over, has_ui_created: %s", Boolean.valueOf(this.f320403d));
        }
    }
}
