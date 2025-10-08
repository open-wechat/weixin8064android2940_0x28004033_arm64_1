package xa1;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class x implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final x f421833a = new x();

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.AppBrand.OpenMaterialJsBridge", "onWindowHeightChange, result: " + ((String) obj), null);
    }
}
