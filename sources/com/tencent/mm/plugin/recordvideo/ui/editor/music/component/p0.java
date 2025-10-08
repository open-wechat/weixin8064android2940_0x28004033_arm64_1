package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class p0 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f146970d;

    public p0(a1 a1Var) {
        this.f146970d = a1Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        a1 a1Var = this.f146970d;
        if (3 != i16) {
            boolean z16 = false;
            if (6 != i16) {
                return false;
            }
            if (a1Var.f146904p != null) {
                a1.d(a1Var, false);
                EditText editText = a1Var.f146904p;
                if (editText != null && true == editText.hasFocus()) {
                    z16 = true;
                }
                if (z16) {
                    editText.clearFocus();
                }
            }
            return true;
        }
        String str = a1Var.f146914z;
        if (str != null) {
            CharSequence text = textView.getText();
            if (!x8.D0(str, text != null ? text.toString() : null)) {
                ii3.u uVar = ii3.v.f270414h;
                ii3.v.f270416j.f58632e = 2L;
                uVar.a();
                ii3.v.f270416j.f58636i = 0L;
            }
        }
        CharSequence text2 = textView.getText();
        String string = text2 != null ? text2.toString() : null;
        a1Var.f146914z = string;
        if (!x8.K0(string)) {
            a1Var.q();
        }
        return true;
    }
}
