package ri0;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f346284e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f346285f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(j0 j0Var, Object obj, boolean z16) {
        super(0);
        this.f346283d = j0Var;
        this.f346284e = obj;
        this.f346285f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        EGLSurface eGLSurface;
        StringBuilder sb6 = new StringBuilder("setOutputSurface from ");
        j0 j0Var = this.f346283d;
        Object obj = j0Var.f346181o;
        sb6.append(obj != null ? obj.hashCode() : 0);
        sb6.append(" to ");
        Object obj2 = this.f346284e;
        sb6.append(obj2 != null ? obj2.hashCode() : 0);
        sb6.append(",releaeOldSurface:");
        boolean z16 = this.f346285f;
        sb6.append(z16);
        m2.j("MicroMsg.LiveCoreRender", sb6.toString(), null);
        if (z16 && obj2 != null && !kotlin.jvm.internal.o.b(obj2, j0Var.f346181o) && (eGLSurface = j0Var.f346180n) != null) {
            um0.h hVar = j0Var.f346178i;
            if ((hVar != null ? hVar.f374256a : null) != null) {
                EGL14.eglDestroySurface(hVar != null ? hVar.f374256a : null, eGLSurface);
                j0Var.f346180n = null;
                j0Var.f346181o = null;
            }
        }
        if (obj2 != null) {
            j0Var.f346180n = null;
            j0Var.f346181o = obj2;
        }
        return oh5.f0.f319900a;
    }
}
