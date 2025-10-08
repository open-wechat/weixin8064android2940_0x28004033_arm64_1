package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140237d;

    public j0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140237d = recyclerThumbSeekBarExtend;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("RecyclerThumbSeekBar", "exec initAsyncTask", null);
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140237d;
        if (recyclerThumbSeekBarExtend.getHeight() == 0 || recyclerThumbSeekBarExtend.getWidth() == 0) {
            recyclerThumbSeekBarExtend.post(this);
            return;
        }
        if (recyclerThumbSeekBarExtend.f140096r / recyclerThumbSeekBarExtend.f140098t > 0) {
            recyclerThumbSeekBarExtend.f140087f = recyclerThumbSeekBarExtend.getHeight();
            recyclerThumbSeekBarExtend.f140088g = (int) ((recyclerThumbSeekBarExtend.getWidth() - (recyclerThumbSeekBarExtend.f140092n * 2)) / (recyclerThumbSeekBarExtend.f140096r / recyclerThumbSeekBarExtend.f140098t));
            ot4.d.b(new i0(recyclerThumbSeekBarExtend), "check duration of ");
        } else {
            m2.e("RecyclerThumbSeekBar", "initAsyncTask return " + recyclerThumbSeekBarExtend.f140096r + " / " + recyclerThumbSeekBarExtend.f140098t, null);
        }
    }
}
