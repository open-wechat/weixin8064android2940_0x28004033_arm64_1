package wr0;

import java.lang.ref.WeakReference;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f416717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(WeakReference weakReference) {
        super(0);
        this.f416717d = weakReference;
    }

    @Override // di5.a
    public Object invoke() {
        kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new a(this.f416717d, null), 2, null);
        return f0.f319900a;
    }
}
