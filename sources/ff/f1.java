package ff;

import android.view.Surface;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;

/* loaded from: classes8.dex */
public final class f1 extends af.i {

    /* renamed from: h */
    public Surface f228495h;

    /* renamed from: i */
    public final /* synthetic */ g1 f228496i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(g1 g1Var, TextureImageViewLikeImpl textureImageViewLike, Runnable runnable) {
        super(g1Var, textureImageViewLike, runnable);
        kotlin.jvm.internal.o.g(textureImageViewLike, "textureImageViewLike");
        this.f228496i = g1Var;
    }

    @Override // af.i
    public void b() {
    }

    @Override // af.i
    public boolean c(Surface surface, int i16, int i17) {
        boolean zO;
        kotlin.jvm.internal.o.g(surface, "surface");
        try {
            Surface surface2 = this.f228495h;
            if (surface2 != null && surface2 == surface) {
                surface = null;
            }
            g1 g1Var = this.f228496i;
            if (surface != null) {
                zO = g1Var.f228502g.o(surface);
                if (zO) {
                    this.f228495h = surface;
                }
            } else {
                zO = true;
            }
            if (!zO) {
                return zO;
            }
            g1Var.f228502g.p(i16, i17);
            return zO;
        } catch (Exception unused) {
            return false;
        }
    }
}
