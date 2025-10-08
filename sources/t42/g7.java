package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f360943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(String str) {
        super(1);
        this.f360943d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        View view = observer.f12655d;
        if (l0Var != null && view != null) {
            String activityName = this.f360943d;
            kotlin.jvm.internal.o.g(activityName, "activityName");
            y42.u2 u2Var = observer.f12662n;
            if (u2Var != null) {
                u2Var.h(activityName, l0Var, view);
            }
        }
        return oh5.f0.f319900a;
    }
}
