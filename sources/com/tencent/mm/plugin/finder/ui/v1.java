package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class v1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListUI f122172d;

    public v1(FinderBlockListUI finderBlockListUI) {
        this.f122172d = finderBlockListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderBlockListUI finderBlockListUI = this.f122172d;
        com.tencent.mm.sdk.platformtools.m2.j(finderBlockListUI.f120835q, "doCallSelectContactUIForMultiRetransmit", null);
        Intent intent = new Intent();
        intent.setClassName(finderBlockListUI, "com.tencent.mm.ui.contact.SelectContactUI");
        intent.putExtra("list_type", 1);
        intent.putExtra("titile", finderBlockListUI.getString(R.string.eol));
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.f193827c);
        FinderBlockListContract.BlockListPresenter blockListPresenter = finderBlockListUI.f120836r;
        kotlin.jvm.internal.o.d(blockListPresenter);
        ArrayList arrayList = blockListPresenter.f115653f;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((sf2.i0) it5.next()).f355403d.getUsername());
        }
        intent.putExtra("always_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayList2, ","));
        intent.putExtra("block_contact", nt0.w1.s());
        int i16 = FinderBlockListUI.f120834t;
        intent.putExtra("max_limit_num", 20);
        intent.putExtra("Forbid_SelectChatRoom", true);
        intent.putExtra("show_too_many_member", false);
        finderBlockListUI.getContext().startActivityForResult(intent, 1);
        return true;
    }
}
