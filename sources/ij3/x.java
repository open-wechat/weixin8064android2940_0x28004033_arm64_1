package ij3;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;

/* loaded from: classes12.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSelectFinderVideoView f270525d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView) {
        super(0);
        this.f270525d = editorAudioSelectFinderVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f270525d.findViewById(R.id.g6c);
    }
}
