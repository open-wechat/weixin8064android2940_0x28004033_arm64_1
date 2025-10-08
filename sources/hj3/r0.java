package hj3;

import android.graphics.Typeface;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.recordvideo.ui.editor.PhotoEditText;
import com.tencent.mm.vfs.w6;

/* loaded from: classes11.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(EditorInputView editorInputView) {
        super(1);
        this.f262233d = editorInputView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        EditorInputView editorInputView = this.f262233d;
        editorInputView.C = it;
        boolean z16 = it.length() > 0;
        PhotoEditText photoEditText = editorInputView.f146755o;
        if (!z16) {
            photoEditText.setTypeface(Typeface.DEFAULT_BOLD);
        } else if (w6.k(it)) {
            photoEditText.setTypeface(Typeface.createFromFile(it));
        } else {
            photoEditText.setTypeface(Typeface.DEFAULT);
        }
        return oh5.f0.f319900a;
    }
}
