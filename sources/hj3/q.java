package hj3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSearchView f262228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(EditorAudioSearchView editorAudioSearchView) {
        super(2);
        this.f262228d = editorAudioSearchView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        AudioCacheInfo info = (AudioCacheInfo) obj2;
        kotlin.jvm.internal.o.g(info, "info");
        EditorAudioSearchView editorAudioSearchView = this.f262228d;
        dj3.m mVar = editorAudioSearchView.f146719u;
        if (!(mVar != null && iIntValue == mVar.getItemCount())) {
            editorAudioSearchView.h(iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
