package m22;

import android.view.View;
import kotlin.jvm.internal.o;
import s65.n0;

/* loaded from: classes2.dex */
public final class d extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f302048a;

    public d(h hVar) {
        this.f302048a = hVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        o.g(view, "view");
        if (z16) {
            h.a(this.f302048a, false, true);
        }
    }
}
