package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f168586d;

    /* renamed from: e */
    public final /* synthetic */ View f168587e;

    public a(c cVar, b bVar, View view) {
        this.f168586d = bVar;
        this.f168587e = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArr = new int[2];
        b bVar = this.f168586d;
        bVar.f168589a.getLocationInWindow(iArr);
        int i16 = iArr[0];
        bVar.f168596h.getLocationInWindow(iArr);
        bVar.f168589a.setMaxWidth((iArr[0] - i16) - is4.a.b(this.f168587e.getContext(), 16));
    }
}
