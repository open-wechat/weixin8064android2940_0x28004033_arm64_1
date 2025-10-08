package df;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class u extends af.j {

    /* renamed from: g */
    public final /* synthetic */ m81.o f210897g;

    public u(v vVar, m81.o oVar) {
        this.f210897g = oVar;
    }

    @Override // l61.l
    public void d(View view, Runnable runnable) {
        String str = this.f2814a;
        m2.j(str, "transferFrom, textureView: " + ((TextureImageViewLikeImpl) view), null);
        this.f2817d = false;
        m81.o oVar = this.f210897g;
        b bVar = oVar.f303329a;
        b bVar2 = oVar.f303329a;
        Surface surface = bVar.f210831g;
        if (surface == null || !surface.isValid()) {
            m2.s(str, "transferFrom, originSurface is invalid", null);
            if (runnable != null) {
                m2.j(str, "transferFrom, run afterTransferFromTask when originSurface is invalid", null);
                runnable.run();
                return;
            }
            return;
        }
        try {
            bVar2.f210832h = surface;
            if (bVar2.N(surface)) {
                oVar.b(bVar2.f210838q, bVar2.f210839r);
            }
            if (runnable != null) {
                bVar2.getClass();
                m2.j(str, "transferFrom, run afterTransferFromTask when originSurfaceTexture is null", null);
                runnable.run();
            }
        } catch (Exception unused) {
        }
    }

    @Override // l61.l
    public View e(Context context) {
        return new TextureImageViewLikeImpl(context, null);
    }

    @Override // af.j
    public af.i g(View view, Runnable runnable) {
        return new t(this, (TextureImageViewLikeImpl) view, runnable);
    }
}
