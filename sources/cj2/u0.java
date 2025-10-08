package cj2;

import g32.s2;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24177e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(i1 i1Var, String str) {
        super(0);
        this.f24176d = i1Var;
        this.f24177e = str;
    }

    @Override // di5.a
    public Object invoke() {
        i1 i1Var = this.f24176d;
        s2 s2Var = i1Var.f24112s.f24186b;
        if (kotlin.jvm.internal.o.b(s2Var != null ? s2Var.f235707p : null, this.f24177e)) {
            i1Var.d("preloadVideoWorker");
        }
        return oh5.f0.f319900a;
    }
}
