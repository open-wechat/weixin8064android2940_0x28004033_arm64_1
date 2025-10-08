package df;

import af.p0;
import af.r0;
import android.content.Context;
import android.view.View;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class y extends r0 {

    /* renamed from: e */
    public l61.l f210901e;

    /* renamed from: f */
    public final /* synthetic */ m81.o f210902f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, af.q qVar, m81.o oVar) {
        super(qVar);
        this.f210902f = oVar;
        this.f210901e = null;
    }

    @Override // l61.l
    public l61.f a() {
        return !this.f210902f.a() ? g().a() : r0.f2830c;
    }

    @Override // l61.l
    public void b(View view) {
        if (this.f210902f.a()) {
            return;
        }
        if (view instanceof TextureImageViewLikeImpl) {
            g().b((TextureImageViewLikeImpl) view);
        } else {
            m2.s(this.f2832a, "recycleVideoContainerView, view is not instanceof TextureImageViewLikeImpl", null);
        }
    }

    @Override // af.r0, l61.l
    public void c(View view, Runnable runnable) {
        if (this.f210902f.a()) {
            super.c(view, runnable);
            return;
        }
        if (view instanceof TextureImageViewLikeImpl) {
            g().c((TextureImageViewLikeImpl) view, runnable);
            return;
        }
        String str = this.f2832a;
        m2.s(str, "transferTo, view is not instanceof TextureImageViewLikeImpl", null);
        if (runnable != null) {
            m2.j(str, "transferTo, run afterTransferToTask when view is not instanceof TextureImageViewLikeImpl", null);
            runnable.run();
        }
    }

    @Override // af.r0, l61.l
    public void d(View view, Runnable runnable) {
        if (this.f210902f.a()) {
            super.d(view, runnable);
            return;
        }
        if (view instanceof TextureImageViewLikeImpl) {
            g().d((TextureImageViewLikeImpl) view, runnable);
            return;
        }
        String str = this.f2832a;
        m2.s(str, "transferFrom, view is not instanceof TextureImageViewLikeImpl", null);
        if (runnable != null) {
            m2.j(str, "transferFrom, run afterTransferFromTask when view is not instanceof TextureImageViewLikeImpl", null);
            runnable.run();
        }
    }

    @Override // l61.l
    public View e(Context context) {
        return !this.f210902f.a() ? g().e(context) : new p0(this, context);
    }

    @Override // l61.l
    public void f(View view) {
        boolean zA = this.f210902f.a();
        String str = this.f2832a;
        if (zA) {
            m2.j(str, "onPlayEndWorkaround, view: " + view, null);
        } else if (view instanceof TextureImageViewLikeImpl) {
            g().f((TextureImageViewLikeImpl) view);
        } else {
            m2.s(str, "onPlayEndWorkaround, view is not instanceof TextureImageViewLikeImpl", null);
        }
    }

    public final l61.l g() {
        if (this.f210901e == null) {
            this.f210901e = ((v) x.f210898c).a(this.f210902f);
        }
        return this.f210901e;
    }
}
