package mo4;

import com.tencent.xweb.XWebCoreContentProvider;
import gg5.w3;

/* loaded from: classes6.dex */
public class c implements a {
    @Override // mo4.a
    public boolean d() {
        if (!XWebCoreContentProvider.f204191e.get()) {
            w3.f("XWebCoreContentProvider", "isBusy = true, xweb not init yet");
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - XWebCoreContentProvider.f204192f.get();
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 10000) {
            w3.f("XWebCoreContentProvider", "isBusy = false");
            return false;
        }
        w3.f("XWebCoreContentProvider", "isBusy = true, is operating now");
        return true;
    }
}
