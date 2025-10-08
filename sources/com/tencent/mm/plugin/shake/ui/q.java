package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes9.dex */
public class q implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f152571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeItemListUI f152572e;

    public q(ShakeItemListUI shakeItemListUI, m5 m5Var) {
        this.f152572e = shakeItemListUI;
        this.f152571d = m5Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 < this.f152572e.f152344h.getHeaderViewsCount()) {
            m2.s("MicroMsg.ShakeItemListUI", "on header view long click, ignore", null);
            return true;
        }
        m5 m5Var = this.f152571d;
        ShakeItemListUI shakeItemListUI = this.f152572e;
        m5Var.b(view, i16, j16, shakeItemListUI, shakeItemListUI.f152349p);
        return true;
    }
}
