package ri0;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f346221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(u1 u1Var) {
        super(0);
        this.f346221d = u1Var;
    }

    @Override // di5.a
    public Object invoke() {
        u1 u1Var = this.f346221d;
        m2.j(u1Var.f346237f, "unsetOutputSurface", null);
        u1Var.f346241m = null;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        u1Var.f346244p = true;
        return oh5.f0.f319900a;
    }
}
