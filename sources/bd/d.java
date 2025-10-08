package bd;

import com.tencent.mm.plugin.appbrand.jsruntime.x;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d extends og.h implements x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(final di5.a fn6) {
        super(new Runnable(fn6) { // from class: bd.h

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f14193d;

            {
                o.g(fn6, "function");
                this.f14193d = fn6;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f14193d.invoke();
            }
        });
        o.g(fn6, "fn");
    }
}
