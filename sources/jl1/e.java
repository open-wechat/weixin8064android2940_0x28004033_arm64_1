package jl1;

import com.tencent.mm.vfs.r6;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f280863a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f280864b;

    /* renamed from: c, reason: collision with root package name */
    public r6 f280865c;

    public e(String url, boolean z16, HashMap headers) {
        o.g(url, "url");
        o.g(headers, "headers");
        this.f280863a = z16;
        this.f280864b = headers;
    }
}
