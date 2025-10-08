package rj1;

import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;

/* loaded from: classes6.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f346527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f346529f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f346530g;

    public x(String str, int i16, int i17, int i18) {
        this.f346527d = str;
        this.f346528e = i16;
        this.f346529f = i17;
        this.f346530g = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bk1.z zVar = bk1.z.f16660a;
        int i16 = this.f346528e;
        int i17 = this.f346529f;
        int i18 = this.f346530g;
        String url = this.f346527d;
        kotlin.jvm.internal.o.g(url, "url");
        kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new bk1.w(System.currentTimeMillis(), url, i16, i18, i17, 2, null), 2, null);
    }
}
