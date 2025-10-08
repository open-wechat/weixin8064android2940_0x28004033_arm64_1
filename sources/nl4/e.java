package nl4;

import android.app.Activity;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import java.util.Objects;

/* loaded from: classes6.dex */
public class e extends wh1.a {
    public e(NoteEditorUI noteEditorUI) {
        super(noteEditorUI);
    }

    @Override // wh1.t, wh1.w
    public Activity getActivity() {
        Activity activity = super.getActivity();
        Objects.requireNonNull(activity);
        return activity;
    }

    @Override // wh1.t, wh1.w
    public boolean p() {
        return true;
    }

    @Override // wh1.t, wh1.w
    public void q(boolean z16) {
        Activity activity = getActivity();
        if (activity instanceof NoteEditorUI) {
            ((NoteEditorUI) activity).a7(1);
            super.q(z16);
        }
    }

    @Override // wh1.t, wh1.w
    public boolean t() {
        return super.t();
    }
}
