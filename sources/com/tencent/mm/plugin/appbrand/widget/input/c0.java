package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class c0 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f86113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f86114e;

    public c0(p0 p0Var, int i16) {
        this.f86114e = p0Var;
        this.f86113d = i16;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != this.f86113d) {
            return false;
        }
        o0 o0Var = o0.CONFIRM_KEYBOARD_CLICKED;
        p0 p0Var = this.f86114e;
        p0Var.f86337m = o0Var;
        p0.j(p0Var);
        p0Var.f86337m = null;
        return true;
    }
}
