package sb2;

import android.content.Context;
import android.view.View;
import md2.k4;

/* loaded from: classes3.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f354465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(f2 f2Var) {
        super(1);
        this.f354465d = f2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        k4 k4Var = k4.f304092a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.I(context, this.f354465d.f354487i);
        return Boolean.TRUE;
    }
}
