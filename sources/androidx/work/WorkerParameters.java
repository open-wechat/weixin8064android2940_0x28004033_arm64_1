package androidx.work;

import f6.a;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Executor;
import t5.m;
import t5.n0;
import t5.p;
import t5.w0;
import t5.x0;

/* loaded from: classes11.dex */
public final class WorkerParameters {

    /* renamed from: a */
    public final UUID f8147a;

    /* renamed from: b */
    public final m f8148b;

    /* renamed from: c */
    public final Executor f8149c;

    /* renamed from: d */
    public final a f8150d;

    /* renamed from: e */
    public final w0 f8151e;

    /* renamed from: f */
    public final p f8152f;

    public WorkerParameters(UUID uuid, m mVar, Collection collection, x0 x0Var, int i16, Executor executor, a aVar, w0 w0Var, n0 n0Var, p pVar) {
        this.f8147a = uuid;
        this.f8148b = mVar;
        new HashSet(collection);
        this.f8149c = executor;
        this.f8150d = aVar;
        this.f8151e = w0Var;
        this.f8152f = pVar;
    }
}
