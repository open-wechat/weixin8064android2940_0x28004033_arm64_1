package hd;

import com.tencent.magicbrush.ui.MagicBrushView;

/* loaded from: classes8.dex */
public class g implements ng.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f260586a;

    public g(a aVar) {
        this.f260586a = aVar;
    }

    @Override // ng.l
    public void a(MagicBrushView magicBrushView) {
        a aVar = this.f260586a;
        o oVar = new o(aVar, null);
        magicBrushView.getClass();
        magicBrushView.renderingContextListeners.a(oVar);
        magicBrushView.surfaceListener.a(new n(aVar, null));
    }

    @Override // ng.l
    public void b(MagicBrushView magicBrushView) {
    }
}
