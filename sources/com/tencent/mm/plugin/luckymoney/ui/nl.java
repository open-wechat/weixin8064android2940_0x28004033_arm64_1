package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes3.dex */
public class nl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f138612d;

    public nl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, View view) {
        this.f138612d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f138612d;
        if (view.getHeight() != 0) {
            float height = view.getHeight() / 2;
            if (view != null) {
                view.setOutlineProvider(new t55.a(true, true, height));
            }
            if (view == null) {
                return;
            }
            view.setClipToOutline(true);
            return;
        }
        float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
        if (view != null) {
            view.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (view == null) {
            return;
        }
        view.setClipToOutline(true);
    }
}
