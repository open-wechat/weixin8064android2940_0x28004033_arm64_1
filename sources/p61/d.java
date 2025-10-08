package p61;

import com.tencent.mm.plugin.appbrand.appusage.b1;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Result;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f324580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f324581b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f324582c;

    public d(di5.l lVar, long j16, com.tencent.mm.ipcinvoker.r rVar) {
        this.f324580a = lVar;
        this.f324581b = j16;
        this.f324582c = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.b1
    public final void a(boolean z16, String str) {
        m2.j("MicroMsg.JsApiGetRecentUsageList", "fetchNextPageFromServer  success=" + z16 + " errorMsg=" + str, null);
        if (z16) {
            this.f324580a.invoke(Long.valueOf(this.f324581b));
        } else {
            kotlin.jvm.internal.o.d(str);
            this.f324582c.a(new JsApiGetRecentUsageList$Companion$Result("", -1000, str));
        }
    }
}
