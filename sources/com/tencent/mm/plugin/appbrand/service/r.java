package com.tencent.mm.plugin.appbrand.service;

import android.widget.FrameLayout;
import com.tencent.magicbrush.ui.MagicBrushView;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f83577d;

    /* renamed from: e */
    public final /* synthetic */ int f83578e;

    /* renamed from: f */
    public final /* synthetic */ int f83579f;

    /* renamed from: g */
    public final /* synthetic */ int f83580g;

    /* renamed from: h */
    public final /* synthetic */ MagicBrushView f83581h;

    /* renamed from: i */
    public final /* synthetic */ int f83582i;

    /* renamed from: m */
    public final /* synthetic */ t f83583m;

    public r(t tVar, int i16, int i17, int i18, int i19, MagicBrushView magicBrushView, int i26) {
        this.f83583m = tVar;
        this.f83577d = i16;
        this.f83578e = i17;
        this.f83579f = i18;
        this.f83580g = i19;
        this.f83581h = magicBrushView;
        this.f83582i = i26;
    }

    @Override // java.lang.Runnable
    public void run() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f83577d, this.f83578e);
        layoutParams.setMargins(this.f83579f, this.f83580g, 0, 0);
        t tVar = this.f83583m;
        og.g gVar = tVar.f83614e;
        FrameLayout frameLayout = tVar.f83613d;
        int i16 = this.f83582i;
        MagicBrushView magicBrushView = this.f83581h;
        int iA = gVar.a(frameLayout, magicBrushView, i16);
        if (iA == -2) {
            magicBrushView.setLayoutParams(layoutParams);
            magicBrushView.requestLayout();
        } else {
            tVar.f83613d.removeView(magicBrushView);
            tVar.f83613d.addView(magicBrushView, iA, layoutParams);
        }
        magicBrushView.setOpaque(false);
    }
}
