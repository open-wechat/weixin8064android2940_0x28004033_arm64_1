package hp2;

import android.view.View;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f264154d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(p0 p0Var) {
        super(0);
        this.f264154d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f264154d.f264236w;
        if (view != null) {
            view.setEnabled(true);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("selectCoverView");
        throw null;
    }
}
