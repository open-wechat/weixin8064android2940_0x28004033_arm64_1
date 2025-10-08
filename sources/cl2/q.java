package cl2;

import wq4.ss0;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24724d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j16) {
        super(1);
        this.f24724d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j0 it = (sf2.j0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = false;
        ss0 ss0Var = (ss0) it.f355421d.getCustom(0);
        if (ss0Var != null && ss0Var.getLong(0) == this.f24724d) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
