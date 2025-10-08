package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class cn implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hn f138162e;

    public cn(hn hnVar, String str) {
        this.f138162e = hnVar;
        this.f138161d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            LuckyMoneyPickEnvelopeUI.N6(this.f138162e.M, this.f138161d);
        }
    }
}
