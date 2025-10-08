package as2;

import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI;

/* loaded from: classes7.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyShowUI f8939d;

    public h0(ForceNotifyShowUI forceNotifyShowUI) {
        this.f8939d = forceNotifyShowUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ForceNotifyShowUI.f129146t;
        ForceNotifyShowUI forceNotifyShowUI = this.f8939d;
        forceNotifyShowUI.M6();
        forceNotifyShowUI.f129154q = false;
        forceNotifyShowUI.f129155r = false;
    }
}
