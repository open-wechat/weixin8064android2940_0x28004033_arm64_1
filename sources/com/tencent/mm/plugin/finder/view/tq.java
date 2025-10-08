package com.tencent.mm.plugin.finder.view;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public final class tq implements rq {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f125108a;

    public tq(View.OnClickListener onClickListener) {
        this.f125108a = onClickListener;
    }

    @Override // com.tencent.mm.plugin.finder.view.rq
    public boolean a(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(view, "view");
        View.OnClickListener onClickListener = this.f125108a;
        if (onClickListener == null) {
            return false;
        }
        onClickListener.onClick(view);
        return false;
    }
}
