package t42;

import android.view.View;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class d5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v5 f360854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f360855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f360856f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(v5 v5Var, rv1 rv1Var, y42.l0 l0Var) {
        super(0);
        this.f360854d = v5Var;
        this.f360855e = rv1Var;
        this.f360856f = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        v5 v5Var = this.f360854d;
        View view = v5Var.f12655d;
        if (view != null) {
            Object obj = v5.f361317z;
            v5Var.T(this.f360855e, this.f360856f, view);
        }
        return oh5.f0.f319900a;
    }
}
