package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class r2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f247503a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f247504b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f247505c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f247506d;

    public r2(v2 v2Var, long j16, long j17, boolean z16) {
        this.f247506d = v2Var;
        this.f247503a = j16;
        this.f247504b = j17;
        this.f247505c = z16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f247503a;
        long j17 = jCurrentTimeMillis - j16;
        long j18 = j16 - this.f247504b;
        tj4.a.d(81, j17);
        tj4.a.d(79, j16 - j18);
        if (str != null && str.contains("succ")) {
            tj4.a.c(85);
        }
        if (j17 > 5000) {
            Long lValueOf = Long.valueOf(j17);
            boolean z16 = this.f247505c;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsLoader", "loadJavaScript is too slow, cost %d, isXWeb %b", lValueOf, Boolean.valueOf(z16));
            tj4.a.c(z16 ? 95 : 96);
        }
        m mVar = this.f247506d.f247536b;
        if (mVar != null) {
            mVar.f247441s = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsLoader", "loadJavaScript with WebCodeCache, evaluateJavascript cb, ret: %s, ccCost: %dms, cpCost: %dms", str, Long.valueOf(j17), Long.valueOf(j18));
    }
}
