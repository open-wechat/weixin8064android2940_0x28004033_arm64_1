package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public class vb {

    /* renamed from: a */
    public Runnable f82070a = new tb(this);

    /* renamed from: b */
    public ViewTreeObserver.OnGlobalLayoutListener f82071b;

    /* renamed from: c */
    public final /* synthetic */ wb f82072c;

    public vb(wb wbVar, ob obVar) {
        this.f82072c = wbVar;
    }

    public final void a() {
        ViewGroup viewGroup = this.f82072c.f82106a.F;
        if (viewGroup != null) {
            viewGroup.removeCallbacks(this.f82070a);
            if (this.f82071b != null) {
                viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this.f82071b);
            }
        }
    }
}
