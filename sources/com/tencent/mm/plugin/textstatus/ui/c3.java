package com.tencent.mm.plugin.textstatus.ui;

import android.view.ViewGroup;

/* loaded from: classes10.dex */
public final class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f163820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f163821e;

    public c3(e3 e3Var, ViewGroup viewGroup) {
        this.f163820d = e3Var;
        this.f163821e = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e3 e3Var = this.f163820d;
        LongTextView longTextView = e3Var.f163931o;
        if (longTextView == null) {
            return;
        }
        longTextView.setPaddingTopAfterExpand(this.f163821e.getHeight() + s65.x.a(e3Var.f163930n, 16.0f));
    }
}
