package com.tencent.mm.plugin.mmsight.segment;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBar f140287d;

    public u(RecyclerThumbSeekBar recyclerThumbSeekBar) {
        this.f140287d = recyclerThumbSeekBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f140287d.f140074i;
        if (gVar != null) {
            gVar.a(true);
        }
    }
}
