package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class t00 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x00 f108335d;

    /* renamed from: e */
    public final /* synthetic */ String f108336e;

    /* renamed from: f */
    public final /* synthetic */ View f108337f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f108338g;

    public t00(x00 x00Var, String str, View view, di5.a aVar) {
        this.f108335d = x00Var;
        this.f108336e = str;
        this.f108337f = view;
        this.f108338g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x00 x00Var = this.f108335d;
        x00Var.u1();
        ((TextView) ((oh5.n) x00Var.f108935r).getValue()).setText(this.f108336e);
        x00.s1(x00Var, this.f108337f);
        x00Var.K0(0);
        this.f108338g.invoke();
    }
}
