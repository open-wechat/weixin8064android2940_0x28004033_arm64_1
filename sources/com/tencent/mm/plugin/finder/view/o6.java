package com.tencent.mm.plugin.finder.view;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o6 implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124721d;

    public o6(FinderCommentFooter finderCommentFooter) {
        this.f124721d = finderCommentFooter;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i16, KeyEvent keyEvent) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$9", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (i16 == 67 && keyEvent.getAction() == 0) {
            FinderCommentFooter finderCommentFooter = this.f124721d;
            int selectionEnd = finderCommentFooter.getEditText().getSelectionEnd();
            Editable text = finderCommentFooter.getEditText().getText();
            int i17 = selectionEnd - 1;
            if (i17 < 0) {
                i17 = 0;
            }
            if (kotlin.jvm.internal.o.b(String.valueOf(text != null ? text.subSequence(i17, selectionEnd) : null), "\u2005")) {
                CharSequence charSequenceSubSequence = text.subSequence(0, selectionEnd);
                int length = charSequenceSubSequence.length() - 1;
                while (true) {
                    if (-1 >= length) {
                        break;
                    }
                    int size = a20.f118939a.d().size();
                    int i18 = 0;
                    while (true) {
                        if (i18 >= size) {
                            z16 = false;
                            break;
                        }
                        if (charSequenceSubSequence.charAt(length) == ((String) a20.f118939a.d().get(i18)).charAt(0) && charSequenceSubSequence.charAt(length) != '@') {
                            z16 = true;
                            break;
                        }
                        i18++;
                    }
                    if (z16) {
                        break;
                    }
                    if (charSequenceSubSequence.charAt(length) == '@') {
                        i17 = length;
                        break;
                    }
                    length--;
                }
                if (i17 != -1) {
                    finderCommentFooter.getEditText().setText(finderCommentFooter.getEditText().getText().replace(i17, selectionEnd, ""));
                    finderCommentFooter.getEditText().setSelection(i17);
                }
                ie0.a.i(true, this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$9", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return true;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$9", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
