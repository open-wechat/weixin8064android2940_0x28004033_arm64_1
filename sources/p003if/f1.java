package p003if;

import af.p0;
import af.q;
import af.r0;
import android.content.Context;
import android.view.View;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.mm.sdk.platformtools.m2;
import l61.f;
import l61.l;
import t81.g1;

/* loaded from: classes8.dex */
public class f1 extends r0 {

    /* renamed from: e */
    public l f269682e;

    /* renamed from: f */
    public final /* synthetic */ g1 f269683f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(g1 g1Var, q qVar, g1 g1Var2) {
        super(qVar);
        this.f269683f = g1Var2;
        this.f269682e = null;
    }

    @Override // l61.l
    public f a() {
        return !this.f269683f.a() ? g().a() : r0.f2830c;
    }

    @Override // l61.l
    public void b(View view) {
        if (this.f269683f.a()) {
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
        if (this.f269683f.a()) {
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
        if (this.f269683f.a()) {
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
        return !this.f269683f.a() ? g().e(context) : new p0(this, context);
    }

    @Override // l61.l
    public void f(View view) {
        boolean zA = this.f269683f.a();
        String str = this.f2832a;
        if (zA) {
            m2.j(str, "onPlayEndWorkaround, view: " + view, null);
        } else if (view instanceof TextureImageViewLikeImpl) {
            g().f((TextureImageViewLikeImpl) view);
        } else {
            m2.s(str, "onPlayEndWorkaround, view is not instanceof TextureImageViewLikeImpl", null);
        }
    }

    public final l g() {
        if (this.f269682e == null) {
            this.f269682e = ((c1) e1.f269641c).a(this.f269683f);
        }
        return this.f269682e;
    }
}
