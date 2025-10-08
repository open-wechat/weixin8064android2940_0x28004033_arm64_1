package df;

import android.view.Surface;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;

/* loaded from: classes8.dex */
public class t extends af.i {

    /* renamed from: h, reason: collision with root package name */
    public Surface f210895h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f210896i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, TextureImageViewLikeImpl textureImageViewLikeImpl, Runnable runnable) {
        super(uVar, textureImageViewLikeImpl, runnable);
        this.f210896i = uVar;
        this.f210895h = null;
    }

    @Override // af.i
    public void b() {
    }

    @Override // af.i
    public boolean c(Surface surface, int i16, int i17) {
        boolean zN;
        try {
            Surface surface2 = this.f210895h;
            if (surface2 != null && surface2 == surface) {
                surface = null;
            }
            u uVar = this.f210896i;
            if (surface != null) {
                b bVar = uVar.f210897g.f303329a;
                bVar.f210832h = surface;
                zN = bVar.N(surface);
                if (zN) {
                    this.f210895h = surface;
                }
            } else {
                zN = true;
            }
            if (zN) {
                uVar.f210897g.b(i16, i17);
            }
            return zN;
        } catch (Exception unused) {
            return false;
        }
    }
}
