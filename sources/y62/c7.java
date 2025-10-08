package y62;

import android.view.View;

/* loaded from: classes3.dex */
public final class c7 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f430357d;

    public c7(j7 j7Var) {
        this.f430357d = j7Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        int iHashCode = num.hashCode();
        j7 j7Var = this.f430357d;
        View viewT3 = j7Var.T3();
        boolean z16 = iHashCode == (viewT3 != null ? viewT3.hashCode() : 0);
        String str = j7Var.f430970m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "view = " + num + ", match = " + z16, null);
        if (j7Var.f430985u1 == y5.f432231e && z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "sendBtn unregister by other", null);
            j7Var.a4(y5.f432230d);
        }
    }
}
