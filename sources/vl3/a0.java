package vl3;

import android.view.View;

/* loaded from: classes9.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f384299d;

    /* renamed from: e */
    public final /* synthetic */ f0 f384300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(View view, f0 f0Var) {
        super(0);
        this.f384299d = view;
        this.f384300e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f384299d;
        if (view != null) {
            this.f384300e.f384322m.add(view);
        }
        return oh5.f0.f319900a;
    }
}
