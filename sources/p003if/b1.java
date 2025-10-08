package p003if;

import af.i;
import af.j;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.mm.sdk.platformtools.m2;
import t81.g1;

/* loaded from: classes8.dex */
public class b1 extends j {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f269626g;

    public b1(c1 c1Var, g1 g1Var) {
        this.f269626g = g1Var;
    }

    @Override // l61.l
    public void d(View view, Runnable runnable) {
        m2.j(this.f2814a, "transferFrom, textureView: " + ((TextureImageViewLikeImpl) view), null);
        this.f2817d = false;
        h(runnable);
    }

    @Override // l61.l
    public View e(Context context) {
        TextureImageViewLikeImpl textureImageViewLikeImpl = new TextureImageViewLikeImpl(context, null);
        g1 g1Var = this.f269626g;
        g1Var.f362298a.f269674y1 = new d(g1Var, textureImageViewLikeImpl);
        return textureImageViewLikeImpl;
    }

    @Override // af.j
    public i g(View view, Runnable runnable) {
        return new a1(this, (TextureImageViewLikeImpl) view, runnable);
    }

    public final void h(Runnable runnable) {
        g1 g1Var = this.f269626g;
        f fVar = g1Var.f362298a;
        f fVar2 = g1Var.f362298a;
        Surface surface = fVar.f269645g;
        String str = this.f2814a;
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
            fVar2.T(surface);
            if (runnable != null) {
                fVar2.getClass();
                m2.j(str, "transferFrom, run afterTransferFromTask when originSurfaceTexture is null", null);
                runnable.run();
            }
        } catch (Exception unused) {
        }
    }
}
