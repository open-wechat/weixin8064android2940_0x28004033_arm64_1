package com.tencent.mm.plugin.mmsight.segment;

/* loaded from: classes13.dex */
public final class k0 implements k1 {

    /* renamed from: a */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140247a;

    public k0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140247a = recyclerThumbSeekBarExtend;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void a(boolean z16) {
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140247a;
        h hVar = recyclerThumbSeekBarExtend.f140090i;
        if (hVar != null && recyclerThumbSeekBarExtend.f140091m != null) {
            kotlin.jvm.internal.o.d(hVar);
            hVar.e(z16, recyclerThumbSeekBarExtend.c(), recyclerThumbSeekBarExtend.b());
        }
        if (z16) {
            f0 f0Var = recyclerThumbSeekBarExtend.f140091m;
            kotlin.jvm.internal.o.d(f0Var);
            FinderSliderSeekBar finderSliderSeekBar = recyclerThumbSeekBarExtend.f140095q;
            if (finderSliderSeekBar != null) {
                f0Var.v(true, finderSliderSeekBar.getLeftSliderBound());
                return;
            } else {
                kotlin.jvm.internal.o.o("innerSeekBar");
                throw null;
            }
        }
        f0 f0Var2 = recyclerThumbSeekBarExtend.f140091m;
        kotlin.jvm.internal.o.d(f0Var2);
        FinderSliderSeekBar finderSliderSeekBar2 = recyclerThumbSeekBarExtend.f140095q;
        if (finderSliderSeekBar2 == null) {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
        int width = finderSliderSeekBar2.getWidth();
        FinderSliderSeekBar finderSliderSeekBar3 = recyclerThumbSeekBarExtend.f140095q;
        if (finderSliderSeekBar3 != null) {
            f0Var2.v(false, width - finderSliderSeekBar3.getRightSliderBound());
        } else {
            kotlin.jvm.internal.o.o("innerSeekBar");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void b(boolean z16) {
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140247a;
        h hVar = recyclerThumbSeekBarExtend.f140090i;
        if (hVar == null || recyclerThumbSeekBarExtend.f140091m == null) {
            return;
        }
        kotlin.jvm.internal.o.d(hVar);
        hVar.k(z16, recyclerThumbSeekBarExtend.c(), recyclerThumbSeekBarExtend.b());
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void c(boolean z16) {
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140247a;
        h hVar = recyclerThumbSeekBarExtend.f140090i;
        if (hVar == null || recyclerThumbSeekBarExtend.f140091m == null) {
            return;
        }
        kotlin.jvm.internal.o.d(hVar);
        hVar.n(z16, recyclerThumbSeekBarExtend.c(), recyclerThumbSeekBarExtend.b());
    }
}
