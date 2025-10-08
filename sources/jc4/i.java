package jc4;

import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;

/* loaded from: classes4.dex */
public final /* synthetic */ class i extends kotlin.jvm.internal.m implements di5.a {
    public i(Object obj) {
        super(0, obj, EditorVideoCompositionPluginLayout.class, "isCaptureScene", "isCaptureScene()Z", 0);
    }

    @Override // di5.a
    public Object invoke() {
        EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout = (EditorVideoCompositionPluginLayout) this.receiver;
        int i16 = EditorVideoCompositionPluginLayout.Q;
        return Boolean.valueOf(editorVideoCompositionPluginLayout.D());
    }
}
