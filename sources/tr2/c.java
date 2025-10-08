package tr2;

import android.graphics.SurfaceTexture;
import androidx.lifecycle.b0;
import androidx.lifecycle.j0;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;
import rr2.g;
import vd4.p1;
import vd4.q;
import vd4.x1;

/* loaded from: classes13.dex */
public final class c implements y {

    /* renamed from: d, reason: collision with root package name */
    public final SurfaceTexture f366729d;

    /* renamed from: e, reason: collision with root package name */
    public b f366730e;

    /* renamed from: f, reason: collision with root package name */
    public p f366731f;

    /* renamed from: g, reason: collision with root package name */
    public final b0 f366732g;

    public c(SurfaceTexture st5) {
        o.g(st5, "st");
        this.f366729d = st5;
        this.f366732g = new b0(this);
        new j0().observe(this, new a(this));
    }

    public final void a() {
        b bVar = this.f366730e;
        if (bVar != null) {
            g gVar = (g) bVar;
            m2.s("MicroMsg.FlutterVoipMgr", "onSurfaceTextureDestroy", null);
            p1 p1Var = gVar.f348735a;
            p1Var.getClass();
            q renderGLSurface = gVar.f348736b;
            o.g(renderGLSurface, "renderGLSurface");
            x1 x1Var = p1Var.f381093g;
            if (x1Var != null) {
                x1Var.c(renderGLSurface, gVar.f348737c);
            }
        }
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f366732g;
    }
}
