package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140232d;

    public i0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140232d = recyclerThumbSeekBarExtend;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140232d;
        try {
            j jVarA = recyclerThumbSeekBarExtend.f140099u.a();
            recyclerThumbSeekBarExtend.f140086e = jVarA.getDurationMs();
            recyclerThumbSeekBarExtend.f140099u.c(jVarA);
            z16 = true;
        } catch (Exception e16) {
            m2.n("RecyclerThumbSeekBar", e16, "Try to init fetcher error : %s", e16.getMessage());
            z16 = false;
        }
        if (!z16) {
            int i16 = RecyclerThumbSeekBarExtend.B;
            recyclerThumbSeekBarExtend.getClass();
            x3.h(new l0(recyclerThumbSeekBarExtend));
        } else {
            int i17 = recyclerThumbSeekBarExtend.f140086e;
            if (i17 > 0) {
                x3.h(new m0(recyclerThumbSeekBarExtend));
            } else {
                m2.e("RecyclerThumbSeekBar", "RecyclerThumbSeekBar duration invalid %d", Integer.valueOf(i17));
                x3.h(new l0(recyclerThumbSeekBarExtend));
            }
        }
    }
}
