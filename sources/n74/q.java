package n74;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309315d;

    public q(TingCommentFooter tingCommentFooter) {
        this.f309315d = tingCommentFooter;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i16, KeyEvent keyEvent) {
        CharSequence charSequenceSubSequence;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$onFinishInflate$6", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        int i17 = 0;
        if (i16 == 67 && keyEvent.getAction() == 0) {
            TingCommentFooter tingCommentFooter = this.f309315d;
            int selectionEnd = tingCommentFooter.getEditText().getSelectionEnd();
            Editable text = tingCommentFooter.getEditText().getText();
            if (text != null) {
                int i18 = selectionEnd - 1;
                if (i18 < 0) {
                    i18 = 0;
                }
                charSequenceSubSequence = text.subSequence(i18, selectionEnd);
            } else {
                charSequenceSubSequence = null;
            }
            if (kotlin.jvm.internal.o.b(String.valueOf(charSequenceSubSequence), "\u2005")) {
                CharSequence charSequenceSubSequence2 = text.subSequence(0, selectionEnd);
                int length = charSequenceSubSequence2.length() - 1;
                while (true) {
                    if (-1 >= length) {
                        break;
                    }
                    if (charSequenceSubSequence2.charAt(length) == '@') {
                        i17 = length;
                        break;
                    }
                    length--;
                }
                tingCommentFooter.getEditText().setText(tingCommentFooter.getEditText().getText().replace(i17, selectionEnd, ""));
                tingCommentFooter.getEditText().setSelection(i17);
                ie0.a.i(true, this, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$onFinishInflate$6", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return true;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$onFinishInflate$6", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
