package pj3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public interface a extends EditorAudioView.a {
    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    default void a() {
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    default void c(AudioCacheInfo info) {
        o.g(info, "info");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    default void d(boolean z16, List lyricsInfos) {
        o.g(lyricsInfos, "lyricsInfos");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    default void e() {
    }
}
