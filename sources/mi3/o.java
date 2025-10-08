package mi3;

import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBar;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class o implements com.tencent.mm.plugin.mmsight.segment.g {

    /* renamed from: a */
    public final /* synthetic */ EditVideoSeekBarView f305553a;

    public o(EditVideoSeekBarView editVideoSeekBarView) {
        this.f305553a = editVideoSeekBarView;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.g
    public final void a(boolean z16) {
        if (z16) {
            m2.e("MicroMsg.VideoSeekBarEditorView", "Not Supported init SegmentSeekBar failed.", null);
            return;
        }
        EditVideoSeekBarView editVideoSeekBarView = this.f305553a;
        RecyclerThumbSeekBar recyclerThumbSeekBar = editVideoSeekBarView.getRecyclerThumbSeekBar();
        recyclerThumbSeekBar.getViewTreeObserver().addOnPreDrawListener(new n(recyclerThumbSeekBar, editVideoSeekBarView));
    }
}
