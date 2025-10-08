package f73;

import android.view.View;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f226451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f226451d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f226451d;
        if (nVar.isBelongFragment()) {
            return nVar.getRootView();
        }
        View decorView = nVar.getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        return decorView;
    }
}
