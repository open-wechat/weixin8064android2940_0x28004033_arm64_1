package jl1;

import com.tencent.mm.vfs.r6;
import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f280858a;

    /* renamed from: b, reason: collision with root package name */
    public final r6 f280859b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f280860c;

    /* renamed from: d, reason: collision with root package name */
    public String f280861d;

    /* renamed from: e, reason: collision with root package name */
    public String f280862e;

    public d(String url, r6 savedFile) {
        o.g(url, "url");
        o.g(savedFile, "savedFile");
        this.f280858a = url;
        this.f280859b = savedFile;
        this.f280861d = "";
        this.f280862e = "";
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("WebPrefetcherHttpDownloadRequest{eTag: ");
        sb6.append(this.f280861d);
        sb6.append(", wxETag: ");
        sb6.append(this.f280862e);
        sb6.append(", savedFile: ");
        r6 r6Var = this.f280859b;
        sb6.append(r6Var.o());
        sb6.append(", ");
        sb6.append(r6Var.m());
        sb6.append('}');
        String str = String.format(sb6.toString(), Arrays.copyOf(new Object[0], 0));
        o.f(str, "format(...)");
        return str;
    }
}
