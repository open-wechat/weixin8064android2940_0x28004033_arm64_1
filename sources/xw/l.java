package xw;

import android.content.Context;
import bv4.w;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import nl.o;
import rd5.t0;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public final class l extends w implements bo.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f427942d = nl.k.j(nl.k.f312575t1, null, 1, null);

    /* renamed from: e, reason: collision with root package name */
    public boolean f427943e = nl.k.j(nl.k.f312577u1, null, 1, null);

    public boolean aa() {
        return a3.q() && (this.f427942d || o.a());
    }

    public void da(String tag, Runnable runnable) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(runnable, "runnable");
        if (aa()) {
            ((t0) t0.f344539d).h(runnable, tag);
        } else {
            j1.e().j(runnable);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new k(this));
    }
}
