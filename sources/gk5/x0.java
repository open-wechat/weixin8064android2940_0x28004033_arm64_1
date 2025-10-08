package gk5;

import ti5.x1;

/* loaded from: classes14.dex */
public abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final pj5.g f248062a;

    /* renamed from: b, reason: collision with root package name */
    public final pj5.k f248063b;

    /* renamed from: c, reason: collision with root package name */
    public final x1 f248064c;

    public x0(pj5.g gVar, pj5.k kVar, x1 x1Var, kotlin.jvm.internal.i iVar) {
        this.f248062a = gVar;
        this.f248063b = kVar;
        this.f248064c = x1Var;
    }

    public abstract sj5.c a();

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
