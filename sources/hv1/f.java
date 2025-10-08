package hv1;

import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import javax.microedition.khronos.opengles.GL10;
import lc0.u;
import wm4.k4;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f265265d;

    /* renamed from: e */
    public final /* synthetic */ boolean f265266e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f265267f;

    public f(j jVar, boolean z16, di5.a aVar) {
        this.f265265d = jVar;
        this.f265266e = z16;
        this.f265267f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f265265d;
        k kVar = jVar.f265279i;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("renderer");
            throw null;
        }
        GL10 gl10 = jVar.f265278h;
        if (gl10 == null) {
            kotlin.jvm.internal.o.o("gl");
            throw null;
        }
        kVar.onSurfaceCreated(gl10, jVar.f265277g);
        k kVar2 = jVar.f265279i;
        if (kVar2 == null) {
            kotlin.jvm.internal.o.o("renderer");
            throw null;
        }
        GL10 gl102 = jVar.f265278h;
        if (gl102 == null) {
            kotlin.jvm.internal.o.o("gl");
            throw null;
        }
        jVar.getClass();
        jVar.getClass();
        kVar2.onSurfaceChanged(gl102, km.f31538e, km.f31538e);
        k kVar3 = jVar.f265279i;
        if (kVar3 == null) {
            kotlin.jvm.internal.o.o("renderer");
            throw null;
        }
        kVar3.f265293i = this.f265266e;
        try {
            k4 k4Var = new k4(0, false, false, false, false, false, u.f297411f, null, false, 445, null);
            kVar3.f265310z = k4Var;
            k4Var.K(640, 640);
            k4 k4Var2 = kVar3.f265310z;
            if (k4Var2 != null) {
                k4Var2.I(kVar3.f265293i);
            }
            k4 k4Var3 = kVar3.f265310z;
            if (k4Var3 != null) {
                k4Var3.i(kVar3.f265286b);
            }
        } catch (Exception unused) {
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markSdkSegmentInitFailed", null);
            g0.INSTANCE.z(1012L, 45L);
        }
        di5.a aVar = this.f265267f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
