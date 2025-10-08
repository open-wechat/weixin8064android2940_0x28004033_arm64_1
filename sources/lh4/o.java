package lh4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class o implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f298218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f298219b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f298220c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f298221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f298222e;

    public o(y yVar, String str, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str2, String str3, di5.l lVar) {
        this.f298218a = yVar;
        this.f298219b = str;
        this.f298220c = rVar;
        this.f298221d = str2;
        this.f298222e = lVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        y yVar = this.f298218a;
        HashMap map = yVar.H;
        com.tencent.mm.plugin.appbrand.jsruntime.r rVar = this.f298220c;
        Integer numValueOf = Integer.valueOf(rVar.o());
        String str = this.f298219b;
        map.put(str, numValueOf);
        m2.j(yVar.C, "createPrefetcherJsContext end prefetcherId: " + str + ", " + this.f298221d + ", /prefetcher.js, contextId: " + rVar.o() + ", " + rVar.hashCode(), null);
        di5.l lVar = this.f298222e;
        if (lVar != null) {
            lVar.invoke(rVar);
        }
    }
}
