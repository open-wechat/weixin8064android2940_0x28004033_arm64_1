package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout;

/* loaded from: classes13.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditPhotoPluginLayout f373196d;

    public v(EditPhotoPluginLayout editPhotoPluginLayout) {
        this.f373196d = editPhotoPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditPhotoPluginLayout editPhotoPluginLayout = this.f373196d;
        editPhotoPluginLayout.getEditCropPhotoPlugin().onClick(editPhotoPluginLayout);
    }
}
