package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerThumbSeekBar f140283d;

    public t(RecyclerThumbSeekBar recyclerThumbSeekBar) {
        this.f140283d = recyclerThumbSeekBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140283d;
        try {
            recyclerThumbSeekBar.f140078p.setCursorPos(-1.0f);
            recyclerThumbSeekBar.f140077o = new z(recyclerThumbSeekBar, null);
            int i16 = 1000;
            int iA = RecyclerThumbSeekBar.a(recyclerThumbSeekBar, (recyclerThumbSeekBar.f140080r.f66757h * 1000) + 1000);
            int iMax = Math.max(recyclerThumbSeekBar.f140080r.f66758i * 1000, 2500);
            if (iMax > 1000) {
                i16 = iMax;
            }
            int iA2 = RecyclerThumbSeekBar.a(recyclerThumbSeekBar, i16);
            int width = (recyclerThumbSeekBar.getWidth() - iA) / 2;
            recyclerThumbSeekBar.f140079q = width;
            SliderSeekBar sliderSeekBar = recyclerThumbSeekBar.f140078p;
            sliderSeekBar.getClass();
            sliderSeekBar.post(new i1(sliderSeekBar, iA, width, iA2));
            m2.j("RecyclerThumbSeekBar", "RecyclerThumbSeekBar.run(212) width %d", Integer.valueOf(recyclerThumbSeekBar.getWidth()));
            z zVar = recyclerThumbSeekBar.f140077o;
            int width2 = recyclerThumbSeekBar.getWidth();
            int i17 = recyclerThumbSeekBar.f140079q;
            zVar.f140310f = (width2 - i17) - iA;
            z zVar2 = recyclerThumbSeekBar.f140077o;
            zVar2.f140309e = i17;
            recyclerThumbSeekBar.f140076n.setAdapter(zVar2);
            recyclerThumbSeekBar.f140077o.getItemCount();
            g gVar = recyclerThumbSeekBar.f140074i;
            if (gVar != null) {
                gVar.a(false);
            }
        } catch (Exception e16) {
            m2.n("RecyclerThumbSeekBar", e16, "RecyclerThumbSeekBar notifySuccess error : %s", e16.getMessage());
            g gVar2 = recyclerThumbSeekBar.f140074i;
            if (gVar2 != null) {
                gVar2.a(true);
            }
        }
    }
}
