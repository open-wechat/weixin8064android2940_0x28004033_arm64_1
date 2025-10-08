package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import oh5.n;

/* loaded from: classes12.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f146877d;

    public c(EditorAudioView editorAudioView) {
        this.f146877d = editorAudioView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorAudioView editorAudioView = this.f146877d;
        editorAudioView.f146742y0 = editorAudioView.isShowFinderRedDot();
        kk3.e eVar = editorAudioView.G;
        if (eVar.f290923b) {
            ((r4) ((n) eVar.f290922a).getValue()).C("enter_select_finder_video_panel", true);
        }
        editorAudioView.getFavFinderVideoRedDot().setVisibility(8);
        editorAudioView.I.x(null);
        EditorAudioView.f(editorAudioView, true);
        editorAudioView.setShowAudioPanel(false);
        EditorAudioView.a callback = editorAudioView.getCallback();
        if (callback != null) {
            AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146503o = 2;
            callback.j(audioCacheInfo);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
