package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class xh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di f128315d;

    public xh(di diVar) {
        this.f128315d = diVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f128315d.f126109f;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
    }
}
