package com.tencent.mm.plugin.appbrand.ui;

import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;

/* loaded from: classes11.dex */
public final class x6 extends ContextThemeWrapper {

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f85104b = new SparseArray();

    /* renamed from: a, reason: collision with root package name */
    public volatile LayoutInflater f85105a;

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        LayoutInflater layoutInflater;
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        synchronized (this) {
            if (this.f85105a == null) {
                this.f85105a = ((LayoutInflater) getApplicationContext().getSystemService(str)).cloneInContext(this);
                LayoutInflater layoutInflater2 = this.f85105a;
                is4.a.q(layoutInflater2.getContext());
                com.tencent.mm.ui.xc xcVar = new com.tencent.mm.ui.xc(null);
                xcVar.f199185d = layoutInflater2;
                layoutInflater2.setFactory(xcVar);
            }
            layoutInflater = this.f85105a;
        }
        return layoutInflater;
    }
}
