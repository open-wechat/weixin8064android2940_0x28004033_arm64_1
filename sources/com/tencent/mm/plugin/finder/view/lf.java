package com.tencent.mm.plugin.finder.view;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes2.dex */
public final class lf implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ FinderPostFooter f124575a;

    public lf(FinderPostFooter finderPostFooter) {
        this.f124575a = finderPostFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        FinderPostFooter finderPostFooter = this.f124575a;
        MMEditText shortTitleEt = finderPostFooter.getShortTitleEt();
        boolean z16 = false;
        if (shortTitleEt != null && shortTitleEt.hasFocus()) {
            z16 = true;
        }
        if (z16) {
            MMEditText shortTitleEt2 = finderPostFooter.getShortTitleEt();
            if (shortTitleEt2 != null) {
                shortTitleEt2.m(str);
                return;
            }
            return;
        }
        MMEditText editText = finderPostFooter.getEditText();
        if (editText != null) {
            editText.m(str);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        InputConnection inputConnection;
        InputConnection inputConnection2;
        InputConnection inputConnection3;
        InputConnection inputConnection4;
        FinderPostFooter finderPostFooter = this.f124575a;
        MMEditText shortTitleEt = finderPostFooter.getShortTitleEt();
        if (shortTitleEt != null && shortTitleEt.hasFocus()) {
            MMEditText shortTitleEt2 = finderPostFooter.getShortTitleEt();
            if (shortTitleEt2 != null && (inputConnection4 = shortTitleEt2.getInputConnection()) != null) {
                inputConnection4.sendKeyEvent(new KeyEvent(0, 67));
            }
            MMEditText shortTitleEt3 = finderPostFooter.getShortTitleEt();
            if (shortTitleEt3 == null || (inputConnection3 = shortTitleEt3.getInputConnection()) == null) {
                return;
            }
            inputConnection3.sendKeyEvent(new KeyEvent(1, 67));
            return;
        }
        MMEditText editText = finderPostFooter.getEditText();
        if (editText != null && (inputConnection2 = editText.getInputConnection()) != null) {
            inputConnection2.sendKeyEvent(new KeyEvent(0, 67));
        }
        MMEditText editText2 = finderPostFooter.getEditText();
        if (editText2 == null || (inputConnection = editText2.getInputConnection()) == null) {
            return;
        }
        inputConnection.sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
