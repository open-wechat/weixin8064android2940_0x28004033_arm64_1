package mi3;

import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;

/* loaded from: classes13.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditVideoSeekBarView f305550d;

    public m(EditVideoSeekBarView editVideoSeekBarView) {
        this.f305550d = editVideoSeekBarView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditVideoSeekBarView editVideoSeekBarView = this.f305550d;
        editVideoSeekBarView.c(editVideoSeekBarView.recyclerThumbSeekBar.c(), editVideoSeekBarView.recyclerThumbSeekBar.b());
    }
}
