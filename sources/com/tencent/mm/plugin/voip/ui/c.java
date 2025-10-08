package com.tencent.mm.plugin.voip.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class c implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ d f166898d;

    /* renamed from: e */
    public final /* synthetic */ int f166899e;

    public c(d dVar, int i16) {
        this.f166898d = dVar;
        this.f166899e = i16;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 5 && i16 != 6) {
            return false;
        }
        this.f166898d.f166903e.invoke(Integer.valueOf(this.f166899e), Integer.valueOf(yj.n.a(textView.getText().toString(), 0)));
        return true;
    }
}
