package ge;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class a implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public int f237642d;

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int i36 = this.f237642d + 1;
        this.f237642d = i36;
        d dVar = (d) this;
        View view2 = dVar.f237647e;
        if (i36 == 10) {
            view2.removeOnLayoutChangeListener(dVar);
            return;
        }
        boolean z16 = i16 == i17 && i16 == i19 && i16 == i18;
        if (i16 == i26 && i18 == i28 && i19 == i29 && i17 == i27 && !z16) {
            m2.j("Luggage.AppBrandWindowLayoutManager", "onLayoutChange: no changed, ignore", null);
            return;
        }
        g gVar = dVar.f237648f;
        if (gVar.getInitConfig() != null) {
            g.tuningRtContentView$default(gVar, "onConfigurationChanged", false, 2, null);
        }
        view2.removeOnLayoutChangeListener(dVar);
    }
}
