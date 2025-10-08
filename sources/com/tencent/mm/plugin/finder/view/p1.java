package com.tencent.mm.plugin.finder.view;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.widget.TextView;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class p1 extends BaseInputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final o1 f124779a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(o1 o1Var, View targetView, boolean z16) {
        super(targetView, z16);
        kotlin.jvm.internal.o.g(targetView, "targetView");
        this.f124779a = o1Var;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i16) {
        LinkedList linkedList;
        TextView textView;
        o1 o1Var = this.f124779a;
        if (o1Var != null) {
            y62.fi fiVar = (y62.fi) o1Var;
            if (!(charSequence == null || charSequence.length() == 0)) {
                y62.ti tiVar = fiVar.f430643a;
                int iQ3 = tiVar.Q3();
                StringBuilder sb6 = new StringBuilder();
                int i17 = 0;
                while (true) {
                    int length = charSequence.length();
                    linkedList = tiVar.A;
                    if (i17 >= length) {
                        break;
                    }
                    int iCharCount = Character.charCount(charSequence.toString().codePointAt(i17)) + i17;
                    CharSequence charSequenceSubSequence = charSequence.subSequence(i17, iCharCount);
                    TextView textView2 = (TextView) ph5.n0.Y(linkedList, i17 + iQ3);
                    if (textView2 != null) {
                        textView2.setText(charSequenceSubSequence.toString());
                        sb6.append(charSequenceSubSequence);
                    }
                    i17 = iCharCount;
                }
                tiVar.U3();
                if (y62.ti.O3(tiVar)) {
                    int iQ32 = tiVar.Q3();
                    int size = linkedList.size();
                    int i18 = iQ32;
                    while (true) {
                        if (i18 >= size) {
                            textView = null;
                            break;
                        }
                        textView = (TextView) ph5.n0.Y(linkedList, i18);
                        if (textView != null && !tiVar.R3(textView)) {
                            if (textView.getText().toString().length() == 0) {
                                break;
                            }
                        }
                        i18++;
                    }
                    if (textView == null) {
                        int i19 = 0;
                        while (true) {
                            if (i19 >= iQ32) {
                                break;
                            }
                            TextView textView3 = (TextView) ph5.n0.Y(linkedList, i19);
                            if (textView3 != null && !tiVar.R3(textView3)) {
                                if (textView3.getText().toString().length() == 0) {
                                    textView = textView3;
                                    break;
                                }
                            }
                            i19++;
                        }
                    }
                    if (textView != null) {
                        tiVar.S3(textView);
                    }
                }
                y62.ti.N3(tiVar);
            }
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i16, int i17) {
        o1 o1Var = this.f124779a;
        if (o1Var == null) {
            return true;
        }
        ((y62.fi) o1Var).a();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        o1 o1Var;
        boolean z16 = false;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            if (keyEvent != null && keyEvent.getKeyCode() == 67) {
                z16 = true;
            }
            if (z16 && (o1Var = this.f124779a) != null) {
                ((y62.fi) o1Var).a();
            }
        }
        return true;
    }
}
