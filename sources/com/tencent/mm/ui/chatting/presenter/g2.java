package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import com.tencent.mm.autogen.events.EntryWalletLedgerEvent;
import dl.z4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f189914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f189915e;

    public g2(h2 h2Var, k2 k2Var, View view) {
        this.f189915e = h2Var;
        this.f189914d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/presenter/PayHistoryListPresenter$HeaderViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayHistoryListPresenter", "click detailLayout", null);
        EntryWalletLedgerEvent entryWalletLedgerEvent = new EntryWalletLedgerEvent();
        String str = this.f189915e.f189926f.f189996e;
        z4 z4Var = entryWalletLedgerEvent.f51459g;
        z4Var.f214702a = str;
        z4Var.f214703b = new WeakReference(this.f189914d.getContext());
        entryWalletLedgerEvent.e();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 0, 1, 0, 0);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/presenter/PayHistoryListPresenter$HeaderViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
