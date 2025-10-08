package rj4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class p implements ValueCallback {
    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.WebPrefetcherJsApiHandler", "sys:updateRandomStr back %s\t", (String) obj);
    }
}
