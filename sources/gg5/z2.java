package gg5;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes6.dex */
public class z2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        if (lVar == null || lVar.getWebView() == null) {
            return wf5.a.a();
        }
        lVar.getWebView().loadUrl("chrome://inducebrowsercrashforrealz/");
        return wf5.a.b();
    }
}
