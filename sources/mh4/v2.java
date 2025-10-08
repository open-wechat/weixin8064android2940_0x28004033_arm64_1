package mh4;

import android.webkit.ValueCallback;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class v2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMWebView f305313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f305314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x2 f305315c;

    public v2(x2 x2Var, MMWebView mMWebView, y2 y2Var) {
        this.f305315c = x2Var;
        this.f305313a = mMWebView;
        this.f305314b = y2Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        x2 x2Var = this.f305315c;
        String str = x2Var.f305323a;
        String string = this.f305313a.toString();
        int i16 = x2Var.f305324b;
        com.tencent.mm.sdk.platformtools.m2.j(str, "loadJS, sys:attach_runOn3rd_apis callback %s,view %s preloadBiz:%d", (String) obj, string, Integer.valueOf(i16));
        long jCurrentTimeMillis = System.currentTimeMillis() - x2Var.f305327e;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15005, Integer.valueOf(i16), 2, Long.valueOf(jCurrentTimeMillis), 2);
        LinkedList linkedList = (LinkedList) x2Var.f305326d;
        y2 y2Var = this.f305314b;
        linkedList.add(y2Var);
        x2Var.f305325c.set(false);
        com.tencent.mm.sdk.platformtools.m2.j(x2Var.f305323a, "preload webview done, cost: %s scene:%s coreType:%s", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(y2Var.f305332a), y2Var.f305333b.getCurrentInstanceWebCoreType());
    }
}
