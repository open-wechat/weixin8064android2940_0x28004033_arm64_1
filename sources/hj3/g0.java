package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class g0 implements hq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262177a;

    public g0(EditorAudioView editorAudioView) {
        this.f262177a = editorAudioView;
    }

    @Override // hq.a
    public void onPageSelected(int i16) {
        int i17 = EditorAudioView.f146725l1;
        m2.j("MicroMsg.EditorAudioView", "onPageSelected >> " + i16, null);
        EditorAudioView.i(this.f262177a, i16, false, 2, null);
    }
}
