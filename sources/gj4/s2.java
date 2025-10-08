package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class s2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f247511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f247512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v2 f247513c;

    public s2(v2 v2Var, long j16, boolean z16) {
        this.f247513c = v2Var;
        this.f247511a = j16;
        this.f247512b = z16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f247511a;
        tj4.a.d(80, jCurrentTimeMillis);
        if (str != null && str.contains("succ")) {
            tj4.a.c(83);
        }
        if (jCurrentTimeMillis > 5000) {
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            boolean z16 = this.f247512b;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsLoader", "loadJavaScript is too slow, cost %d, isXWeb %b", lValueOf, Boolean.valueOf(z16));
            tj4.a.c(z16 ? 95 : 96);
        }
        m mVar = this.f247513c.f247536b;
        if (mVar != null) {
            mVar.f247441s = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsLoader", "loadJavaScript, evaluateJavascript cb, ret: %s, cost: %dms", str, Long.valueOf(jCurrentTimeMillis));
    }
}
