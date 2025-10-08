package iq0;

import java.util.function.Predicate;

/* loaded from: classes6.dex */
public final class q implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f271968a;

    public q(di5.l lVar) {
        this.f271968a = lVar;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((Boolean) this.f271968a.invoke(obj)).booleanValue();
    }
}
