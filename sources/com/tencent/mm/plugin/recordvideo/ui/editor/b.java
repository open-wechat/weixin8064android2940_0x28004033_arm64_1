package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ii3.u;
import ii3.v;
import ii3.w;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.u64;
import yi3.h;

/* loaded from: classes12.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f146876d;

    public b(EditorAudioView editorAudioView) {
        this.f146876d = editorAudioView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorAudioView editorAudioView = this.f146876d;
        editorAudioView.I.x(null);
        editorAudioView.k(true);
        editorAudioView.setShowAudioPanel(false);
        EditorAudioView.a callback = editorAudioView.getCallback();
        if (callback != null) {
            AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146503o = 2;
            callback.j(audioCacheInfo);
        }
        u uVar = v.f270414h;
        v vVar = v.f270415i;
        if (vVar != null) {
            u64 u64Var = new u64();
            u64Var.f411368e = 14;
            u64Var.f411370g = (int) x8.i1();
            vVar.f270423g.add(u64Var);
            m2.j("MicroMsg.AudioReporter", "record enter search " + w.a(u64Var), null);
        }
        h hVar = h.f437076a;
        h.f437079d.f57966v = 1L;
        h.f437082g.f58036q = 1L;
        hVar.d(17);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
