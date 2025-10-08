package com.tencent.mm.plugin.mmsight.segment;

/* loaded from: classes13.dex */
public class w implements k1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBar f140292a;

    public w(RecyclerThumbSeekBar recyclerThumbSeekBar) {
        this.f140292a = recyclerThumbSeekBar;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void a(boolean z16) {
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140292a;
        h hVar = recyclerThumbSeekBar.f140075m;
        if (hVar != null && recyclerThumbSeekBar.f140077o != null) {
            hVar.e(z16, recyclerThumbSeekBar.c(), recyclerThumbSeekBar.b());
        }
        if (z16) {
            recyclerThumbSeekBar.f140077o.v(true, recyclerThumbSeekBar.f140078p.getLeftSliderBound());
        } else {
            recyclerThumbSeekBar.f140077o.v(false, recyclerThumbSeekBar.f140078p.getWidth() - recyclerThumbSeekBar.f140078p.getRightSliderBound());
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void b(boolean z16) {
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140292a;
        h hVar = recyclerThumbSeekBar.f140075m;
        if (hVar == null || recyclerThumbSeekBar.f140077o == null) {
            return;
        }
        hVar.k(z16, recyclerThumbSeekBar.c(), recyclerThumbSeekBar.b());
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.k1
    public void c(boolean z16) {
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140292a;
        h hVar = recyclerThumbSeekBar.f140075m;
        if (hVar == null || recyclerThumbSeekBar.f140077o == null) {
            return;
        }
        hVar.n(z16, recyclerThumbSeekBar.c(), recyclerThumbSeekBar.b());
    }
}
