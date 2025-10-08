package mi3;

import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;

/* loaded from: classes13.dex */
public final class q implements com.tencent.mm.plugin.mmsight.segment.h {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.mmsight.segment.h f305555d;

    /* renamed from: e */
    public final /* synthetic */ EditVideoSeekBarView f305556e;

    public q(com.tencent.mm.plugin.mmsight.segment.h hVar, EditVideoSeekBarView editVideoSeekBarView) {
        this.f305555d = hVar;
        this.f305556e = editVideoSeekBarView;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void e(boolean z16, float f16, float f17) {
        this.f305555d.e(z16, f16, f17);
        int i16 = EditVideoSeekBarView.f146516m;
        this.f305556e.c(f16, f17);
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void k(boolean z16, float f16, float f17) {
        this.f305555d.k(z16, f16, f17);
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void n(boolean z16, float f16, float f17) {
        this.f305555d.n(z16, f16, f17);
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void t(float f16, float f17) {
        this.f305555d.t(f16, f17);
    }
}
