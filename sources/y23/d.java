package y23;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.l;
import ph5.c1;
import rd5.t0;

/* loaded from: classes.dex */
public final class d implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f428810a;

    public d(e eVar) {
        this.f428810a = eVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        m2.j("MicroMsg.MBJsApiStartCpuProfile", "hy: already start profiling. token is " + str, null);
        ((t0) t0.f344539d).B(new c(this.f428810a));
        this.f428810a.r().invoke(this.f428810a.l(c1.h(new l("token", str))));
    }
}
