package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;

/* loaded from: classes10.dex */
public final class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f164034d;

    /* renamed from: e */
    public final /* synthetic */ boolean f164035e;

    /* renamed from: f */
    public final /* synthetic */ StatusIndicator f164036f;

    /* renamed from: g */
    public final /* synthetic */ View f164037g;

    public h3(View view, boolean z16, StatusIndicator statusIndicator, View view2) {
        this.f164034d = view;
        this.f164035e = z16;
        this.f164036f = statusIndicator;
        this.f164037g = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f164035e;
        View view = this.f164037g;
        StatusIndicator statusIndicator = this.f164036f;
        if (z16) {
            int i16 = StatusIndicator.f163533i;
            statusIndicator.d(view);
        } else {
            int i17 = StatusIndicator.f163533i;
            statusIndicator.c(view);
        }
    }
}
