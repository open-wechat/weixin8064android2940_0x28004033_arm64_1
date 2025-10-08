package ff;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class g1 extends af.j {

    /* renamed from: g, reason: collision with root package name */
    public final e0 f228502g;

    public g1(e0 originVideoContainer) {
        kotlin.jvm.internal.o.g(originVideoContainer, "originVideoContainer");
        this.f228502g = originVideoContainer;
    }

    @Override // l61.l
    public void d(View view, Runnable runnable) {
        TextureImageViewLikeImpl textureImageViewLike = (TextureImageViewLikeImpl) view;
        kotlin.jvm.internal.o.g(textureImageViewLike, "textureImageViewLike");
        String str = this.f2814a;
        m2.j(str, "transferFrom, textureView: " + textureImageViewLike, null);
        this.f2817d = false;
        e0 e0Var = this.f228502g;
        Surface surface = e0Var.f228484a.f228508h;
        if (surface == null || !surface.isValid()) {
            m2.s(str, "transferFrom, originSurface is invalid", null);
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        try {
            if (e0Var.o(surface)) {
                i0 i0Var = e0Var.f228484a;
                e0Var.p(i0Var.f228514q, i0Var.f228515r);
            }
            if (runnable != null) {
                runnable.run();
            }
        } catch (Exception unused) {
        }
    }

    @Override // l61.l
    public View e(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new TextureImageViewLikeImpl(context, null);
    }

    @Override // af.j
    public af.i g(View view, Runnable runnable) {
        TextureImageViewLikeImpl textureImageViewLike = (TextureImageViewLikeImpl) view;
        kotlin.jvm.internal.o.g(textureImageViewLike, "textureImageViewLike");
        return new f1(this, textureImageViewLike, runnable);
    }
}
