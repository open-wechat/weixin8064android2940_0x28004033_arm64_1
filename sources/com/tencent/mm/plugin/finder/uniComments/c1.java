package com.tencent.mm.plugin.finder.uniComments;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c1 implements View.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122435d;

    public c1(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122435d = textStatusCommentFooter;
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
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$onFinishInflate$5", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        int i17 = 0;
        if (i16 == 67 && keyEvent.getAction() == 0) {
            TextStatusCommentFooter textStatusCommentFooter = this.f122435d;
            int selectionEnd = textStatusCommentFooter.getEditText().getSelectionEnd();
            Editable text = textStatusCommentFooter.getEditText().getText();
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
                textStatusCommentFooter.getEditText().setText(textStatusCommentFooter.getEditText().getText().replace(i17, selectionEnd, ""));
                textStatusCommentFooter.getEditText().setSelection(i17);
                ie0.a.i(true, this, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$onFinishInflate$5", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return true;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/uniComments/TextStatusCommentFooter$onFinishInflate$5", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
