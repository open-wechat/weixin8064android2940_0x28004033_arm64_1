package rs4;

import com.tencent.mm.pluginsdk.model.app.o1;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;

/* loaded from: classes9.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f349324d;

    /* renamed from: e */
    public final /* synthetic */ AppUpdaterUI f349325e;

    public s(AppUpdaterUI appUpdaterUI, String str) {
        this.f349325e = appUpdaterUI;
        this.f349324d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((m70.c) ((n70.y) bv4.n0.c(n70.y.class))).getClass();
        AppUpdaterUI appUpdaterUI = this.f349325e;
        o1.d(appUpdaterUI, this.f349324d, null, false);
        AppUpdaterUI appUpdaterUI2 = AppUpdaterUI.f181834n;
        appUpdaterUI.I6();
    }
}
