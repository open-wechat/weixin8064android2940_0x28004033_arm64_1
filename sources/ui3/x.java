package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorVideoPluginLayoutNew f373203d;

    public x(EditorVideoPluginLayoutNew editorVideoPluginLayoutNew) {
        this.f373203d = editorVideoPluginLayoutNew;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorVideoPluginLayoutNew editorVideoPluginLayoutNew = this.f373203d;
        fn0.b captureInfo = editorVideoPluginLayoutNew.getCaptureInfo();
        w6.h(captureInfo != null ? captureInfo.f231928f : null);
        fn0.b captureInfo2 = editorVideoPluginLayoutNew.getCaptureInfo();
        w6.h(captureInfo2 != null ? captureInfo2.f231923a : null);
    }
}
