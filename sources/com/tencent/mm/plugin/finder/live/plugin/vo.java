package com.tencent.mm.plugin.finder.live.plugin;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class vo implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f108763d;

    public vo(nr nrVar) {
        this.f108763d = nrVar;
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$2", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        int i17 = 0;
        if (i16 == 67 && keyEvent.getAction() == 0) {
            nr nrVar = this.f108763d;
            int selectionEnd = nrVar.f107632y.getSelectionEnd();
            Editable text = nrVar.f107632y.getText();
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
                MMEditText mMEditText = nrVar.f107632y;
                mMEditText.setText(mMEditText.getText().replace(i17, selectionEnd, ""));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "[inputEt.setOnKeyListener] text = " + ((Object) nrVar.f107632y.getText()), null);
                nrVar.f107632y.setSelection(i17);
                nrVar.f107632y.setCursorVisible(true);
                ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$2", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return true;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$2", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
