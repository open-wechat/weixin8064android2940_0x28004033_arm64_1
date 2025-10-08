package k11;

import com.tencent.mm.pluginsdk.res.downloader.model.u;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import wq4.u20;

/* loaded from: classes8.dex */
public abstract class b extends u {

    /* renamed from: l, reason: collision with root package name */
    public final String f285563l;

    /* renamed from: m, reason: collision with root package name */
    public final int f285564m;

    /* renamed from: n, reason: collision with root package name */
    public final int f285565n;

    /* renamed from: o, reason: collision with root package name */
    public volatile u20 f285566o;

    /* renamed from: p, reason: collision with root package name */
    public final List f285567p;

    public b(String str, String str2, String str3, String str4, int i16, int i17) {
        super(str, str2, String.valueOf(i16), "AppBrandWxaPkgDownloader", str3, "GET", 1, 2, 0);
        this.f285567p = new LinkedList();
        this.f285563l = str4;
        this.f285564m = i16;
        this.f285565n = i17;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f179420h = (int) timeUnit.toMillis(15L);
        this.f179421i = (int) timeUnit.toMillis(30L);
    }

    public List d() {
        return Collections.singletonList(this.f179415c);
    }

    public final boolean e() {
        if (!this.f285567p.isEmpty()) {
            return true;
        }
        u20 u20Var = this.f285566o;
        return u20Var != null && u20Var.f411239f == 1;
    }
}
