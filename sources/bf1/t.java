package bf1;

import android.util.Size;
import android.view.Surface;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ext_texture.MBExternalTexturePlugin;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class t implements p003if.a {

    /* renamed from: a */
    public p003if.f f15038a;

    /* renamed from: b */
    public boolean f15039b;

    /* renamed from: c */
    public Surface f15040c;

    /* renamed from: d */
    public WeakReference f15041d;

    /* renamed from: e */
    public Size f15042e;

    /* renamed from: f */
    public volatile Surface f15043f;

    public final void a() {
        hd.q qVar;
        if (this.f15039b) {
            return;
        }
        Surface surface = this.f15040c;
        WeakReference weakReference = this.f15041d;
        h7 h7Var = weakReference != null ? (h7) weakReference.get() : null;
        Size size = this.f15042e;
        if (surface == null || h7Var == null || size == null) {
            return;
        }
        c0 c0VarC1 = h7Var.c1();
        MagicBrush magicBrushY = (c0VarC1 == null || (qVar = (hd.q) c0VarC1.H0(hd.q.class)) == null) ? null : qVar.y();
        if (magicBrushY == null) {
            m2.e("MicroMsg.VideoCanvasExtTextureProducerMBImpl", "tryRegisterProducerIfNeed, magicBrush is null", null);
            return;
        }
        MBExternalTexturePlugin mBExternalTexturePlugin = magicBrushY.f30021e;
        kotlin.jvm.internal.o.f(mBExternalTexturePlugin, "getExternalTexturePlugin(...)");
        p003if.f fVar = this.f15038a;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("videoPluginHandler");
            throw null;
        }
        ig.a.a(mBExternalTexturePlugin, "video", fVar.f298014d, size.getWidth(), size.getHeight(), surface, new s(this, surface), null, false, 192, null);
        this.f15039b = true;
    }
}
