package vh4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class j0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f381852a = new j0();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyWxJsEvent resultCallback:" + ((String) obj), null);
    }
}
