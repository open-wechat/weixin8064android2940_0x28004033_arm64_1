package hf;

import android.graphics.PointF;
import android.util.Size;
import android.view.Surface;
import ff.i0;
import ff.o;

/* loaded from: classes8.dex */
public final class b implements g, c, d, e {

    /* renamed from: g, reason: collision with root package name */
    public static final a f261059g = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public final b f261060d;

    /* renamed from: e, reason: collision with root package name */
    public final b f261061e;

    /* renamed from: f, reason: collision with root package name */
    public final b f261062f;

    public b(i0 livePusherBroker, o livePusher) {
        kotlin.jvm.internal.o.g(livePusherBroker, "livePusherBroker");
        kotlin.jvm.internal.o.g(livePusher, "livePusher");
        this.f261060d = this;
        this.f261061e = this;
        this.f261062f = this;
    }

    @Override // hf.e
    public void a(int i16) {
    }

    @Override // hf.g
    public e e() {
        return this.f261062f;
    }

    @Override // hf.g
    public void f(Size size) {
        kotlin.jvm.internal.o.g(size, "size");
    }

    @Override // hf.g
    public void g(Surface previewSurface) {
        kotlin.jvm.internal.o.g(previewSurface, "previewSurface");
    }

    @Override // hf.g
    public boolean h(ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        return false;
    }

    @Override // hf.g
    public void i(ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
    }

    @Override // hf.c
    public void j(int i16) {
    }

    @Override // hf.g
    public d k() {
        return this.f261061e;
    }

    @Override // hf.g
    public void l() {
    }

    @Override // hf.g
    public void m(ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
    }

    @Override // hf.d
    public void n(PointF pos) {
        kotlin.jvm.internal.o.g(pos, "pos");
    }

    @Override // hf.g
    public c o() {
        return this.f261060d;
    }
}
