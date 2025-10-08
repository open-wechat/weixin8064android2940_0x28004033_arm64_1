package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public final class dh extends com.tencent.mm.ui.widget.dialog.d2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hh f111573e;

    public dh(hh hhVar) {
        this.f111573e = hhVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f111573e;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void c() {
        hh hhVar = this.f111573e;
        hhVar.postDelayed(new ch(this, hhVar), 500L);
    }
}
