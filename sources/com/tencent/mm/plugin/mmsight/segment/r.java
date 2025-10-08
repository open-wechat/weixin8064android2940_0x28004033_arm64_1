package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f140280d;

    public r(s sVar) {
        this.f140280d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        s sVar = this.f140280d;
        try {
            RecyclerThumbSeekBar recyclerThumbSeekBar = sVar.f140282d;
            RecyclerThumbSeekBar recyclerThumbSeekBar2 = sVar.f140282d;
            j jVarA = recyclerThumbSeekBar.f140081s.a();
            recyclerThumbSeekBar2.f140071f = jVarA.getDurationMs();
            recyclerThumbSeekBar2.f140081s.c(jVarA);
            z16 = true;
        } catch (Exception e16) {
            m2.n("RecyclerThumbSeekBar", e16, "Try to init fetcher error : %s", e16.getMessage());
            z16 = false;
        }
        if (!z16) {
            RecyclerThumbSeekBar recyclerThumbSeekBar3 = sVar.f140282d;
            int i16 = RecyclerThumbSeekBar.f140068w;
            recyclerThumbSeekBar3.getClass();
            x3.h(new u(recyclerThumbSeekBar3));
            return;
        }
        RecyclerThumbSeekBar recyclerThumbSeekBar4 = sVar.f140282d;
        int i17 = recyclerThumbSeekBar4.f140071f;
        if (i17 >= 10000) {
            recyclerThumbSeekBar4.f140070e = (recyclerThumbSeekBar4.f140080r.f66757h * 1000) / 10;
        } else {
            if (i17 <= 0) {
                m2.e("RecyclerThumbSeekBar", "RecyclerThumbSeekBar duration invalid %d", Integer.valueOf(i17));
                RecyclerThumbSeekBar recyclerThumbSeekBar5 = sVar.f140282d;
                recyclerThumbSeekBar5.getClass();
                x3.h(new u(recyclerThumbSeekBar5));
                return;
            }
            recyclerThumbSeekBar4.f140070e = i17 / 10;
        }
        int i18 = recyclerThumbSeekBar4.f140070e;
        recyclerThumbSeekBar4.getClass();
        x3.h(new t(recyclerThumbSeekBar4));
    }
}
