package com.tencent.mm.plugin.appbrand.service;

import android.widget.FrameLayout;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.page.de;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MagicBrushView f83564d;

    /* renamed from: e */
    public final /* synthetic */ int f83565e;

    /* renamed from: f */
    public final /* synthetic */ int f83566f;

    /* renamed from: g */
    public final /* synthetic */ int f83567g;

    /* renamed from: h */
    public final /* synthetic */ int f83568h;

    /* renamed from: i */
    public final /* synthetic */ int f83569i;

    /* renamed from: m */
    public final /* synthetic */ t f83570m;

    public q(t tVar, MagicBrushView magicBrushView, int i16, int i17, int i18, int i19, int i26) {
        this.f83570m = tVar;
        this.f83564d = magicBrushView;
        this.f83565e = i16;
        this.f83566f = i17;
        this.f83567g = i18;
        this.f83568h = i19;
        this.f83569i = i26;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f83570m;
        if (tVar.f83613d == null) {
            tVar.f83613d = new FrameLayout(tVar.f83615f.f83633f);
            de.a(((c0) tVar.f83615f.f83634g.F()).l0().f81871J, tVar.f83613d);
        }
        og.g gVar = tVar.f83614e;
        FrameLayout frameLayout = tVar.f83613d;
        int i16 = this.f83565e;
        MagicBrushView magicBrushView = this.f83564d;
        int iA = gVar.a(frameLayout, magicBrushView, i16);
        magicBrushView.setOpaque(false);
        int i17 = (int) ((c0) tVar.f83615f.f83634g.F()).getF139119d().getResources().getDisplayMetrics().density;
        int i18 = this.f83566f;
        if (i18 <= 0) {
            i18 = i17 * 100;
        }
        int i19 = this.f83567g;
        if (i19 <= 0) {
            i19 = i17 * 100;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i18, i19);
        layoutParams.setMargins(this.f83568h, this.f83569i, 0, 0);
        tVar.f83613d.addView(magicBrushView, iA, layoutParams);
        magicBrushView.setOpaque(false);
    }
}
