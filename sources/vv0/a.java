package vv0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import s.e;

/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f386254d;

    public a(Bundle bundle) {
        this.f386254d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String string = this.f386254d.getString("mm_event_class");
            e.a(Class.forName(string).newInstance());
            m2.j("MicroMsg.WebViewMMReportUtil", "webview callback report className[%s]", string);
            throw null;
        } catch (Exception e16) {
            m2.n("MicroMsg.WebViewMMReportUtil", e16, "receiveWebViewCallback error", new Object[0]);
        }
    }
}
