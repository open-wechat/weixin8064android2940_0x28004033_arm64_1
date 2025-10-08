package md2;

import android.view.View;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f304144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(boolean z16) {
        super(1);
        this.f304144d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        k4 k4Var = k4.f304092a;
        it.post(new z3("FinderLiveUtil", it, this.f304144d));
        return oh5.f0.f319900a;
    }
}
