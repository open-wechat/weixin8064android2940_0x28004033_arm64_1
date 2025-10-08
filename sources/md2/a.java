package md2;

import android.content.Context;
import com.tencent.mm.particles.ConfettiView;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes9.dex */
public final class a implements fy0.i {

    /* renamed from: a */
    public ConcurrentLinkedQueue f303933a;

    public final fy0.j a(Context context, fy0.f generator, fy0.k source, hy0.a renderStrategy) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(generator, "generator");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(renderStrategy, "renderStrategy");
        if (this.f303933a == null) {
            this.f303933a = new ConcurrentLinkedQueue();
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f303933a;
        fy0.j jVar = concurrentLinkedQueue != null ? (fy0.j) concurrentLinkedQueue.poll() : null;
        if (jVar != null) {
            jVar.c(generator, source, renderStrategy, ConfettiView.a(context));
            jVar.f234049l = 0.001f;
            jVar.f234050m = 999.99994f;
            jVar.f234053p = 0.0f;
            jVar.f234054q = 0.0f;
            jVar.f234055r = -0.36f;
            jVar.f234056s = 0.05f;
            jVar.D = 1000L;
            jVar.f234047j = 1;
            jVar.H = this;
            return jVar;
        }
        fy0.j jVar2 = new fy0.j(context, generator, source, renderStrategy);
        jVar2.f234049l = 0.001f;
        jVar2.f234050m = 999.99994f;
        jVar2.f234053p = 0.0f;
        jVar2.f234054q = 0.0f;
        jVar2.f234055r = -0.36f;
        jVar2.f234056s = 0.05f;
        jVar2.D = 1000L;
        jVar2.f234047j = 1;
        jVar2.H = this;
        return jVar2;
    }
}
