package com.tencent.mm.plugin.mmsight.segment;

/* loaded from: classes13.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140249d;

    public l0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140249d = recyclerThumbSeekBarExtend;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f140249d.f140089h;
        if (gVar != null) {
            gVar.a(true);
        }
    }
}
