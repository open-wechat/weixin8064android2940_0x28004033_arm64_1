package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavSearchActionView;
import com.tencent.mm.plugin.fav.ui.widget.FavTagPanel;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class d5 extends com.tencent.mm.plugin.fav.ui.adapter.f {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ FavSearchUI f94996m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(FavSearchUI favSearchUI, Context context) {
        super(context);
        this.f94996m = favSearchUI;
    }

    @Override // com.tencent.mm.plugin.fav.ui.adapter.f
    public void k(String str) {
        FavSearchActionView favSearchActionView = this.f94996m.f94857q;
        List list = favSearchActionView.f95868g;
        ((LinkedList) list).add(str);
        FavTagPanel favTagPanel = favSearchActionView.f95866e;
        if (favTagPanel == null) {
            return;
        }
        favTagPanel.setEditHint("");
        favSearchActionView.f95866e.d(str, true);
        if (favSearchActionView.f95870i == null) {
            return;
        }
        favSearchActionView.c(favSearchActionView.f95866e.getEditText());
        ((c5) favSearchActionView.f95870i).a(favSearchActionView.f95867f, favSearchActionView.f95869h, list, false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11126, 2);
    }

    @Override // com.tencent.mm.plugin.fav.ui.adapter.f
    public void l(String str) {
        FavSearchActionView favSearchActionView = this.f94996m.f94857q;
        List list = favSearchActionView.f95868g;
        ((LinkedList) list).remove(str);
        if (favSearchActionView.f95866e == null) {
            return;
        }
        if (list.isEmpty()) {
            favSearchActionView.f95866e.setEditHint(favSearchActionView.getResources().getString(R.string.f46521y8));
        }
        favSearchActionView.f95866e.p(str);
        if (favSearchActionView.f95870i == null) {
            return;
        }
        favSearchActionView.c(favSearchActionView.f95866e.getEditText());
        ((c5) favSearchActionView.f95870i).a(favSearchActionView.f95867f, favSearchActionView.f95869h, list, true);
    }
}
