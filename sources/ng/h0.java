package ng;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class h0 implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MagicBrushView f311019a;

    public h0(MagicBrushView magicBrushView) {
        this.f311019a = magicBrushView;
    }

    @Override // ng.t
    public void a(Object surface, boolean z16) {
        kotlin.jvm.internal.o.g(surface, "surface");
        MagicBrushView magicBrushView = this.f311019a;
        hg.i.b("MagicBrushView", "onSurfaceDestroyed %s, %d, %d", surface, Integer.valueOf(magicBrushView.getWidth()), Integer.valueOf(magicBrushView.getHeight()));
        magicBrushView.getSurfaceListener().d(new d0(surface));
        try {
            if (surface instanceof Surface) {
                MagicBrush magicBrush = magicBrushView.f30096n;
                if (magicBrush == null) {
                    kotlin.jvm.internal.o.o("magicbrush");
                    throw null;
                }
                magicBrush.l(magicBrushView.getVirtualElementId(), (Surface) surface, z16);
            } else {
                if (!(surface instanceof SurfaceTexture)) {
                    String str = String.format("SurfaceType invalid. [%s]", Arrays.copyOf(new Object[]{surface}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    throw new RuntimeException(str);
                }
                MagicBrush magicBrush2 = magicBrushView.f30096n;
                if (magicBrush2 == null) {
                    kotlin.jvm.internal.o.o("magicbrush");
                    throw null;
                }
                magicBrush2.k(magicBrushView.getVirtualElementId(), (SurfaceTexture) surface, true);
            }
        } finally {
            magicBrushView.getSurfaceListener().d(new e0(surface));
        }
    }

    @Override // ng.t
    public void b(Object surface, int i16, int i17, boolean z16, boolean z17) {
        c0 c0Var = c0.f310998d;
        kotlin.jvm.internal.o.g(surface, "surface");
        hg.i.b("MagicBrushView", "onSurfaceAvailable %s, %d, %d", surface, Integer.valueOf(i16), Integer.valueOf(i17));
        MagicBrushView magicBrushView = this.f311019a;
        magicBrushView.getSurfaceListener().d(new a0(surface, i16, i17));
        try {
            if (surface instanceof Surface) {
                MagicBrush magicBrush = magicBrushView.f30096n;
                if (magicBrush == null) {
                    kotlin.jvm.internal.o.o("magicbrush");
                    throw null;
                }
                magicBrush.i(magicBrushView.getCanvasId(), magicBrushView.getVirtualElementId(), (Surface) surface, i16, i17, z17);
            } else {
                if (!(surface instanceof SurfaceTexture)) {
                    String str = String.format("SurfaceType invalid. [%s]", Arrays.copyOf(new Object[]{surface}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    throw new RuntimeException(str);
                }
                MagicBrush magicBrush2 = magicBrushView.f30096n;
                if (magicBrush2 == null) {
                    kotlin.jvm.internal.o.o("magicbrush");
                    throw null;
                }
                magicBrush2.h(magicBrushView.getCanvasId(), magicBrushView.getVirtualElementId(), (SurfaceTexture) surface, i16, i17, z16);
            }
        } finally {
            magicBrushView.getSurfaceListener().d(new b0(surface, i16, i17));
            magicBrushView.getClass();
            magicBrushView.getPreparedListeners().d(c0Var);
            magicBrushView.getPreparedListeners().b();
        }
    }

    @Override // ng.t
    public void c(Object surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        hg.i.b("MagicBrushView", "onSurfaceSizeChanged %s, %d, %d", surface, Integer.valueOf(i16), Integer.valueOf(i17));
        MagicBrushView magicBrushView = this.f311019a;
        magicBrushView.getSurfaceListener().d(new f0(surface, i16, i17));
        try {
            if (surface instanceof Surface) {
                MagicBrush magicBrush = magicBrushView.f30096n;
                if (magicBrush == null) {
                    kotlin.jvm.internal.o.o("magicbrush");
                    throw null;
                }
                magicBrush.j(magicBrushView.getVirtualElementId(), (Surface) surface, i16, i17);
            } else {
                if (!(surface instanceof SurfaceTexture)) {
                    String str = String.format("SurfaceType invalid. [%s]", Arrays.copyOf(new Object[]{surface}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    throw new RuntimeException(str);
                }
                MagicBrush magicBrush2 = magicBrushView.f30096n;
                if (magicBrush2 == null) {
                    kotlin.jvm.internal.o.o("magicbrush");
                    throw null;
                }
                int virtualElementId = magicBrushView.getVirtualElementId();
                SurfaceTexture surfaceTexture = (SurfaceTexture) surface;
                hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.notifyWindowChanged ", new Object[0]);
                if (magicBrush2.f30018b.enable_window_refactor) {
                    magicBrush2.j(virtualElementId, null, i16, i17);
                } else {
                    if (virtualElementId < 0) {
                        throw new IllegalArgumentException("windowId < 0");
                    }
                    magicBrush2.o(new fg.u(magicBrush2, surfaceTexture, virtualElementId, i16, i17));
                }
            }
        } finally {
            magicBrushView.getSurfaceListener().d(new g0(surface, i16, i17));
        }
    }
}
