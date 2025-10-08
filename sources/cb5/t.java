package cb5;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f21989d;

    /* renamed from: e */
    public final /* synthetic */ View f21990e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(f0 f0Var, View view) {
        super(1);
        this.f21989d = f0Var;
        this.f21990e = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent e16 = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(e16, "e");
        this.f21989d.getClass();
        return Boolean.valueOf(this.f21990e.performClick());
    }
}
