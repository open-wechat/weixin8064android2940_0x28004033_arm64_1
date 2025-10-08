package hj3;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class p implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSearchView f262221d;

    public p(EditorAudioSearchView editorAudioSearchView) {
        this.f262221d = editorAudioSearchView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (3 != i16) {
            return false;
        }
        EditorAudioSearchView editorAudioSearchView = this.f262221d;
        String str = editorAudioSearchView.f146723y;
        if (str != null) {
            CharSequence text = textView.getText();
            if (!x8.D0(str, text != null ? text.toString() : null)) {
                editorAudioSearchView.f();
                ii3.u uVar = ii3.v.f270414h;
                ii3.v.f270416j.f58632e = 2L;
                uVar.a();
                ii3.v.f270416j.f58636i = editorAudioSearchView.getMRelatedRecId();
            }
        }
        CharSequence text2 = textView.getText();
        editorAudioSearchView.f146723y = text2 != null ? text2.toString() : null;
        if (x8.K0(editorAudioSearchView.f146723y)) {
            return false;
        }
        editorAudioSearchView.e();
        return false;
    }
}
