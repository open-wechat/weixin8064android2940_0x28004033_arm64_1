package va3;

import android.widget.FrameLayout;
import s44.o0;
import s44.r0;

/* loaded from: classes9.dex */
public final class l0 implements r0 {

    /* renamed from: d, reason: collision with root package name */
    public final j f380655d = new j();

    /* renamed from: e, reason: collision with root package name */
    public boolean f380656e;

    @Override // s44.r0
    public o0 N6(String str) {
        this.f380656e = true;
        return new k0(str, this);
    }

    @Override // s44.r0
    public y45.r Td(String str, FrameLayout container, e64.j0 j0Var, e64.t pullDownParam) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(pullDownParam, "pullDownParam");
        int i16 = pullDownParam.f219339e;
        if (i16 == 0) {
            return null;
        }
        boolean z16 = true;
        if (i16 != 1 && i16 != 3) {
            z16 = false;
        }
        if (z16) {
            return new g0(str, container, j0Var, pullDownParam);
        }
        if (i16 == 2) {
            return new y(str, container, j0Var, pullDownParam);
        }
        return null;
    }

    @Override // s44.r0
    public void release() {
    }
}
