package or2;

import android.graphics.SurfaceTexture;
import android.util.Size;
import androidx.lifecycle.b0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import di5.p;

/* loaded from: classes12.dex */
public class h implements y {

    /* renamed from: d, reason: collision with root package name */
    public final SurfaceTexture f321501d;

    /* renamed from: e, reason: collision with root package name */
    public i f321502e = null;

    /* renamed from: f, reason: collision with root package name */
    public p f321503f = null;

    /* renamed from: g, reason: collision with root package name */
    public final b0 f321504g = new b0(this);

    public h(SurfaceTexture surfaceTexture) {
        j0 j0Var = new j0();
        this.f321501d = surfaceTexture;
        j0Var.observe(this, new k0() { // from class: or2.h$$b
            @Override // androidx.lifecycle.k0
            public final void onChanged(Object obj) {
                Size size = (Size) obj;
                i iVar = this.f321506d.f321502e;
                if (iVar != null) {
                    iVar.a(size.getWidth(), size.getHeight());
                }
            }
        });
    }

    @Override // androidx.lifecycle.y
    public o getLifecycle() {
        return this.f321504g;
    }
}
