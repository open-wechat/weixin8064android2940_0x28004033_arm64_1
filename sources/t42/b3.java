package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f360795d;

    /* renamed from: e */
    public final /* synthetic */ String f360796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(c75.s0 s0Var, String str) {
        super(1);
        this.f360795d = s0Var;
        this.f360796e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        if (observer.f12661m == 75) {
            j3 j3Var = observer instanceof j3 ? (j3) observer : null;
            if (j3Var != null && (view = j3Var.f12655d) != null) {
                view.post(new a3(observer, this.f360795d, view, this.f360796e));
            }
        }
        return oh5.f0.f319900a;
    }
}
