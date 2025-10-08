package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class lo implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f98287d;

    /* renamed from: e */
    public final /* synthetic */ View f98288e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f98289f;

    /* renamed from: g */
    public final /* synthetic */ TextView f98290g;

    /* renamed from: h */
    public final /* synthetic */ TextView f98291h;

    /* renamed from: i */
    public final /* synthetic */ mo f98292i;

    public lo(View view, View view2, c75.s0 s0Var, TextView textView, TextView textView2, mo moVar) {
        this.f98287d = view;
        this.f98288e = view2;
        this.f98289f = s0Var;
        this.f98290g = textView;
        this.f98291h = textView2;
        this.f98292i = moVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = this.f98287d.getWidth();
        if (this.f98288e.getVisibility() == 0) {
            width -= is4.a.p(this.f98289f.f20431e, R.dimen.cn);
        }
        TextView textView = this.f98290g;
        if (textView.getVisibility() == 0) {
            width -= (int) textView.getPaint().measureText(textView.getText().toString());
        }
        this.f98291h.setMaxWidth(width);
        com.tencent.mm.sdk.platformtools.m2.j(this.f98292i.f98348h, "maxWidth: " + width, null);
    }
}
