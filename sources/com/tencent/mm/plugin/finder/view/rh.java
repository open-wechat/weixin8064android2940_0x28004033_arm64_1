package com.tencent.mm.plugin.finder.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class rh extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public tw4.g4 f124930d;

    /* renamed from: e, reason: collision with root package name */
    public tw4.t4 f124931e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xh f124932f;

    public rh(xh xhVar) {
        this.f124932f = xhVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        tw4.g4 g4Var = this.f124930d;
        if (g4Var != null) {
            return g4Var.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r20, int r21) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.rh.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f124932f.f125318a).inflate(R.layout.dls, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new sh(viewInflate);
    }
}
