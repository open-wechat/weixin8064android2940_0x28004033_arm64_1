package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class t6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b52.h f361263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a7 f361264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(b52.h hVar, a7 a7Var, c75.s0 s0Var) {
        super(0);
        this.f361263d = hVar;
        this.f361264e = a7Var;
        this.f361265f = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var;
        y42.l0 l0Var;
        View view;
        b52.h hVar = this.f361263d;
        if (hVar != null && (s0Var = hVar.f12659h) != null && (l0Var = hVar.f12658g) != null && (view = hVar.f12655d) != null) {
            b52.k.a(hVar, s0Var, view, l0Var, true, null, 16, null);
            di5.l lVar = this.f361264e.f360777n;
            if (lVar != null) {
                lVar.invoke(this.f361265f);
            }
        }
        return oh5.f0.f319900a;
    }
}
