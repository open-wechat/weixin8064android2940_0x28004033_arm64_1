package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.widget.Filter;

/* loaded from: classes12.dex */
public class h implements Filter.FilterListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f86070d;

    public h(k kVar) {
        this.f86070d = kVar;
    }

    @Override // android.widget.Filter.FilterListener
    public void onFilterComplete(int i16) {
        k kVar = this.f86070d;
        if (i16 <= 0) {
            kVar.f86074b.a();
        } else if (kVar.f86074b.b()) {
            kVar.f86074b.c();
        }
    }
}
