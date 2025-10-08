package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class en implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em f138240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hn f138241e;

    public en(hn hnVar, em emVar) {
        this.f138241e = hnVar;
        this.f138240d = emVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            LuckyMoneyPickEnvelopeUI.N6(this.f138241e.M, this.f138240d.f138238b.f398298f);
        }
    }
}
