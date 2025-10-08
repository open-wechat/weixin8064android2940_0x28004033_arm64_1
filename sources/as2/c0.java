package as2;

import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;

/* loaded from: classes3.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ForceNotifyListUI f8919d;

    public c0(ForceNotifyListUI forceNotifyListUI) {
        this.f8919d = forceNotifyListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ForceNotifyListUI forceNotifyListUI = this.f8919d;
        forceNotifyListUI.f129144m.clear();
        forceNotifyListUI.f129144m.addAll(((xr2.l0) bv4.n0.c(xr2.l0.class)).fa());
        forceNotifyListUI.runOnUiThread(new b0(forceNotifyListUI));
    }
}
