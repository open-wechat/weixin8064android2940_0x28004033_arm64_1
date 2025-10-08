package ne1;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class e implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final e f310719a = new e();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("Luggage.RichTextWebView", "inject skyline-richtext-wxjs.js surccess: " + ((String) obj), null);
    }
}
