package lt2;

import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.o;
import y10.n0;
import y10.p0;

/* loaded from: classes10.dex */
public final class h implements p0 {

    /* renamed from: e */
    public static final b f300424e = new b(null);

    /* renamed from: a */
    public final a f300425a;

    /* renamed from: b */
    public final a f300426b;

    /* renamed from: c */
    public final a f300427c;

    /* renamed from: d */
    public final rd5.f f300428d;

    public h(n0 config) {
        o.g(config, "config");
        this.f300425a = new f(config);
        this.f300426b = new c(config);
        this.f300427c = new c(config);
        this.f300428d = new rd5.f("MediaTailor", 3, 3, new LinkedBlockingQueue(), g.f300423a);
    }
}
