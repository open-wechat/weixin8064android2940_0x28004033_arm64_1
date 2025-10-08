package jk2;

import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f280526d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f280527e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f280528f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f280529g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(kotlin.jvm.internal.c0 c0Var, LinearLayout linearLayout, kotlin.jvm.internal.c0 c0Var2, ViewGroup viewGroup) {
        super(0);
        this.f280526d = c0Var;
        this.f280527e = linearLayout;
        this.f280528f = c0Var2;
        this.f280529g = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.c0 c0Var = this.f280526d;
        c0Var.f292771d = true;
        m0.Ba(this.f280527e, this.f280528f, c0Var, this.f280529g);
        return oh5.f0.f319900a;
    }
}
