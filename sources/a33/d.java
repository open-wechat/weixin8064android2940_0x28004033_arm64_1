package a33;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class d implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final d f925a = new d();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MBJsApiInjectJsFiles", "inject js result:" + ((String) obj), null);
    }
}
