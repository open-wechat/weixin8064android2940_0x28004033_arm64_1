package gv1;

import com.tencent.mm.fontdecode.PathExtractor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final PathExtractor f256382a;

    /* renamed from: b, reason: collision with root package name */
    public final List f256383b;

    /* renamed from: c, reason: collision with root package name */
    public final List f256384c;

    public c(String fontPath, int i16) {
        o.g(fontPath, "fontPath");
        PathExtractor pathExtractor = new PathExtractor(fontPath);
        this.f256382a = pathExtractor;
        PathExtractor.Metrics metrics = new PathExtractor.Metrics();
        pathExtractor.c(i16);
        this.f256383b = new ArrayList();
        this.f256384c = new ArrayList();
        pathExtractor.b(metrics);
    }
}
