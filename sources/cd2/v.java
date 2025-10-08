package cd2;

import android.util.Base64;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import wq4.s12;

/* loaded from: classes9.dex */
public final class v implements s44.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f23028d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e, reason: collision with root package name */
    public final Map f23029e = Collections.synchronizedMap(new HashMap());

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f23030f = new ArrayList();

    @Override // s44.r0
    public s44.o0 N6(String str) {
        return new u(str, this);
    }

    @Override // s44.r0
    public y45.r Td(String str, FrameLayout container, e64.j0 j0Var, e64.t pullDownParam) throws JSONException {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(pullDownParam, "pullDownParam");
        if (pullDownParam.f219339e == 0) {
            return null;
        }
        Map liveEndCache = this.f23028d;
        kotlin.jvm.internal.o.f(liveEndCache, "liveEndCache");
        r rVar = new r(str, container, j0Var, pullDownParam, liveEndCache);
        if (j0Var != null) {
            byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
            e64.e0 e0Var = new e64.e0();
            e0Var.parseFrom(bArrDecode);
            s12 s12Var = (s12) this.f23029e.get(e0Var.f219073g);
            if (s12Var != null) {
                rVar.o(s12Var);
            } else {
                this.f23030f.add(new oh5.l(e0Var.f219073g, new WeakReference(rVar)));
            }
        }
        return rVar;
    }

    @Override // s44.r0
    public void release() {
    }
}
