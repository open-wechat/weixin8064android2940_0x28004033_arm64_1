package jd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.page.cb;
import com.tencent.mm.plugin.appbrand.page.ua;
import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public class e extends FrameLayout implements cb {

    /* renamed from: d, reason: collision with root package name */
    public d f279251d;

    public e(Context context) {
        super(context);
        this.f279251d = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.cb
    public void a(ua uaVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.fa
    public void d(int i16, int i17, int i18, int i19, View view) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.cb
    public ViewGroup getContainer() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.k8
    public void i(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ca
    public void j(boolean z16, int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.cb
    public void l(za zaVar) {
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if ((view instanceof CoverViewContainer) && !view.hasOnClickListeners()) {
            view.setOnTouchListener(new c(null));
        }
        d dVar = this.f279251d;
        if (dVar != null) {
            dVar.B(view);
        }
    }

    public void setNativeWidgetAddedCallback(d dVar) {
        this.f279251d = dVar;
    }

    public void setupWebViewTouchInterceptor(za zaVar) {
    }
}
