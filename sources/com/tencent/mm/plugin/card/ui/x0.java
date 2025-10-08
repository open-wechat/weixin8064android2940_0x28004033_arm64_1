package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import tw4.t4;

/* loaded from: classes3.dex */
public class x0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftImageUI f90053d;

    public x0(CardGiftImageUI cardGiftImageUI) {
        this.f90053d = cardGiftImageUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 0) {
            return;
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        CardGiftImageUI cardGiftImageUI = this.f90053d;
        String str = cardGiftImageUI.f89431f;
        ((i70.e) oVar).getClass();
        g7.a(str, cardGiftImageUI);
    }
}
