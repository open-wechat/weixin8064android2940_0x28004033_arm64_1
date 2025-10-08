package hz2;

import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginCardChooseUI;

/* loaded from: classes12.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginCardChooseUI f265831d;

    public i(KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI) {
        this.f265831d = kidsWatchLoginCardChooseUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = KidsWatchLoginCardChooseUI.f134636p;
        this.f265831d.K6().f234311e.fullScroll(130);
    }
}
