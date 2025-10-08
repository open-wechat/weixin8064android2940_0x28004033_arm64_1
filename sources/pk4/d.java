package pk4;

import android.os.Environment;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final c f328007a;

    /* renamed from: b, reason: collision with root package name */
    public final c f328008b;

    public d(a listener) {
        c cVarA;
        kotlin.jvm.internal.o.g(listener, "listener");
        c cVarA2 = null;
        try {
            b bVar = c.f328000e;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(Environment.getExternalStorageDirectory().getPath());
            String str = File.separator;
            sb6.append(str);
            sb6.append(Environment.DIRECTORY_PICTURES);
            sb6.append(str);
            sb6.append("Screenshots");
            sb6.append(str);
            cVarA = bVar.a(sb6.toString(), listener);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebView.WebViewScreenshotObserverCompact", e16, "<init>, create observer1 fail", new Object[0]);
            cVarA = null;
        }
        this.f328007a = cVarA;
        try {
            b bVar2 = c.f328000e;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(Environment.getExternalStorageDirectory().getPath());
            String str2 = File.separator;
            sb7.append(str2);
            sb7.append(Environment.DIRECTORY_DCIM);
            sb7.append(str2);
            sb7.append("Screenshots");
            sb7.append(str2);
            cVarA2 = bVar2.a(sb7.toString(), listener);
        } catch (Exception e17) {
            m2.n("MicroMsg.WebView.WebViewScreenshotObserverCompact", e17, "<init>, create observer2 fail", new Object[0]);
        }
        this.f328008b = cVarA2;
    }
}
