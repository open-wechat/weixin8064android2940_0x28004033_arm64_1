package y62;

import android.view.View;

/* loaded from: classes3.dex */
public final class kq implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431129d;

    public kq(er erVar) {
        this.f431129d = erVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i17 == i27 || i19 == i29) {
            return;
        }
        String str = er.V;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "addOnLayoutChangeListener change", null);
        at atVar = (at) this.f431129d.controller(at.class);
        if (atVar != null) {
            at.N3(atVar, true, atVar.O3(), false, 4, null);
        }
    }
}
