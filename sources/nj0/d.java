package nj0;

import jj0.k;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public abstract class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public d f311840a;

    /* renamed from: b, reason: collision with root package name */
    public final b f311841b = b.f311833e;

    /* renamed from: c, reason: collision with root package name */
    public c f311842c = c.f311836d;

    public final d c(d next) {
        o.g(next, "next");
        d dVar = this.f311840a;
        if (dVar == null) {
            this.f311840a = next;
        } else {
            o.d(dVar);
            dVar.c(next);
        }
        return this;
    }
}
