package ne1;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class f implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final f f310720a = new f();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("Luggage.RichTextWebView", "sys:init " + ((String) obj), null);
    }
}
