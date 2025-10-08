package wf5;

import android.webkit.ValueCallback;
import gg5.w3;

/* loaded from: classes6.dex */
public class b0 implements ValueCallback {
    public b0(y yVar) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        w3.f("XWebDebugView", "evaluate show fps js done");
    }
}
