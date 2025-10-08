package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes3.dex */
public class v0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardGiftImageUI f89802d;

    public v0(CardGiftImageUI cardGiftImageUI) {
        this.f89802d = cardGiftImageUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        CardGiftImageUI cardGiftImageUI = this.f89802d;
        cardGiftImageUI.f89437o.d();
        tw4.e1.a(cardGiftImageUI, null);
        return true;
    }
}
