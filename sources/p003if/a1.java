package p003if;

import af.i;
import android.view.Surface;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;

/* loaded from: classes8.dex */
public class a1 extends i {

    /* renamed from: h */
    public Surface f269623h;

    /* renamed from: i */
    public final /* synthetic */ b1 f269624i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var, TextureImageViewLikeImpl textureImageViewLikeImpl, Runnable runnable) {
        super(b1Var, textureImageViewLikeImpl, runnable);
        this.f269624i = b1Var;
        this.f269623h = null;
    }

    @Override // af.i
    public void b() {
        this.f269624i.h(null);
    }

    @Override // af.i
    public boolean c(Surface surface, int i16, int i17) {
        Surface surface2 = this.f269623h;
        if (surface2 != null && surface2 == surface) {
            return true;
        }
        try {
            boolean zT = this.f269624i.f269626g.f362298a.T(surface);
            if (zT) {
                this.f269623h = surface;
            }
            return zT;
        } catch (Exception unused) {
            return false;
        }
    }
}
