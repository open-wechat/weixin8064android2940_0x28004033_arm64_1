package ir0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import xq0.f8;

/* loaded from: classes6.dex */
public final class k extends gj3.i {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f272125b;

    public k(n nVar) {
        this.f272125b = nVar;
    }

    @Override // gj3.c
    public void b(fj3.u layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f272125b.f272136j = false;
        di5.a aVar = this.f272125b.f272133g;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // gj3.c
    public void c(fj3.u layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        l lVar = this.f272125b.f272134h;
        if (lVar != null) {
            ((f8) lVar).f426355a.getRootView().setEnabled(true);
        }
    }

    @Override // gj3.c
    public void d(fj3.u layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        di5.a aVar = this.f272125b.f272132f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // gj3.c
    public void e(fj3.u layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        l lVar = this.f272125b.f272134h;
    }

    @Override // gj3.c
    public void f(fj3.u layout, float f16, String source) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.f(layout, f16, source);
        n nVar = this.f272125b;
        l lVar = nVar.f272134h;
        if (lVar != null) {
            float f17 = nVar.f272130d;
            f8 f8Var = (f8) lVar;
            float f18 = 1;
            float f19 = f8Var.f426356b - f18;
            float f26 = f8Var.f426357c;
            float f27 = ((f19 / (0 - f26)) * ((f26 > f16 ? f16 : f26) - f26)) + f18;
            ShootComposingPluginLayout shootComposingPluginLayout = f8Var.f426355a;
            shootComposingPluginLayout.getTemplateSurfaceParent().setScaleX(f27);
            shootComposingPluginLayout.getTemplateSurfaceParent().setScaleY(f27);
            MoreTemplateFakeView moreTemplateFakeView = f8Var.f426358d;
            float fakeShootButtonSize = moreTemplateFakeView.getFakeShootButtonSize();
            float f28 = f16 < fakeShootButtonSize ? (fakeShootButtonSize - f16) / fakeShootButtonSize : 0.0f;
            moreTemplateFakeView.setAlpha(f28);
            shootComposingPluginLayout.getFavoritePlugin().d(f28);
        }
    }
}
