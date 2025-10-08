package n82;

import ah0.v;
import androidx.lifecycle.y;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x0;
import th5.l;

/* loaded from: classes3.dex */
public class b implements x0 {

    /* renamed from: d, reason: collision with root package name */
    public final y f309391d;

    /* renamed from: e, reason: collision with root package name */
    public final String f309392e;

    /* renamed from: f, reason: collision with root package name */
    public final l f309393f;

    /* renamed from: g, reason: collision with root package name */
    public final c65.c f309394g;

    public b(y lifecycleOwner, String str) {
        o.g(lifecycleOwner, "lifecycleOwner");
        this.f309391d = lifecycleOwner;
        this.f309392e = str;
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f309393f = ((b3) objA).plus(b0.f293133a).plus(new w0(str == null ? "LiveScope" : str));
        this.f309394g = new c65.c();
        v.V(new a(this));
    }

    @Override // kotlinx.coroutines.x0
    public l getCoroutineContext() {
        return this.f309393f;
    }
}
