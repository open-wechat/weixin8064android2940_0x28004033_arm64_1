package rs4;

import com.tencent.mm.R;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import tw4.e1;

/* loaded from: classes11.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppUpdaterUI f349315d;

    public p(AppUpdaterUI appUpdaterUI) {
        this.f349315d = appUpdaterUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppUpdaterUI appUpdaterUI = this.f349315d;
        e1.F(appUpdaterUI, appUpdaterUI.f181837h.f349347i, appUpdaterUI.getString(R.string.f46545yv), true, new n(this)).setOnCancelListener(new o(this));
    }
}
