package as2;

import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUIOld;

/* loaded from: classes7.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f8972d;

    /* renamed from: e */
    public final /* synthetic */ ForceNotifyAcceptUIOld f8973e;

    public n(String str, ForceNotifyAcceptUIOld forceNotifyAcceptUIOld) {
        this.f8972d = str;
        this.f8973e = forceNotifyAcceptUIOld;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new yr2.e(this.f8972d).j().s(new m(this.f8973e));
    }
}
