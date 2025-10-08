package lh4;

import android.webkit.ValueCallback;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class n implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f298213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f298214b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f298215c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f298216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f298217e;

    public n(y yVar, String str, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str2, di5.l lVar) {
        this.f298213a = yVar;
        this.f298214b = str;
        this.f298215c = rVar;
        this.f298216d = str2;
        this.f298217e = lVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        HashMap map = this.f298213a.H;
        com.tencent.mm.plugin.appbrand.jsruntime.r rVar = this.f298215c;
        map.put(this.f298214b, Integer.valueOf(rVar.o()));
        String domain = this.f298216d;
        kotlin.jvm.internal.o.f(domain, "$domain");
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.a(domain);
        this.f298217e.invoke(rVar);
    }
}
