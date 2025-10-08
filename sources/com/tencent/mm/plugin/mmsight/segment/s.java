package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerThumbSeekBar f140282d;

    public s(RecyclerThumbSeekBar recyclerThumbSeekBar) {
        this.f140282d = recyclerThumbSeekBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("RecyclerThumbSeekBar", "exec initAsyncTask", null);
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140282d;
        if (recyclerThumbSeekBar.getHeight() == 0 || recyclerThumbSeekBar.getWidth() == 0) {
            recyclerThumbSeekBar.post(recyclerThumbSeekBar.f140082t);
            return;
        }
        recyclerThumbSeekBar.f140072g = recyclerThumbSeekBar.getHeight();
        recyclerThumbSeekBar.f140073h = (recyclerThumbSeekBar.getWidth() - (recyclerThumbSeekBar.f140079q * 2)) / 12;
        ot4.d.b(new r(this), "check duration of ");
    }
}
