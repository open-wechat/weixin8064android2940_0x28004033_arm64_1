package com.tencent.mm.plugin.finder.ui;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public final class d9 implements s65.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f121382a;

    public d9(View.OnClickListener onClickListener) {
        this.f121382a = onClickListener;
    }

    @Override // s65.i1
    public void a(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f121382a.onClick(view);
    }
}
