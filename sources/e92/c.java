package e92;

import android.view.Choreographer;
import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements Choreographer.FrameCallback, e {

    /* renamed from: d, reason: collision with root package name */
    public d f219884d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f219885e;

    @Override // e92.e
    public void a() {
        this.f219885e = false;
        Choreographer.getInstance().removeFrameCallback(this);
    }

    @Override // e92.e
    public void b(d callback) {
        o.g(callback, "callback");
        this.f219884d = callback;
    }

    @Override // e92.e
    public void c(p82.e eVar) {
    }

    @Override // e92.e
    public void d() {
        this.f219885e = true;
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        d dVar = this.f219884d;
        if (dVar != null) {
            ((KtvRenderLayoutView) dVar).b();
        }
        if (this.f219885e) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
