package cd2;

import android.widget.FrameLayout;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import s44.r0;

/* loaded from: classes9.dex */
public final class j0 implements r0 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f22991d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e, reason: collision with root package name */
    public boolean f22992e;

    @Override // s44.r0
    public s44.o0 N6(String str) {
        this.f22992e = true;
        return new i0(str, this);
    }

    @Override // s44.r0
    public y45.r Td(String str, FrameLayout container, e64.j0 j0Var, e64.t pullDownParam) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(pullDownParam, "pullDownParam");
        if (pullDownParam.f219339e == 0) {
            return null;
        }
        Map liveEndCache = this.f22991d;
        kotlin.jvm.internal.o.f(liveEndCache, "liveEndCache");
        return new d0(str, container, j0Var, pullDownParam, liveEndCache);
    }

    @Override // s44.r0
    public void release() {
    }
}
