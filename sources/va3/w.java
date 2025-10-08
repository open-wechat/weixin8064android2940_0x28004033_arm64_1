package va3;

import android.widget.FrameLayout;
import s44.o0;

/* loaded from: classes9.dex */
public final class w implements s44.k0 {

    /* renamed from: f */
    public static int f380690f;

    /* renamed from: d */
    public final j f380691d = new j();

    /* renamed from: e */
    public boolean f380692e;

    @Override // s44.r0
    public o0 N6(String str) {
        this.f380692e = true;
        return new v(str, this);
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
            return new p(str, container, j0Var, pullDownParam, f380690f);
        }
        if (i16 == 2) {
            return new i(str, container, j0Var, pullDownParam, f380690f);
        }
        return null;
    }

    @Override // s44.r0
    public void release() {
    }
}
