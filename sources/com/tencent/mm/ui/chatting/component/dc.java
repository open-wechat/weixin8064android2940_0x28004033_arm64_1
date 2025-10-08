package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class dc implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public int f187262d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f187263e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb f187264f;

    public dc(tb tbVar, View view) {
        this.f187264f = tbVar;
        this.f187263e = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (this.f187262d >= 2) {
            this.f187263e.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.HeaderComponent", "onPreDraw! return false", null);
        if (this.f187262d == 0) {
            this.f187264f.f186947d.I(true, false, false);
        }
        this.f187262d++;
        return false;
    }
}
