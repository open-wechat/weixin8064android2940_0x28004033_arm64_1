package com.tencent.mm.plugin.mmsight.segment;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140255d;

    public m0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140255d = recyclerThumbSeekBarExtend;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iA;
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140255d;
        try {
            FinderSliderSeekBar finderSliderSeekBar = recyclerThumbSeekBarExtend.f140095q;
            if (finderSliderSeekBar == null) {
                kotlin.jvm.internal.o.o("innerSeekBar");
                throw null;
            }
            finderSliderSeekBar.setCursorPos(-1.0f);
            ArrayList arrayListA = RecyclerThumbSeekBarExtend.a(recyclerThumbSeekBarExtend, recyclerThumbSeekBarExtend.f140086e, recyclerThumbSeekBarExtend.f140098t);
            recyclerThumbSeekBarExtend.f140093o = arrayListA;
            recyclerThumbSeekBarExtend.f140091m = new f0(recyclerThumbSeekBarExtend, arrayListA);
            if (recyclerThumbSeekBarExtend.f140086e >= recyclerThumbSeekBarExtend.f140096r) {
                iA = recyclerThumbSeekBarExtend.getWidth() - (recyclerThumbSeekBarExtend.f140092n * 2);
            } else {
                double d16 = 0.0d;
                while (recyclerThumbSeekBarExtend.f140093o.iterator().hasNext()) {
                    d16 += ((e0) r3.next()).f140206b / recyclerThumbSeekBarExtend.f140098t;
                }
                iA = fi5.d.a(d16 * recyclerThumbSeekBarExtend.f140088g);
            }
            float width = ((recyclerThumbSeekBarExtend.f140097s * 1.0f) / recyclerThumbSeekBarExtend.f140096r) * (recyclerThumbSeekBarExtend.getWidth() - (recyclerThumbSeekBarExtend.f140092n * 2));
            FinderSliderSeekBar finderSliderSeekBar2 = recyclerThumbSeekBarExtend.f140095q;
            if (finderSliderSeekBar2 == null) {
                kotlin.jvm.internal.o.o("innerSeekBar");
                throw null;
            }
            int iB = fi5.d.b(width);
            int i16 = recyclerThumbSeekBarExtend.f140092n;
            FinderSliderSeekBar finderSliderSeekBar3 = recyclerThumbSeekBarExtend.f140095q;
            if (finderSliderSeekBar3 == null) {
                kotlin.jvm.internal.o.o("innerSeekBar");
                throw null;
            }
            finderSliderSeekBar2.post(new i1(finderSliderSeekBar2, iA, i16 - finderSliderSeekBar3.f140145p, iB));
            f0 f0Var = recyclerThumbSeekBarExtend.f140091m;
            kotlin.jvm.internal.o.d(f0Var);
            f0Var.f140212g = (recyclerThumbSeekBarExtend.getWidth() - recyclerThumbSeekBarExtend.f140092n) - iA;
            f0 f0Var2 = recyclerThumbSeekBarExtend.f140091m;
            kotlin.jvm.internal.o.d(f0Var2);
            f0Var2.f140211f = recyclerThumbSeekBarExtend.f140092n;
            RecyclerView recyclerView = recyclerThumbSeekBarExtend.f140094p;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            recyclerView.setAdapter(recyclerThumbSeekBarExtend.f140091m);
            m2.j("RecyclerThumbSeekBar", "notifySuccess durationMs:" + recyclerThumbSeekBarExtend.f140086e + ", intervalMs:" + recyclerThumbSeekBarExtend.f140098t + " itemCount:" + recyclerThumbSeekBarExtend.f140093o.size() + " horizontalPadding:" + recyclerThumbSeekBarExtend.f140092n + " seekBarDurationMs:[" + recyclerThumbSeekBarExtend.f140097s + ", " + recyclerThumbSeekBarExtend.f140096r + "] seekBarDurationPx:[" + width + ", " + iA + "] thumbView:[" + recyclerThumbSeekBarExtend.f140088g + ", " + recyclerThumbSeekBarExtend.f140087f + "] logicMax:" + (recyclerThumbSeekBarExtend.getWidth() - (recyclerThumbSeekBarExtend.f140092n * 2)) + " view:[" + recyclerThumbSeekBarExtend.getWidth() + ", " + recyclerThumbSeekBarExtend.getHeight() + ']', null);
            g gVar = recyclerThumbSeekBarExtend.f140089h;
            if (gVar != null) {
                gVar.a(false);
            }
        } catch (Exception e16) {
            m2.e("RecyclerThumbSeekBar", "RecyclerThumbSeekBar notifySuccess error : %s", e16.getMessage());
            g gVar2 = recyclerThumbSeekBarExtend.f140089h;
            if (gVar2 != null) {
                gVar2.a(true);
            }
        }
    }
}
