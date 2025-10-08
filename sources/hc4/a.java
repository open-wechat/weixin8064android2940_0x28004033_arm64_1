package hc4;

import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorBaseVideoPluginLayout f260522d;

    public a(TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout) {
        this.f260522d = timelineEditorBaseVideoPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f260522d.getPluginLayout().setVisibility(4);
    }
}
