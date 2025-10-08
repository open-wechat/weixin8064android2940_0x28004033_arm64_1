package jc4;

import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorVideoCompositionPluginLayout f279224d;

    public s(EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout) {
        this.f279224d = editorVideoCompositionPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = EditorVideoCompositionPluginLayout.Q;
        EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout = this.f279224d;
        fn0.b captureInfo = editorVideoCompositionPluginLayout.getCaptureInfo();
        w6.h(captureInfo != null ? captureInfo.f231928f : null);
        fn0.b captureInfo2 = editorVideoCompositionPluginLayout.getCaptureInfo();
        w6.h(captureInfo2 != null ? captureInfo2.f231923a : null);
    }
}
