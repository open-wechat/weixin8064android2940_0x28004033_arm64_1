package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class i6 implements DialogInterface.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175073d;

    public i6(y0 y0Var) {
        this.f175073d = y0Var;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        y0 y0Var = this.f175073d;
        Context context = y0Var.f175432d;
        tw4.e1.J(context, true, js4.m.a(context).getString(R.string.l6l), "", js4.m.a(y0Var.f175432d).getString(R.string.l6i), js4.m.a(y0Var.f175432d).getString(R.string.l6j), new g6(this), new h6(this));
        return true;
    }
}
