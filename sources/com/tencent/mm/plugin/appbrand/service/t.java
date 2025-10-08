package com.tencent.mm.plugin.appbrand.service;

import android.widget.FrameLayout;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;

/* loaded from: classes8.dex */
public class t implements fg.b0 {

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f83613d = null;

    /* renamed from: e, reason: collision with root package name */
    public final og.g f83614e = new og.g();

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f83615f;

    public t(v vVar) {
        this.f83615f = vVar;
    }

    @Override // fg.b0
    public void A(MagicBrushView magicBrushView) {
        v vVar = this.f83615f;
        if (vVar.f83634g.Q() != null) {
            vVar.f83634g.Q().g1(new s(this, magicBrushView));
        }
    }

    @Override // fg.b0
    public void m(MagicBrushView magicBrushView, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
    }

    @Override // fg.b0
    public MagicBrushView q() {
        MagicBrushView magicBrushView = new MagicBrushView(((c0) this.f83615f.f83634g.F()).getContext(), ng.y.TextureView);
        MagicBrush magicBrush = this.f83615f.f14190c;
        kotlin.jvm.internal.o.d(magicBrush);
        magicBrushView.setMagicBrush(magicBrush);
        magicBrushView.setUseRawAxisTouchEvent(true);
        return magicBrushView;
    }

    @Override // fg.b0
    public void r(MagicBrushView magicBrushView, int i16, int i17, int i18, int i19, int i26) {
        v vVar = this.f83615f;
        if (vVar.f83634g.Q() != null) {
            vVar.f83634g.Q().g1(new q(this, magicBrushView, i26, i18, i19, i16, i17));
        }
    }

    @Override // fg.b0
    public void y(MagicBrushView magicBrushView, int i16, int i17, int i18, int i19, int i26) {
        v vVar = this.f83615f;
        if (vVar.f83634g.Q() != null) {
            vVar.f83634g.Q().g1(new r(this, i18, i19, i16, i17, magicBrushView, i26));
        }
    }
}
