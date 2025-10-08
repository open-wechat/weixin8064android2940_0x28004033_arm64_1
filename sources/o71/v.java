package o71;

import android.util.Size;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.List;

/* loaded from: classes14.dex */
public class v implements k9.t, d8.n, p8.f, y8.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f317045d;

    public v(x xVar, k kVar) {
        this.f317045d = xVar;
    }

    @Override // d8.n
    public void A(Format format) {
        this.f317045d.A.A(format);
    }

    @Override // y8.k
    public void a(List list) {
    }

    @Override // d8.n
    public void d(String str, long j16, long j17) {
        this.f317045d.A.d(str, j16, j17);
    }

    @Override // d8.n
    public void e(e8.f fVar) {
        x xVar = this.f317045d;
        xVar.A.C();
        xVar.W = fVar;
    }

    @Override // k9.t
    public void f(e8.f fVar) {
        x xVar = this.f317045d;
        xVar.A.C();
        xVar.V = fVar;
    }

    @Override // d8.n
    public void g(e8.f fVar) {
        x xVar = this.f317045d;
        xVar.A.g(fVar);
        xVar.W = null;
    }

    @Override // k9.t
    public void h(int i16, long j16) {
        this.f317045d.A.C();
    }

    @Override // k9.t
    public void j(e8.f fVar) {
        x xVar = this.f317045d;
        xVar.A.j(fVar);
        xVar.V = null;
    }

    @Override // k9.t
    public void l(int i16, int i17, int i18, float f16) {
        x xVar = this.f317045d;
        xVar.A.l(i16, i17, i18, f16);
        xVar.getClass();
        Size size = new Size(i16, i17);
        int width = size.getWidth();
        int height = size.getHeight();
        xVar.F = width;
        xVar.G = height;
        xVar.I(width, height);
    }

    @Override // k9.t
    public void p(String str, long j16, long j17) {
        this.f317045d.A.C();
    }

    @Override // d8.n
    public void q(int i16) {
        this.f317045d.A.getClass();
    }

    @Override // k9.t
    public void r(Surface surface) {
        x xVar = this.f317045d;
        xVar.A.r(surface);
        xVar.F(3, 0);
    }

    @Override // p8.f
    public void s(Metadata metadata) {
        this.f317045d.A.F(metadata, "  ");
    }

    @Override // k9.t
    public void t(Format format) {
        this.f317045d.A.t(format);
    }

    @Override // d8.n
    public void v(int i16, long j16, long j17) {
        this.f317045d.A.v(i16, j16, j17);
    }
}
