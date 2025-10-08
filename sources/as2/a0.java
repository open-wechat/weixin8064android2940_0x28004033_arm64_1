package as2;

import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;

/* loaded from: classes3.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ForceNotifyListUI f8912d;

    public a0(ForceNotifyListUI forceNotifyListUI) {
        this.f8912d = forceNotifyListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ForceNotifyListUI forceNotifyListUI = this.f8912d;
        forceNotifyListUI.f129144m.clear();
        forceNotifyListUI.f129144m.addAll(((xr2.l0) bv4.n0.c(xr2.l0.class)).fa());
        forceNotifyListUI.runOnUiThread(new z(forceNotifyListUI));
    }
}
