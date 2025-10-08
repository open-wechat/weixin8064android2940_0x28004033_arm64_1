package t42;

import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f361242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f361243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f361244f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(d2 d2Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(0);
        this.f361242d = d2Var;
        this.f361243e = viewGroup;
        this.f361244f = viewGroup2;
    }

    @Override // di5.a
    public Object invoke() {
        d2 d2Var = this.f361242d;
        ViewGroup viewGroup = this.f361243e;
        ViewGroup viewGroup2 = this.f361244f;
        b52.h.E(d2Var, viewGroup, viewGroup2, 250L, null, new s1(d2Var, viewGroup, viewGroup2), 8, null);
        return oh5.f0.f319900a;
    }
}
